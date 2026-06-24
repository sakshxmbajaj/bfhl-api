package com.saksham.bhfl_api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.saksham.bhfl_api.dto.RequestDTO;
import com.saksham.bhfl_api.dto.ResponseDTO;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public ResponseDTO process(RequestDTO request) {

        List<String> odd = new ArrayList<>();
        List<String> even = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> special = new ArrayList<>();

        long sum = 0;

        StringBuilder allChars = new StringBuilder();

        for(String s : request.getData()) {

            if(s.matches("\\d+")) {

                int num = Integer.parseInt(s);

                sum += num;

                if(num % 2 == 0)
                    even.add(s);
                else
                    odd.add(s);

            }

            else if(s.matches("[a-zA-Z]+")) {

                alphabets.add(s.toUpperCase());

                allChars.append(s);

            }

            else {

                special.add(s);

            }

        }

        String concat = alternatingCaps(
                new StringBuilder(allChars.toString())
                        .reverse()
                        .toString()
        );

        ResponseDTO response = new ResponseDTO();

        response.setIs_success(true);

        // CHANGE THESE TO YOUR DETAILS
        response.setUser_id("saksham_bajaj_27062005");
        response.setEmail("saksham0875.be23@chitkara.edu.in");
        response.setRoll_number("2310990875");

        response.setOdd_numbers(odd);
        response.setEven_numbers(even);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(special);

        response.setSum(String.valueOf(sum));

        response.setConcat_string(concat);

        return response;
    }


    private String alternatingCaps(String s){

        StringBuilder ans = new StringBuilder();

        for(int i=0;i<s.length();i++){

            if(i%2==0)
                ans.append(Character.toUpperCase(s.charAt(i)));

            else
                ans.append(Character.toLowerCase(s.charAt(i)));

        }

        return ans.toString();
    }

}