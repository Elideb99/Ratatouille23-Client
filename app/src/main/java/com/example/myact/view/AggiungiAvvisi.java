package com.example.myact.view;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.R;
import com.example.myact.model.Avvisi;
import com.example.myact.presenter.adapter.AvvisiAdapter;
import com.example.myact.presenter.retrofit.AvvisiAPI;
import com.example.myact.presenter.retrofit.BaseEndPoint;

import org.w3c.dom.Text;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AggiungiAvvisi extends AppCompatActivity {

    EditText titolo,descrizione;
    Button aggiungi;
    TextView data;






    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aggiungi_avvisi);
        titolo=findViewById(R.id.titoloinput);
        descrizione=findViewById(R.id.descrizioneinput);
        data=findViewById(R.id.datainput);

        String timeStamp = new SimpleDateFormat("yyyy/MM/dd").format(Calendar.getInstance().getTime());
        data.setText(timeStamp);

        aggiungi=findViewById(R.id.aggiungiavvisobutton);
        aggiungi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean validation = checkValidation();
                if (validation) {

                    String title = String.valueOf(titolo.getText());
                    String description = String.valueOf(descrizione.getText());

                    Avvisi avvisi = new Avvisi();
                    avvisi.setTitoloAvvisi(title);
                    avvisi.setDescrizioneAvvisi(description);
                    avvisi.setDataAvvisi(timeStamp);

                    AvvisiAPI avvisiAPI = BaseEndPoint.retrofit.create(AvvisiAPI.class);
                    avvisiAPI.aggiungiAvviso(avvisi);
                    Call<Map> postdata = avvisiAPI.aggiungiAvviso(avvisi);
                    postdata.enqueue(new Callback<Map>() {
                        @Override
                        public void onResponse(Call<Map> call, Response<Map> response) {
                            if (response.isSuccessful()) {
                                if (response.isSuccessful()) {
                                    Toast.makeText(AggiungiAvvisi.this, "Avviso aggiunto!", Toast.LENGTH_SHORT).show();


                                } else {
                                    Toast.makeText(AggiungiAvvisi.this, "Avviso già esistente.", Toast.LENGTH_SHORT).show();

                                }
                            }
                        }

                        @Override
                        public void onFailure(Call<Map> call, Throwable t) {
                            Toast.makeText(AggiungiAvvisi.this, "Avviso non inserito.", Toast.LENGTH_SHORT).show();
                            Logger.getLogger(AggiungiAvvisi.class.getName()).log(Level.SEVERE, "Errore!", t);
                        }
                    });
                }
            }
        });
    }

    private boolean checkValidation() {
        boolean validation=true;
        if(titolo.getText().toString().trim().length()<1 || descrizione.getText().toString().trim().length()<1 ||
                data.getText().toString().trim().length()<1)
        {
            Toast.makeText(AggiungiAvvisi.this,"Uno dei campi può essere vuoto!",Toast.LENGTH_LONG).show();
            validation=false;
        }
        return validation;

    }

}