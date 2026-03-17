package com.dpi.rules;

import java.io.BufferedReader;
import java.io.FileReader;

public class RuleLoader {

    public static void loadRules(String file) {

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                line = line.trim();

                if (!line.isEmpty()) {

                    RuleManager.addRule(line);
                }
            }

        } catch (Exception e) {

            System.out.println("Rule file load failed");
        }
    }
}
