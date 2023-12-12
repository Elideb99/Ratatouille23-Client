package com.example.myact.view;

import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.myact.R;
import com.example.myact.model.Attivita;
import com.example.myact.presenter.adapter.AvvisiAdapter;
import com.example.myact.presenter.retrofit.AttivitaAPI;
import com.example.myact.presenter.retrofit.BaseEndPoint;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageException;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionDeniedResponse;
import com.karumi.dexter.listener.PermissionGrantedResponse;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.single.PermissionListener;
import com.squareup.picasso.Picasso;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AggiungiAttivita extends AppCompatActivity {

    Button aggiungiattività,modificaattività;
    EditText nomeact,indirizzoact,cittaact,telefonoact;
    ImageView addimage;
    Spinner attività;
    private Uri uri;

    private static final String PREFS_NAME = "MyPrefsFile";
    private static final String IMAGE_URI_KEY_PREFIX= "imageUri";



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aggiungi_attivita);

        Intent intent=getIntent();



        aggiungiattività=findViewById(R.id.aggiungiaattivitabutton);
        modificaattività=findViewById(R.id.modificaattivitabutton);
        nomeact=findViewById(R.id.nomeattivitainput);
        indirizzoact=findViewById(R.id.indirizzoinput);
        cittaact=findViewById(R.id.cittainput);
        telefonoact=findViewById(R.id.telefonoinput);
        attività=findViewById(R.id.spinnerTipoAttività);

        addimage=findViewById(R.id.uploadimage);



        Attivita attivitaextras=(Attivita)intent.getSerializableExtra("attivita");

        if(attivitaextras!=null)
        {

            String tipoAttivita=intent.getStringExtra("tipoAttivita");

            nomeact.setText(attivitaextras.getNomeAttivita());
            indirizzoact.setText(attivitaextras.getIndirizzoAttivita());
            cittaact.setText(attivitaextras.getCittaAttivita());
            telefonoact.setText(attivitaextras.getTelefonoAttivita());
            loadSavedImageForCurrentAttivita(attivitaextras);

            ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                    this,
                    R.array.lista_attività,
                    android.R.layout.simple_spinner_item
            );
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            attività.setAdapter(adapter);

            if (tipoAttivita != null) {

                int position = adapter.getPosition(tipoAttivita);
                if (position != -1) {
                    attività.setSelection(position);
                }
            }


        }

        addimage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ImagePicker.with(AggiungiAttivita.this)
                        .crop()
                        .compress(1024)
                        .maxResultSize(1080, 1080)
                        .start();
            }
        });

        modificaattività.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean validation = checkValidation();
                if (validation) {

                    String nomeAttivita=String.valueOf(nomeact.getText());
                    String indirizzo=String.valueOf(indirizzoact.getText());
                    String citta=String.valueOf(cittaact.getText());
                    String telefono=String.valueOf(telefonoact.getText());

                    Attivita attivita=new Attivita();
                    attivita.setNomeAttivita(nomeAttivita);
                    attivita.setIndirizzoAttivita(indirizzo);
                    attivita.setCittaAttivita(citta);
                    attivita.setTelefonoAttivita(telefono);

                    AttivitaAPI attivitaAPI=BaseEndPoint.retrofit.create(AttivitaAPI.class);
                    attivitaAPI.modificaAttivita(attivita);
                    Call<Attivita> updatedata=attivitaAPI.modificaAttivita(attivita);
                    updatedata.enqueue(new Callback<Attivita>() {
                        @Override
                        public void onResponse(Call<Attivita> call, Response<Attivita> response) {
                            try{
                                if(response.isSuccessful())
                                {
                                    Toast.makeText(AggiungiAttivita.this, "Update effettuato!", Toast.LENGTH_SHORT).show();
                                }
                                else
                                {
                                    Toast.makeText(AggiungiAttivita.this,"Update fallito.",Toast.LENGTH_SHORT).show();


                                }
                            }catch (Exception e)
                            {
                                Toast.makeText(AggiungiAttivita.this,"Errore.",Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<Attivita> call, Throwable t) {
                            Logger.getLogger(AggiungiAttivita.class.getName()).log(Level.SEVERE,"Errore!",t);

                        }
                    });

                }
            }
        });

        aggiungiattività.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean validation = checkValidation();

                if (validation) {
                    String nomeAttivita = String.valueOf(nomeact.getText());
                    String indirizzo = String.valueOf(indirizzoact.getText());
                    String citta = String.valueOf(cittaact.getText());
                    String telefono = String.valueOf(telefonoact.getText());
                    String tipo = String.valueOf(attività.getSelectedItem());

                    Attivita attivita = new Attivita();
                    attivita.setNomeAttivita(nomeAttivita);
                    attivita.setIndirizzoAttivita(indirizzo);
                    attivita.setCittaAttivita(citta);
                    attivita.setTelefonoAttivita(telefono);
                    attivita.setTipoAttivita(tipo);

                    if (uri != null) {


                        AttivitaAPI attivitaAPI = BaseEndPoint.retrofit.create(AttivitaAPI.class);
                        attivitaAPI.aggiungiAttivita(attivita);
                        Call<Map> postdata = attivitaAPI.aggiungiAttivita(attivita);
                        postdata.enqueue(new Callback<Map>() {
                            @Override
                            public void onResponse(Call<Map> call, Response<Map> response) {
                                if (response.isSuccessful()) {
                                    handleImageForAttivita(uri, attivita);
                                    Toast.makeText(AggiungiAttivita.this, "Attività aggiunta!", Toast.LENGTH_SHORT).show();

                                } else {
                                    Toast.makeText(AggiungiAttivita.this, "Attività già esistente.", Toast.LENGTH_SHORT).show();

                                }

                            }

                            @Override
                            public void onFailure(Call<Map> call, Throwable t) {
                                Toast.makeText(AggiungiAttivita.this, "Attività non inserita.", Toast.LENGTH_SHORT).show();
                                Logger.getLogger(AggiungiAttivita.class.getName()).log(Level.SEVERE, "Errore!", t);
                            }
                        });
                    }
                    else
                    {
                        AttivitaAPI attivitaAPI = BaseEndPoint.retrofit.create(AttivitaAPI.class);
                        attivitaAPI.aggiungiAttivita(attivita);
                        Call<Map> postdata = attivitaAPI.aggiungiAttivita(attivita);
                        postdata.enqueue(new Callback<Map>() {
                            @Override
                            public void onResponse(Call<Map> call, Response<Map> response) {
                                if (response.isSuccessful()) {
                                    handleImageForAttivita(uri, attivita);
                                    Toast.makeText(AggiungiAttivita.this, "Attività aggiunta!", Toast.LENGTH_SHORT).show();

                                } else {
                                    Toast.makeText(AggiungiAttivita.this, "Attività già esistente.", Toast.LENGTH_SHORT).show();

                                }

                            }

                            @Override
                            public void onFailure(Call<Map> call, Throwable t) {
                                Toast.makeText(AggiungiAttivita.this, "Attività non inserita.", Toast.LENGTH_SHORT).show();
                                Logger.getLogger(AggiungiAttivita.class.getName()).log(Level.SEVERE, "Errore!", t);
                            }
                        });

                    }
                }

            }
        });



    }

    private void handleImageForAttivita(Uri imageUri, Attivita attivita) {
        if (imageUri != null) {
            saveImage(imageUri, attivita);
        }
    }

    private void saveImage(Uri uri, Attivita attivita) {
        String imageUriKey = getImageUriKey(attivita);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(imageUriKey, uri.toString());
        editor.apply();
        Log.d("DEBUG", "Saved Image URI: " + uri.toString());

        attivita.setImageUri(uri.toString());
    }

    private void loadSavedImageForCurrentAttivita(Attivita attivita) {
        String imageUriKey = getImageUriKey(attivita);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String imageUriString = prefs.getString(imageUriKey, null);

        if (imageUriString != null) {
            Uri imageUri = Uri.parse(imageUriString);
            addimage.setImageURI(imageUri);
        }
    }

    private String getImageUriKey(Attivita selectedAttivita) {
        if (selectedAttivita != null && selectedAttivita.getNomeAttivita() != null) {
            String elementoName = selectedAttivita.getNomeAttivita();
            return IMAGE_URI_KEY_PREFIX + "_" + elementoName;
        } else {
            Log.e("AggiungiAttivita", "Oggetto selectedAttivita è nullo o getNomeAttivita restituisce un valore nullo");
            return "";
        }
    }


    private boolean checkValidation() {
        boolean validation=true;
        if(nomeact.getText().toString().trim().length()<1 || indirizzoact.getText().toString().trim().length()<1 ||
                cittaact.getText().toString().trim().length()<1 || telefonoact.getText().toString().trim().length()<10 || attività.getSelectedItem().equals(">Seleziona tipo attività"))
        {
            Toast.makeText(AggiungiAttivita.this,"Errore!",Toast.LENGTH_LONG).show();
            validation=false;
        }
        return validation;
    }




    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            uri = data.getData();
            addimage.setImageURI(uri);
            Attivita attivita = (Attivita) getIntent().getSerializableExtra("attivita");

            String imageUriKey = getImageUriKey(attivita);
            SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString(imageUriKey, uri.toString());
            editor.apply();
            Log.d("DEBUG", "Saved Image URI: " + uri.toString());
            setResult(RESULT_OK);
        }
    }

}
