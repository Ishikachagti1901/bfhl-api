package com.Ishika.bfhl;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.Ishika.bfhl.dto.RequestDTO;
import com.Ishika.bfhl.dto.ResponseDTO;
import com.Ishika.bfhl.service.BfhlServiceImpl;

public class BFHLServiceTest {

    @Test
    public void testProcessData() {

        BfhlServiceImpl service = new BfhlServiceImpl();

        RequestDTO request = new RequestDTO();

        request.setData(
                Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b")
        );

        ResponseDTO response = service.processData(request);

        assertTrue(response.isIs_success());

        assertEquals("103", response.getSum());

        assertEquals(
                Arrays.asList("2", "4", "92"),
                response.getEven_numbers()
        );

        assertEquals(
                Arrays.asList("5"),
                response.getOdd_numbers()
        );

        assertEquals(
                Arrays.asList("A", "Y", "B"),
                response.getAlphabets()
        );

        assertEquals(
                Arrays.asList("&", "-", "*"),
                response.getSpecial_characters()
        );

        assertEquals("ByA", response.getConcat_string());
    }
}