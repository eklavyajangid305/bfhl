package com.bajaj.main.service;

import com.bajaj.main.dto.BfhlRequest;
import com.bajaj.main.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    
    private static final String FULL_NAME   = "eklavya_jangid";   
    private static final String DOB         = "30012005";        
    private static final String EMAIL       = "eklavyajangid230712@acropolis.in";  
    private static final String ROLL_NUMBER = "0827CI231040";     

    @Override
    public BfhlResponse processData(BfhlRequest request) {

        List<String> data = request.getData();

        
        List<String> oddNumbers        = new ArrayList<>();
        List<String> evenNumbers       = new ArrayList<>();
        List<String> alphabets         = new ArrayList<>();  // will store in UPPERCASE
        List<String> specialCharacters = new ArrayList<>();

        long totalSum = 0;

        
        for (String item : data) {

            if (isNumber(item)) {
                long num = Long.parseLong(item);
                totalSum += num;

               
                if (num % 2 == 0) {
                    evenNumbers.add(item);  
                } else {
                    oddNumbers.add(item);   
                }

            } else if (isAlphabet(item)) {
                
                alphabets.add(item.toUpperCase());

            } else {
                
                specialCharacters.add(item);
            }
        }

        String concatString = buildConcatString(alphabets);

       
        BfhlResponse response = new BfhlResponse();
        response.setSuccess(true);
        response.setUserId(FULL_NAME + "_" + DOB);   
        response.setEmail(EMAIL);
        response.setRollNumber(ROLL_NUMBER);
        response.setOddNumbers(oddNumbers);
        response.setEvenNumbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecialCharacters(specialCharacters);
        response.setSum(String.valueOf(totalSum));    
        response.setConcatString(concatString);

        return response;
    }

    private boolean isNumber(String s) {
        try {
            Long.parseLong(s);  
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isAlphabet(String s) {
        return s != null && !s.isEmpty() && s.chars().allMatch(Character::isLetter);
    }

    private String buildConcatString(List<String> alphabets) {

        List<String> reversed = new ArrayList<>(alphabets);
        Collections.reverse(reversed);

        String joined = String.join("", reversed);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < joined.length(); i++) {
            char c = joined.charAt(i);
            if (i % 2 == 0) {
                sb.append(Character.toUpperCase(c)); 
            } else {
                sb.append(Character.toLowerCase(c)); 
            }
        }

        return sb.toString();
    }
}