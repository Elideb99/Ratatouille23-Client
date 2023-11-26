package com.example;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.example.myact.model.Conto;
import com.example.myact.model.ElementoDetails;
import com.example.myact.retrofit.ContoAPI;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;

import retrofit2.Call;
import retrofit2.Response;

public class ContoTest {

    @Mock
    private ContoAPI contoAPI;


    @Before
    public void setUp()
    {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void returnConto() throws IOException
    {
        Call<Conto> call = mock(Call.class);
        when(contoAPI.returnconto(eq("Tavolo1"), eq("2023-09-14"))).thenReturn(call);
        Conto conto = new Conto();

        when(call.execute()).thenReturn(Response.success(conto));
        Response<Conto> response = contoAPI.returnconto("Tavolo1", "2023-09-14").execute();
        assert response.isSuccessful();
        Conto returnedConto = response.body();
        assert returnedConto != null;

    }

    @Test
    public void returnContoTavoloInteger() throws IOException
    {
        Call<Conto> call = mock(Call.class);
        int tavolo=1;
        when(contoAPI.returnconto(eq(String.valueOf(tavolo)), eq("2023-09-14"))).thenReturn(call);
        Conto conto = new Conto();

        when(call.execute()).thenReturn(Response.success(conto));
        Response<Conto> response = contoAPI.returnconto(String.valueOf(tavolo), "2023-09-14").execute();
        assert response.isSuccessful();
        Conto returnedConto = response.body();
        assert returnedConto != null;

    }

    @Test
    public void returnContoCampiNull()throws IOException
    {
        Call<Conto> call = mock(Call.class);
        when(contoAPI.returnconto(isNull(), isNull())).thenReturn(call);
        Conto conto = new Conto();

        when(call.execute()).thenReturn(Response.success(conto));
        Response<Conto> response = contoAPI.returnconto(null, null).execute();
        assert response.isSuccessful();
        Conto returnedConto = response.body();
        assert returnedConto != null;

    }

    @Test
    public void returnContoTavoloNull() throws IOException
    {
        Call<Conto> call = mock(Call.class);
        when(contoAPI.returnconto(isNull(), eq("2023-09-14"))).thenReturn(call);
        Conto conto = new Conto();

        when(call.execute()).thenReturn(Response.success(conto));
        Response<Conto> response = contoAPI.returnconto(null, "2023-09-14").execute();
        assert response.isSuccessful();
        Conto returnedConto = response.body();
        assert returnedConto != null;

    }

    @Test
    public void returnContoDataNull() throws IOException
    {
        Call<Conto> call = mock(Call.class);
        when(contoAPI.returnconto(eq("Tavolo1"), isNull())).thenReturn(call);
        Conto conto = new Conto();

        when(call.execute()).thenReturn(Response.success(conto));
        Response<Conto> response = contoAPI.returnconto("Tavolo1", null).execute();
        assert response.isSuccessful();
        Conto returnedConto = response.body();
        assert returnedConto != null;


    }

    @Test
    public void returnContoDataSbagliata1() throws IOException
    {
        Call<Conto> call = mock(Call.class);
        String incorrectDate="2023/09/14";
        when(contoAPI.returnconto(eq("Tavolo1"), eq(incorrectDate))).thenReturn(call);
        Conto conto = new Conto();

        when(call.execute()).thenReturn(Response.success(conto));
        Response<Conto> response = contoAPI.returnconto("Tavolo1", incorrectDate).execute();
        assert response.isSuccessful();
        Conto returnedConto = response.body();
        assert returnedConto != null;

    }

    @Test
    public void returnContoDataSbagliata2() throws IOException
    {
        Call<Conto> call = mock(Call.class);
        String incorrectDate="202/09/14";
        when(contoAPI.returnconto(eq("Tavolo1"), eq(incorrectDate))).thenReturn(call);
        Conto conto = new Conto();

        when(call.execute()).thenReturn(Response.success(conto));
        Response<Conto> response = contoAPI.returnconto("Tavolo1", incorrectDate).execute();
        assert response.isSuccessful();
        Conto returnedConto = response.body();
        assert returnedConto != null;

    }

    @Test
    public void returnContoDataSbagliata3() throws IOException
    {
        Call<Conto> call = mock(Call.class);
        String incorrectDate="2023/0/14";
        when(contoAPI.returnconto(eq("Tavolo1"), eq(incorrectDate))).thenReturn(call);
        Conto conto = new Conto();

        when(call.execute()).thenReturn(Response.success(conto));
        Response<Conto> response = contoAPI.returnconto("Tavolo1", incorrectDate).execute();
        assert response.isSuccessful();
        Conto returnedConto = response.body();
        assert returnedConto != null;

    }

    @Test
    public void returnContoDataSbagliata4() throws IOException
    {
        Call<Conto> call = mock(Call.class);
        String incorrectDate="2023/09/1";
        when(contoAPI.returnconto(eq("Tavolo1"), eq(incorrectDate))).thenReturn(call);
        Conto conto = new Conto();

        when(call.execute()).thenReturn(Response.success(conto));
        Response<Conto> response = contoAPI.returnconto("Tavolo1", incorrectDate).execute();
        assert response.isSuccessful();
        Conto returnedConto = response.body();
        assert returnedConto != null;

    }

    @Test
    public void returnContoDataSbagliata5() throws IOException
    {
        Call<Conto> call = mock(Call.class);
        String incorrectDate="202/0/1";
        when(contoAPI.returnconto(eq("Tavolo1"), eq(incorrectDate))).thenReturn(call);
        Conto conto = new Conto();

        when(call.execute()).thenReturn(Response.success(conto));
        Response<Conto> response = contoAPI.returnconto("Tavolo1", incorrectDate).execute();
        assert response.isSuccessful();
        Conto returnedConto = response.body();
        assert returnedConto != null;

    }




}
