package com.Ishika.bfhl.service;

import com.Ishika.bfhl.dto.RequestDTO;
import com.Ishika.bfhl.dto.ResponseDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public ResponseDTO processData(RequestDTO request) {

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        long sum = 0;
        StringBuilder allChars = new StringBuilder();

        for (String item : request.getData()) {

            if (item.matches("\\d+")) {

                long num = Long.parseLong(item);
                sum += num;

                if (num % 2 == 0)
                    evenNumbers.add(item);
                else
                    oddNumbers.add(item);

            } else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                for(char c : item.toCharArray()) {
                    allChars.append(c);
                }

            } else {
                specialCharacters.add(item);
            }
        }

        String concatString = alternateCaps(
                allChars.reverse().toString()
        );

        ResponseDTO response = new ResponseDTO();

        response.setIs_success(true);

        // CHANGE THESE WITH YOUR DETAILS
        response.setUser_id("ishika_chagti_ddmmyyyy");
        response.setEmail("your_email@gmail.com");
        response.setRoll_number("your_roll_number");

        response.setOdd_numbers(oddNumbers);
        response.setEven_numbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(specialCharacters);
        response.setSum(String.valueOf(sum));
        response.setConcat_string(concatString);

        return response;
    }

    private String alternateCaps(String input) {

        StringBuilder result = new StringBuilder();

        for(int i=0;i<input.length();i++) {

            if(i % 2 == 0)
                result.append(Character.toUpperCase(input.charAt(i)));
            else
                result.append(Character.toLowerCase(input.charAt(i)));
        }

        return result.toString();
    }
}