package com.example.myact;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.myact.model.Conto;
import com.example.myact.retrofit.BaseEndPoint;
import com.example.myact.retrofit.ContoAPI;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.PercentFormatter;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Statistiche extends AppCompatActivity {

    private PieChart pieChart;
    Button incassototale,incassomedio,valoremedio;
    TextView data;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistiche);
        data=findViewById(R.id.datacorrente);

        String timeStamp = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
        data.setText(timeStamp);

        pieChart=findViewById(R.id.pieChart);
        incassototale=findViewById(R.id.buttonincassototale);
        incassototale.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loadData();
            }
        });
        incassomedio=findViewById(R.id.buttonincassomedio);
        incassomedio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loadData2();
            }
        });

        valoremedio=findViewById(R.id.buttonvaloremedio);
        valoremedio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                load3();
            }
        });


    }




    private void load3() {
        ContoAPI contoAPI=BaseEndPoint.retrofit.create(ContoAPI.class);
        contoAPI.returnlist().enqueue(new Callback<List<Float>>() {
            @Override
            public void onResponse(Call<List<Float>> call, Response <List<Float>> response) {
                if(response.isSuccessful())
                {
                    List<Float> data=response.body();
                    if (data != null  && !data.isEmpty()) {
                        populateBarChart3(data);
                    }
                } else {
                    Log.e("API Error", "Failed to fetch data");
                }


            }

            @Override
            public void onFailure(Call <List<Float>> call, Throwable t) {
                Log.e("API Error", "Network error: " + t.getMessage());
            }
        });

    }
    private void populateBarChart3(List<Float> data) {
        List<PieEntry> entries = new ArrayList<>();

        int[] colors = ColorTemplate.MATERIAL_COLORS;

        PieDataSet dataSet = new PieDataSet(entries, "Valore medio per conto");
        dataSet.setColors(colors);


        for (int i = 0; i < data.size(); i++) {
            float value = data.get(i);
            String label = "Conto " + i;
            int color = colors[i % colors.length];

            entries.add(new PieEntry(value, label));
            dataSet.addColor(color);
        }


        PieData pieData = new PieData(dataSet);
        pieData.setValueFormatter(new PercentFormatter(pieChart));
        pieData.setValueTextSize(17f);

        pieChart.setData(pieData);
        pieChart.invalidate();
        pieChart.animate();

    }


    private void loadData2() {

        String datacorrente=data.getText().toString();

        ContoAPI contoAPI=BaseEndPoint.retrofit.create(ContoAPI.class);
        contoAPI.returnincassomedio(datacorrente).enqueue(new Callback<Float>() {
            @Override
            public void onResponse(Call<Float> call, Response<Float> response) {
                if(response.isSuccessful())
                {
                    Float data=response.body();
                    if (data != null && data!=0.0f) {
                        populateBarChart2(data);
                    }
                } else {
                    Log.e("API Error", "Failed to fetch data");
                }


            }

            @Override
            public void onFailure(Call<Float> call, Throwable t) {
                Log.e("API Error", "Network error: " + t.getMessage());
            }
        });

    }

    private void loadData()
    {
        String datacorrente=data.getText().toString();

        ContoAPI contoAPI=BaseEndPoint.retrofit.create(ContoAPI.class);
        contoAPI.returnincassocomplessivo(datacorrente).enqueue(new Callback<Float>() {
            @Override
            public void onResponse(Call<Float> call, Response<Float> response) {
                if(response.isSuccessful())
                {
                    Float data=response.body();
                    if (data != null && data!=0.0f) {
                        populateBarChart(data);
                    }
                } else {
                    Log.e("API Error", "Failed to fetch data");
                }

            }

            @Override
            public void onFailure(Call<Float> call, Throwable t) {
                Log.e("API Error", "Network error: " + t.getMessage());
            }
        });
    }



    private void populateBarChart2(Float data) {
        List<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(data, ""));

        PieDataSet dataSet = new PieDataSet(entries, "Incasso Medio");

        dataSet.setColors(ColorTemplate.MATERIAL_COLORS);

        PieData pieData = new PieData(dataSet);

        pieData.setValueFormatter(new PercentFormatter(pieChart));
        pieData.setValueTextSize(17f);

        pieChart.setData(pieData);

        pieChart.invalidate();
        pieChart.animate();

    }

    private void populateBarChart(Float data) {
        List<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(data, ""));

        PieDataSet dataSet = new PieDataSet(entries, "Incasso complessivo");

        dataSet.setColors(ColorTemplate.MATERIAL_COLORS);

        PieData pieData = new PieData(dataSet);

        pieData.setValueFormatter(new PercentFormatter(pieChart));
        pieData.setValueTextSize(17f);

        pieChart.setData(pieData);


        pieChart.invalidate();
        pieChart.animate();

    }


}