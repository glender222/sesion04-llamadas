package com.ejemplo.contactapp.presentation.ui.editcontact;


import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.ejemplo.contactapp.R;
import com.ejemplo.contactapp.data.repository.ContactRepositoryImpl;
import com.ejemplo.contactapp.domain.model.Contact;
import com.ejemplo.contactapp.domain.usecase.UpdateContactUseCase;
public class EditContactActivity  extends AppCompatActivity{
    private EditText etName, etPhone;
    private Button btnUpdate;
    private UpdateContactUseCase updateContactUseCase;
    private String contactId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_contact);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        btnUpdate = findViewById(R.id.btnUpdate);

        contactId = getIntent().getStringExtra("id");
        etName.setText(getIntent().getStringExtra("name"));
        etPhone.setText(getIntent().getStringExtra("phone"));

        updateContactUseCase = new UpdateContactUseCase(ContactRepositoryImpl.getInstance());

        btnUpdate.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String phone = etPhone.getText().toString();

            if (!name.isEmpty() && !phone.isEmpty()) {
                updateContactUseCase.execute(new Contact(contactId, name, phone));
                Toast.makeText(this, "Contacto actualizado", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
