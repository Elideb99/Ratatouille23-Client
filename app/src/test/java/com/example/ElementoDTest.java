package com.example;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNotNull;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.ArgumentMatchers.notNull;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.myact.GestioneElemento;
import com.example.myact.databinding.ActivityGestioneElementoBinding;
import com.example.myact.model.Elemento;
import com.example.myact.model.ElementoDetails;
import com.example.myact.model.ElementoDetailsDTO;
import com.example.myact.retrofit.ElementoDAPI;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;
import org.junit.runner.RunWith;
import org.junit.Rule;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;
import java.util.Optional;

public class ElementoDTest {


    @Mock
    private ElementoDAPI elementoDAPI;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

   @Test
    public void testEliminaElementotrue() throws IOException
    {
        Call<ResponseBody> call = mock(Call.class);
        when(elementoDAPI.deleteElementoDetails(eq("Tavolo1"), any(ElementoDetailsDTO.class))).thenReturn(call);
        Response<ResponseBody> successResponse = Response.success(null);
        when(call.execute()).thenReturn(successResponse);
        Response<ResponseBody> response = elementoDAPI.deleteElementoDetails("Tavolo1", new ElementoDetailsDTO()).execute();
        assertEquals(200, response.code());

        verify(elementoDAPI).deleteElementoDetails(eq("Tavolo1"), any(ElementoDetailsDTO.class));



    }
    @Test
    public void testEliminaElementoCampiNull() throws IOException
    {
        Call<ResponseBody> call = mock(Call.class);
        when(elementoDAPI.deleteElementoDetails(isNull(), isNull())).thenReturn(call);

        Response<ResponseBody> successResponse = Response.success(null);
        when(call.execute()).thenReturn(successResponse);

        Response<ResponseBody> response = elementoDAPI.deleteElementoDetails(null, null).execute();
        assertEquals(200, response.code());

        verify(elementoDAPI).deleteElementoDetails(isNull(), isNull());
    }

    @Test
    public void testEliminaElementoTavoloNull() throws IOException
    {
        Call<ResponseBody>call=mock(Call.class);
        when(elementoDAPI.deleteElementoDetails(isNull(), any(ElementoDetailsDTO.class))).thenReturn(call);

        Response<ResponseBody> errorResponse = Response.error(404,ResponseBody.create(null, "La stringa tavolo è null"));
        when(call.execute()).thenReturn(errorResponse);
        Response<ResponseBody> response = elementoDAPI.deleteElementoDetails(null, new ElementoDetailsDTO()).execute();
        assertEquals(404, response.code());

        verify(elementoDAPI).deleteElementoDetails(isNull(), any(ElementoDetailsDTO.class));

    }

    @Test
    public void testEliminaElementoClasseNull() throws IOException
    {
        Call<ResponseBody> call = mock(Call.class);
        when(elementoDAPI.deleteElementoDetails(eq("Tavolo1"), isNull())).thenReturn(call);

        Response<ResponseBody> successResponse = Response.success(null);
        when(call.execute()).thenReturn(successResponse);

        Response<ResponseBody> response = elementoDAPI.deleteElementoDetails("Tavolo1", null).execute();

        assertEquals(200, response.code());
        verify(elementoDAPI).deleteElementoDetails(eq("Tavolo1"),isNull());

    }

    @Test
    public void testSaveElementoDetails() throws IOException
    {

        ElementoDetails elementoDetails= new ElementoDetails();
        elementoDetails.setIdElementod(8);
        elementoDetails.setQuantita(3);
        elementoDetails.setNote("Nessuno");
        elementoDetails.setTavolo("Tavolo 2");

        Call<ElementoDetails> call = mock(Call.class);
        when(elementoDAPI.aggiungiElementoDetails(eq(elementoDetails), eq("melanzane"))).thenReturn(call);
        when(call.execute()).thenReturn(Response.success(elementoDetails));
        Response<ElementoDetails> response = elementoDAPI.aggiungiElementoDetails(elementoDetails, "melanzane").execute();

        assert response.isSuccessful();
        ElementoDetails savedElementoDetails = response.body();
        assert savedElementoDetails != null;
        assert savedElementoDetails.getIdElementod() == 8;
        assert savedElementoDetails.getQuantita() == 3;
        assert savedElementoDetails.getNote().equals("Nessuno");
        assert savedElementoDetails.getTavolo().equals("Tavolo 2");

        verify(elementoDAPI).aggiungiElementoDetails(eq(elementoDetails), eq("melanzane"));
    }

    @Test
    public void testSaveElementiDetailsCampiNull() throws IOException
    {

        ElementoDetails elementoDetails = new ElementoDetails();
        elementoDetails.setIdElementod(0);
        elementoDetails.setQuantita(0);
        elementoDetails.setNote(null);
        elementoDetails.setTavolo(null);

        Call<ElementoDetails> call = mock(Call.class);

        when(elementoDAPI.aggiungiElementoDetails(isNull(), isNull())).thenReturn(call);

        when(call.execute()).thenReturn(Response.success(elementoDetails));

        Response<ElementoDetails> response = elementoDAPI.aggiungiElementoDetails(null, null).execute();
        assertTrue(response.isSuccessful());
        ElementoDetails savedElementoDetails = response.body();
        assertNotNull(savedElementoDetails);

        assertEquals(0, savedElementoDetails.getIdElementod());
        assertEquals(0, savedElementoDetails.getQuantita());
        assertNull(savedElementoDetails.getNote());
        assertNull(savedElementoDetails.getTavolo());

        verify(elementoDAPI).aggiungiElementoDetails(isNull(), isNull());

    }

    @Test
    public void testSaveElementiDetailsIntegerToString() throws IOException
    {
        ElementoDetails elementoDetails = new ElementoDetails();
        elementoDetails.setIdElementod(Integer.parseInt("8"));
        elementoDetails.setQuantita(Integer.parseInt("3"));
        elementoDetails.setNote("Nessuno");
        elementoDetails.setTavolo("Tavolo 2");

        Call<ElementoDetails> call = mock(Call.class);

        when(elementoDAPI.aggiungiElementoDetails(eq(elementoDetails), eq("melanzane"))).thenReturn(call);

        when(call.execute()).thenReturn(Response.success(elementoDetails));

        Response<ElementoDetails> response = elementoDAPI.aggiungiElementoDetails(elementoDetails, "melanzane").execute();
        assertTrue(response.isSuccessful());
        ElementoDetails savedElementoDetails = response.body();
        assertNotNull(savedElementoDetails);

        assertEquals(8, savedElementoDetails.getIdElementod());
        assertEquals(3, savedElementoDetails.getQuantita());
        assertEquals("Nessuno",savedElementoDetails.getNote());
        assertEquals("Tavolo 2",savedElementoDetails.getTavolo());

        verify(elementoDAPI).aggiungiElementoDetails(eq(elementoDetails), eq("melanzane"));

    }

    @Test
    public void testSaveElementoDetailsTavoloInteger()throws IOException
    {
        ElementoDetails elementoDetails= new ElementoDetails();
        elementoDetails.setIdElementod(8);
        elementoDetails.setQuantita(3);
        elementoDetails.setNote("Nessuno");
        elementoDetails.setTavolo(String.valueOf(2));

        Call<ElementoDetails> call = mock(Call.class);
        when(elementoDAPI.aggiungiElementoDetails(eq(elementoDetails), eq("melanzane"))).thenReturn(call);
        when(call.execute()).thenReturn(Response.success(elementoDetails));
        Response<ElementoDetails> response = elementoDAPI.aggiungiElementoDetails(elementoDetails, "melanzane").execute();

        assert response.isSuccessful();
        ElementoDetails savedElementoDetails = response.body();
        assert savedElementoDetails != null;
        assert savedElementoDetails.getIdElementod() == 8;
        assert savedElementoDetails.getQuantita() == 3;
        assert savedElementoDetails.getNote().equals("Nessuno");
        assert savedElementoDetails.getTavolo().equals(String.valueOf(2));

        verify(elementoDAPI).aggiungiElementoDetails(eq(elementoDetails), eq("melanzane"));

    }


    @Test
    public void testUpdateElementoDetails() throws IOException {
        Call<ResponseBody> call = mock(Call.class);
        when(elementoDAPI.modificaElementoDetails(eq(1), any(ElementoDetailsDTO.class))).thenReturn(call);
        Response<ResponseBody> successResponse = Response.success(null);
        when(call.execute()).thenReturn(successResponse);
        Response<ResponseBody> response = elementoDAPI.modificaElementoDetails(1, new ElementoDetailsDTO()).execute();
        assertEquals(200, response.code());


        verify(elementoDAPI).modificaElementoDetails(eq(1), any(ElementoDetailsDTO.class));

    }

    @Test
    public void testUpdateElementoDetailsCampiNull() throws IOException
    {
        int idElementod=0;
        Call<ResponseBody> call = mock(Call.class);
        when(elementoDAPI.modificaElementoDetails(eq(idElementod), isNull())).thenReturn(call);
        Response<ResponseBody> successResponse = Response.success(null);
        when(call.execute()).thenReturn(successResponse);
        Response<ResponseBody> response = elementoDAPI.modificaElementoDetails(idElementod, null).execute();
        assertEquals(200, response.code());


        verify(elementoDAPI).modificaElementoDetails(eq(idElementod), isNull());
    }

    @Test
    public void testUpdateElmentoDetailsIdString() throws IOException
    {
        String id = "1";

        Call<ResponseBody> call = mock(Call.class);
        when(elementoDAPI.modificaElementoDetails(eq(Integer.parseInt(id)), any(ElementoDetailsDTO.class))).thenReturn(call);

        Response<ResponseBody> successResponse = Response.success(null);
        when(call.execute()).thenReturn(successResponse);

        Response<ResponseBody> response = elementoDAPI.modificaElementoDetails(Integer.parseInt(id), new ElementoDetailsDTO()).execute();

        assertEquals(200, response.code());

        verify(elementoDAPI).modificaElementoDetails(eq(Integer.parseInt(id)), any(ElementoDetailsDTO.class));

    }



}
