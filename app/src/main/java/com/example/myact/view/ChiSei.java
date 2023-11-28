package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.myact.R;

public class ChiSei extends AppCompatActivity implements OnItemSelectedListener {

    private Button buttonadmin;
    private Spinner spinner;
    private ImageButton indietro;




    @Override
    protected void onCreate(Bundle savedInstanceState)  {



        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chisei);
        buttonadmin=(Button) findViewById(R.id.buttonadmin);
        buttonadmin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openLoginAdmin();
            }
        });

        indietro=(ImageButton) findViewById(R.id.buttonindietro);
        indietro.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                openMain();
            }
        });




        spinner=findViewById(R.id.spinner);
        ArrayAdapter<CharSequence> adapter=ArrayAdapter.createFromResource(this,R.array.lista_dipendenti, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        //spinner.setOnItemSelectedListener(this);

        spinner.setOnItemSelectedListener(new OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if(adapterView.getSelectedItem().equals("ADDETTO ALLA SALA"))
                {
                    openLoginAddettoSala();

                }
                else
                    if(adapterView.getSelectedItem().equals("SUPERVISORE"))
                    {
                        openLoginSupervisore();
                    }
                    else if(adapterView.getSelectedItem().equals("ADDETTO ALLA CUCINA"))
                    {
                        openLoginAddettoCucina();
                    }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
                Toast.makeText(ChiSei.this,"Non hai selezionato nulla!",Toast.LENGTH_SHORT).show();

            }
        });






    }

    private void openLoginAddettoCucina() {
        Intent intent=new Intent(this, LoginAddettoCucina.class);
        startActivity(intent);

    }

    private void openLoginSupervisore() {
        Intent intent=new Intent(this,LoginSupervisore.class);
        startActivity(intent);
    }


    public void openMain()
    {
        Intent intent=new Intent(this,MainActivity.class);
        startActivity(intent);

    }

    public void openLoginAdmin()
    {
        Intent intent=new Intent(this, LoginAdmin.class);
        startActivity(intent);
    }

    public void openLoginAddettoSala()
    {
        Intent intent=new Intent(this, LoginAddettoSala.class);
        startActivity(intent);
    }


    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
     String choice=adapterView.getItemAtPosition(i).toString();
     Toast.makeText(getApplicationContext(),choice,Toast.LENGTH_LONG);
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }
}