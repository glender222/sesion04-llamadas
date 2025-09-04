package com.ejemplo.contactapp.presentation.ui.contactlist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.ejemplo.contactapp.R;
import com.ejemplo.contactapp.data.repository.ContactRepositoryImpl;
import com.ejemplo.contactapp.domain.model.Contact;
import com.ejemplo.contactapp.domain.usecase.DeleteContactUseCase;
import com.ejemplo.contactapp.domain.usecase.GetContactsUseCase;
import com.ejemplo.contactapp.presentation.ui.addcontact.AddContactActivity;
import com.ejemplo.contactapp.presentation.ui.editcontact.EditContactActivity;

import java.util.List;
public class ContactListActivity extends AppCompatActivity {
    private ListView listView;
    private Button btnAdd;
    private ContactRepositoryImpl repository;
    private GetContactsUseCase getContactsUseCase;
    private DeleteContactUseCase deleteContactUseCase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_list);

        listView = findViewById(R.id.listViewContacts);
        btnAdd = findViewById(R.id.btnAddContact);

        repository = ContactRepositoryImpl.getInstance();
        getContactsUseCase = new GetContactsUseCase(repository);
        deleteContactUseCase = new DeleteContactUseCase(repository);

        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddContactActivity.class);
            startActivity(intent);
        });

        listView.setOnItemClickListener((adapterView, view, i, l) -> {
            Contact contact = getContactsUseCase.execute().get(i);
            Intent intent = new Intent(this, EditContactActivity.class);
            intent.putExtra("id", contact.getId());
            intent.putExtra("name", contact.getName());
            intent.putExtra("phone", contact.getPhone());
            startActivity(intent);
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            Contact contact = getContactsUseCase.execute().get(position);
            deleteContactUseCase.execute(contact.getId());
            loadContacts();
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadContacts();
    }

    private void loadContacts() {
        List<Contact> contacts = getContactsUseCase.execute();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                contacts.stream().map(c -> c.getName() + " (" + c.getPhone() + ")").toArray(String[]::new));
        listView.setAdapter(adapter);
    }
}
