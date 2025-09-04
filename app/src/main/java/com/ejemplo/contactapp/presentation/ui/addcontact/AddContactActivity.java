package com.ejemplo.contactapp.presentation.ui.addcontact;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.ejemplo.contactapp.R;
import com.ejemplo.contactapp.data.repository.ContactRepositoryImpl;
import com.ejemplo.contactapp.domain.model.Contact;
import com.ejemplo.contactapp.domain.usecase.AddContactUseCase;
public class AddContactActivity extends AppCompatActivity{
    private EditText etName, etPhone;
    private Button btnSave;
    private AddContactUseCase addContactUseCase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        btnSave = findViewById(R.id.btnSave);

        addContactUseCase = new AddContactUseCase(ContactRepositoryImpl.getInstance());

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String phone = etPhone.getText().toString();

            if (!name.isEmpty() && !phone.isEmpty()) {
                addContactUseCase.execute(new Contact(null, name, phone));
                Toast.makeText(this, "Contacto agregado", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
