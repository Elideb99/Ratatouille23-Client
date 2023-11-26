package com.example.myact;

import androidx.appcompat.app.AppCompatActivity;

import android.view.ViewGroup;
import android.widget.Button;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.model.Amministratore;
import com.example.myact.retrofit.AdminAPI;
import com.example.myact.retrofit.BaseEndPoint;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.FirebaseAnalytics;


import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginAdmin extends AppCompatActivity {

    private ImageButton indietrologin;
    private TextView passworddimenticata;
    private TextView registratiqui;
    EditText usernameAdmin,passwordAdmin;
    Button loginbutton;
   private FirebaseAnalytics mFirebaseAnalytics;






    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_admin);

        Amministratore admin = new Amministratore();

        FirebaseApp.initializeApp(this);
        mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);

            usernameAdmin=findViewById(R.id.usernameAdmin);
            passwordAdmin=findViewById(R.id.passwordAdmin);
            loginbutton=findViewById(R.id.buttonlogin);



            loginbutton.setOnClickListener(new View.OnClickListener()  {

                @Override
                    public void onClick(View v) {

                    boolean validation= checkValidation();
                    if(validation)
                    {

                        admin.setUsernameAdmin(usernameAdmin.getText().toString().trim());
                        admin.setPasswordAdmin(passwordAdmin.getText().toString().trim());


                       AdminAPI adminAPI= BaseEndPoint.retrofit.create(AdminAPI.class);
                       adminAPI.checkUsernameAndPassword(admin);

                        Call<Map> checkMapCall= adminAPI.checkUsernameAndPassword(admin);
                        checkMapCall.enqueue(new Callback<Map>() {
                            @Override
                            public void onResponse(Call<Map> call, Response<Map> response) {
                                String amministratore=usernameAdmin.getText().toString();


                                if(response.isSuccessful()) {

                                    Bundle bundle = new Bundle();
                                   /* bundle.putString("button_name", "login_button");
                                    mFirebaseAnalytics.logEvent("custom_event", bundle);*/
                                    bundle.putString(FirebaseAnalytics.Param.METHOD,"login");
                                    mFirebaseAnalytics.logEvent(FirebaseAnalytics.Event.LOGIN, bundle);

                                    Toast.makeText(LoginAdmin.this, "Login effettuato! con id "+amministratore, Toast.LENGTH_SHORT).show();
                                    openHomeAdmin();
                                   // trackLoginEvent("admin_login", amministratore);
                                }else
                                {
                                    Toast.makeText(LoginAdmin.this, "Riprova.", Toast.LENGTH_SHORT).show();

                                }
                            }

                            @Override
                            public void onFailure(Call<Map> call, Throwable t) {
                                Toast.makeText(LoginAdmin.this, "Login fallito.", Toast.LENGTH_SHORT).show();
                                Logger.getLogger(LoginAdmin.class.getName()).log(Level.SEVERE, "Errore!", t);
                            }
                        });

                    }



                }


            });

            registratiqui=(TextView)findViewById(R.id.registratiqui);
            registratiqui.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    openRegistrazioneAdmin();
                }


            });



            passworddimenticata=(TextView)findViewById(R.id.passworddimenticata);
            passworddimenticata.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    openCambiaPassword();
                }
            });

            indietrologin=(ImageButton)findViewById(R.id.buttonindietrologin);
            indietrologin.setOnClickListener(new View.OnClickListener()
            {
                @Override
                public void onClick(View view)
                {
                    openChiSei();
                }
            });


        }

  /*  private void trackLoginEvent(String loginMethod, String amministratore) {
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this);

        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.METHOD, loginMethod);
        bundle.putString("admin_username", amministratore);

        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.LOGIN, bundle);
    }*/

   /* private void sendEvent(String usernameAdmin) {

        Bundle bundle=new Bundle();
        bundle.putString("username",usernameAdmin);
        firebaseAnalytics.logEvent("loginEvent",bundle);
    }
*/
   /* private void trackLoginEvent(String username) {
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this);

        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.METHOD, "username_password"); // Metodo di accesso
        bundle.putString("username", username); // Aggiungi lo username nel bundle

        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.LOGIN, bundle);
    }*/

    ;





    private boolean checkValidation()
    {
        boolean validation=true;
        if(usernameAdmin.getText().toString().trim().length()<1)
        {
            usernameAdmin.setError("Inserisci lo username.");
            validation=false;
        }

        if(passwordAdmin.getText().toString().trim().length()<1)
        {
            passwordAdmin.setError("Inserisci la password.");
            validation=false;
        }
        return validation;
    }






    void openChiSei()
    {
        Intent intent=new Intent(this,ChiSei.class);
        startActivity(intent);

    }

    void openCambiaPassword()
    {
        Intent intent=new Intent(this,CambiaPassword.class);
        startActivity(intent);
    }

    void openRegistrazioneAdmin()
    {
        Intent intent=new Intent(this,RegistrazioneAdmin.class);
        startActivity(intent);
    }

   public void openHomeAdmin()
    {
        Intent intent=new Intent(this,HomeAdmin.class);
        startActivity(intent);


    }






    }













