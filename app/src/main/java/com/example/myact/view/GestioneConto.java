package com.example.myact.view;

import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.documentfile.provider.DocumentFile;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myact.R;
import com.example.myact.model.CategoriaPiatto;
import com.example.myact.model.Conto;
import com.example.myact.model.ElementoDetails;
import com.example.myact.presenter.retrofit.BaseEndPoint;
import com.example.myact.presenter.retrofit.ContoAPI;
import com.example.myact.presenter.retrofit.ElementoDAPI;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GestioneConto extends AppCompatActivity {

    TextView tavolo;
    public static final String TIPO="TIPO";
    String tipo;
    Spinner antipasti,primi,secondi,contorni,bevande,dessert,spinnerconto;
    Button pdf,chiudiconto;
    TextView date,txtantipasti,txtprimi,txtsecondi,txtcontorni,txtdessert,txtbevande;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestione_conto);


        tavolo=findViewById(R.id.numerotavolo);
        Intent intent=getIntent();
        tipo=intent.getStringExtra(TIPO);
        tavolo.setText(tipo);
        txtantipasti=findViewById(R.id.txtAntipasti);
        txtprimi=findViewById(R.id.txtPrimi);
        txtsecondi=findViewById(R.id.txtSecondi);
        txtcontorni=findViewById(R.id.txtContorni);
        txtdessert=findViewById(R.id.txtDessert);
        txtbevande=findViewById(R.id.txtBevande);



        antipasti=findViewById(R.id.spinnerAntipasti);
        loadAntipasti();
        primi=findViewById(R.id.spinnerPrimi);
        loadPrimi();
        secondi=findViewById(R.id.spinnerSecondi);
        loadSecondi();
        contorni=findViewById(R.id.spinnerContorni);
        loadContorni();
        bevande=findViewById(R.id.spinnerBevande);
        loadBevande();
        dessert=findViewById(R.id.spinnerDessert);
        loadDessert();
        spinnerconto=findViewById(R.id.spinnerConto);
        loadConto();

        ActivityCompat.requestPermissions(this,new String[]{WRITE_EXTERNAL_STORAGE, READ_EXTERNAL_STORAGE},PackageManager.PERMISSION_GRANTED);


        pdf=findViewById(R.id.buttongenerapdf);
        pdf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String data=date.getText().toString();
                String table=tavolo.getText().toString();
                String conto=spinnerconto.getSelectedItem().toString();


                List<List<String>> selectedItems = new ArrayList<>();
                selectedItems.add(getSelectedItems(antipasti));
                selectedItems.add(getSelectedItems(primi));
                selectedItems.add(getSelectedItems(secondi));
                selectedItems.add(getSelectedItems(contorni));
                selectedItems.add(getSelectedItems(bevande));
                selectedItems.add(getSelectedItems(dessert));

                createPdf(data, table, selectedItems, conto);
            }
        });

        date=findViewById(R.id.data);
        String timeStamp = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
        date.setText(timeStamp);

        chiudiconto=findViewById(R.id.buttonchiudiconto);
        chiudiconto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String contotot=String.valueOf(spinnerconto.getSelectedItem());

                Conto conto=new Conto();
                conto.setContototale(Float.parseFloat(contotot));
                conto.setDataconto(timeStamp);

                String table=tavolo.getText().toString();

                ContoAPI contoAPI=BaseEndPoint.retrofit.create(ContoAPI.class);
                contoAPI.returnconto(table,timeStamp);
                Call<Conto> post= contoAPI.returnconto(table,timeStamp);
                post.enqueue(new Callback<Conto>() {
                    @Override
                    public void onResponse(Call<Conto> call, Response<Conto> response) {
                        if(response.isSuccessful())
                        {
                            if(response.isSuccessful())
                            {
                                Toast.makeText(GestioneConto.this, "Conto confermato!",Toast.LENGTH_SHORT).show();



                            }else {
                                Toast.makeText(GestioneConto.this, "Conto errato.", Toast.LENGTH_SHORT).show();

                            }
                        }
                    }

                    @Override
                    public void onFailure(Call<Conto> call, Throwable t) {
                        Logger.getLogger(GestioneConto.class.getName()).log(Level.SEVERE,"Errore!",t);

                    }
                });


            }
        });


    }



    private List<String> getSelectedItems(Spinner spinnerElemento) {
        List<String> selectedItems = new ArrayList<>();
        for (int i = 0; i < spinnerElemento.getCount(); i++) {
            selectedItems.add(spinnerElemento.getItemAtPosition(i).toString());
        }
        return selectedItems;
    }

    private void loadDessert() {
        String categoria=txtdessert.getText().toString();
        String table=tavolo.getText().toString();

        ElementoDAPI elementoDAPI = BaseEndPoint.retrofit.create(ElementoDAPI.class);
        Call<List<String>> call=elementoDAPI.filtraPerTavoloAndCategoria(table,CategoriaPiatto.valueOf(categoria));
        call.enqueue(new Callback<List<String>>() {
            @Override
            public void onResponse(Call<List<String>> call, Response<List<String>> response) {
                if(response.isSuccessful() && response.body()!=null)
                {
                    List<String> lista=response.body();
                    lista.add(0,"---LISTA DESSERT---");

                    ArrayAdapter<ElementoDetails> adapter=new ArrayAdapter(GestioneConto.this,
                            android.R.layout.simple_spinner_dropdown_item,lista);
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    dessert.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<String>> call, Throwable t) {
                Toast.makeText(GestioneConto.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();

            }
        });
    }

    private void loadBevande() {
        String categoria=txtbevande.getText().toString();
        String table=tavolo.getText().toString();

        ElementoDAPI elementoDAPI = BaseEndPoint.retrofit.create(ElementoDAPI.class);
        Call<List<String>> call=elementoDAPI.filtraPerTavoloAndCategoria(table,CategoriaPiatto.valueOf(categoria));
        call.enqueue(new Callback<List<String>>() {
            @Override
            public void onResponse(Call<List<String>> call, Response<List<String>> response) {
                if(response.isSuccessful() && response.body()!=null)
                {
                    List<String> lista=response.body();
                    lista.add(0,"---LISTA BEVANDE---");

                    ArrayAdapter<ElementoDetails> adapter=new ArrayAdapter(GestioneConto.this,
                            android.R.layout.simple_spinner_dropdown_item,lista);
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    bevande.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<String>> call, Throwable t) {
                Toast.makeText(GestioneConto.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();

            }
        });
    }

    private void loadContorni() {
        String categoria=txtcontorni.getText().toString();
        String table=tavolo.getText().toString();

        ElementoDAPI elementoDAPI = BaseEndPoint.retrofit.create(ElementoDAPI.class);
        Call<List<String>> call=elementoDAPI.filtraPerTavoloAndCategoria(table,CategoriaPiatto.valueOf(categoria));
        call.enqueue(new Callback<List<String>>() {
            @Override
            public void onResponse(Call<List<String>> call, Response<List<String>> response) {
                if(response.isSuccessful() && response.body()!=null)
                {
                    List<String> lista=response.body();
                    lista.add(0,"---LISTA CONTORNI---");

                    ArrayAdapter<ElementoDetails> adapter=new ArrayAdapter(GestioneConto.this,
                            android.R.layout.simple_spinner_dropdown_item,lista);
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    contorni.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<String>> call, Throwable t) {
                Toast.makeText(GestioneConto.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();

            }
        });
    }

    private void loadSecondi() {
        String categoria=txtsecondi.getText().toString();
        String table=tavolo.getText().toString();

        ElementoDAPI elementoDAPI = BaseEndPoint.retrofit.create(ElementoDAPI.class);
        Call<List<String>> call=elementoDAPI.filtraPerTavoloAndCategoria(table,CategoriaPiatto.valueOf(categoria));
        call.enqueue(new Callback<List<String>>() {
            @Override
            public void onResponse(Call<List<String>> call, Response<List<String>> response) {
                if(response.isSuccessful() && response.body()!=null)
                {
                    List<String> lista=response.body();
                    lista.add(0,"---LISTA SECONDI---");

                    ArrayAdapter<ElementoDetails> adapter=new ArrayAdapter(GestioneConto.this,
                            android.R.layout.simple_spinner_dropdown_item,lista);
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    secondi.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<String>> call, Throwable t) {
                Toast.makeText(GestioneConto.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();

            }
        });

    }

    private void loadPrimi() {
        String categoria=txtprimi.getText().toString();
        String table=tavolo.getText().toString();

        ElementoDAPI elementoDAPI = BaseEndPoint.retrofit.create(ElementoDAPI.class);
        Call<List<String>> call=elementoDAPI.filtraPerTavoloAndCategoria(table,CategoriaPiatto.valueOf(categoria));
        call.enqueue(new Callback<List<String>>() {
            @Override
            public void onResponse(Call<List<String>> call, Response<List<String>> response) {
                if(response.isSuccessful() && response.body()!=null)
                {
                    List<String> lista=response.body();
                    lista.add(0,"---LISTA PRIMI---");

                    ArrayAdapter<ElementoDetails> adapter=new ArrayAdapter(GestioneConto.this,
                            android.R.layout.simple_spinner_dropdown_item,lista);
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    primi.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<String>> call, Throwable t) {
                Toast.makeText(GestioneConto.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();

            }
        });



    }


    private void createPdf(String data,String table,List<List<String>> selectedItems,String conto) {


        Document document = new Document();

         String filePath=Environment.getExternalStorageDirectory().getPath() +"/Download/scontrino.pdf";
         loadConto();
         File file=new File(filePath);


        try {


              PdfWriter.getInstance(document, new FileOutputStream(file));

                document.open();

                int size = 30;
                Font font = new Font(Font.FontFamily.TIMES_ROMAN, size);

                document.add(new Paragraph(">>SCONTRINO<<       " + table, font));
                document.add(new Paragraph("                         ", font));
                document.add(new Paragraph("                         ", font));

                for (List<String> itemList : selectedItems) {
                    for (String item : itemList) {
                        document.add(new Paragraph(item, font));
                    }
                    document.add(new Paragraph("                         ", font));
                }


                document.add(new Paragraph("                         ", font));
                document.add(new Paragraph("                         ", font));
                document.add(new Paragraph("Conto totale= $" + conto, font));
                document.add(new Paragraph("Scontrino emesso in data: " + data, font));

                document.close();
                Toast.makeText(this, "PDF creato con successo! : ", Toast.LENGTH_SHORT).show();



            } catch (DocumentException | FileNotFoundException e) {
                e.printStackTrace();
                Toast.makeText(this, "Errore durante la creazione del PDF." + e.getMessage(), Toast.LENGTH_SHORT).show();
            } catch (IOException e) {
                e.printStackTrace();
            }

        }




    private void loadConto() {

        String t=tavolo.getText().toString();
        ElementoDAPI elementoDAPI = BaseEndPoint.retrofit.create(ElementoDAPI.class);
        Call<Float>call=elementoDAPI.sommaPrezziPerTavolo(t);
        call.enqueue(new Callback<Float>() {
            @Override
            public void onResponse(Call<Float> call, Response<Float> response) {

                if (response.isSuccessful() && response.body() != null) {
                    float prezzo = response.body();

                    List<String> prezzi = new ArrayList<>();
                    prezzi.add(String.valueOf(prezzo));

                    ArrayAdapter<String> adapter = new ArrayAdapter<>(GestioneConto.this,
                            android.R.layout.simple_spinner_item, prezzi);
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

                    spinnerconto.setAdapter(adapter);
                } else {

                }
            }

            @Override
            public void onFailure(Call<Float> call, Throwable t) {

                Toast.makeText(GestioneConto.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();
            }
        });



    }

    private void loadAntipasti()
    {
        String categoria=txtantipasti.getText().toString();
        String table=tavolo.getText().toString();

        ElementoDAPI elementoDAPI = BaseEndPoint.retrofit.create(ElementoDAPI.class);
        Call<List<String>> call=elementoDAPI.filtraPerTavoloAndCategoria(table,CategoriaPiatto.valueOf(categoria));
        call.enqueue(new Callback<List<String>>() {
            @Override
            public void onResponse(Call<List<String>> call, Response<List<String>> response) {
                if(response.isSuccessful() && response.body()!=null)
                {
                    List<String> lista=response.body();
                    lista.add(0,"---LISTA ANTIPASTI---");

                    ArrayAdapter<ElementoDetails> adapter=new ArrayAdapter(GestioneConto.this,
                            android.R.layout.simple_spinner_dropdown_item,lista);
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    antipasti.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<String>> call, Throwable t) {
                Toast.makeText(GestioneConto.this,"Caricamento fallito",Toast.LENGTH_SHORT).show();

            }
        });

    }
}