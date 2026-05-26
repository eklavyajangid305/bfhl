package com.bajaj.main.service;

import com.bajaj.main.dto.BfhlRequest;
import com.bajaj.main.dto.BfhlResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BfhlServiceImplTest {

    private BfhlServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new BfhlServiceImpl();
    }

    @Test
    void testExampleA_mixedInput() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("a", "1", "334", "4", "R", "$"));

        BfhlResponse response = service.processData(request);

        assertTrue(response.isSuccess());
        assertEquals(List.of("1"),        response.getOddNumbers());
        assertEquals(List.of("334", "4"), response.getEvenNumbers());
        assertEquals(List.of("A", "R"),   response.getAlphabets());
        assertEquals(List.of("$"),        response.getSpecialCharacters());
        assertEquals("339",               response.getSum());
        assertEquals("Ra",                response.getConcatString());
    }

    @Test
    void testExampleC_onlyAlphabets() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("A", "ABCD", "DOE"));

        BfhlResponse response = service.processData(request);

        assertTrue(response.isSuccess());
        assertEquals(List.of(),                     response.getOddNumbers());
        assertEquals(List.of(),                     response.getEvenNumbers());
        assertEquals(List.of("A", "ABCD", "DOE"),   response.getAlphabets());
        assertEquals(List.of(),                     response.getSpecialCharacters());
        assertEquals("0",                           response.getSum());
        assertEquals("EoDdCbAa",                    response.getConcatString());
    }

    @Test
    void testOnlyNumbers() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("2", "3", "10"));

        BfhlResponse response = service.processData(request);

        assertEquals(List.of("3"),      response.getOddNumbers());
        assertEquals(List.of("2", "10"),response.getEvenNumbers());
        assertEquals("15",              response.getSum());
        assertEquals("",                response.getConcatString()); 
    }

    @Test
    void testEmptyInput() {
        BfhlRequest request = new BfhlRequest();
        request.setData(List.of());

        BfhlResponse response = service.processData(request);

        assertTrue(response.isSuccess());
        assertEquals("0", response.getSum());
        assertEquals("",  response.getConcatString());
    }
}