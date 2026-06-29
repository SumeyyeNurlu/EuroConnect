package com.euroconnect.core_banking_service.util;

import java.util.Random;

public class IbanGenerator {

    // Verilen para birimine göre (EUR -> Estonya, TRY -> Türkiye) otomatik IBAN üretir
    public static String generateIban(String currency) {
        Random random = new Random();
        StringBuilder digits = new StringBuilder();
        
        // Rastgele 16 haneli hesap numarası üretir
        for (int i = 0; i < 16; i++) {
            digits.append(random.nextInt(10));
        }

        if ("TRY".equalsIgnoreCase(currency)) {
            return "TR" + "62000" + digits.substring(0, 17); // Toplam 26 hane Türkiye formatı
        } else {
            return "EE" + "33123" + digits.substring(0, 15); // Toplam 22 hane Estonya formatı
        }
    }
}