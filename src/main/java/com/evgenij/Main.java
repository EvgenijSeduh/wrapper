package com.evgenij;

import com.evgenij.text.Noun;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Noun str = new Noun("день", "дня","дней");
        Random rand = new Random();
        for(int i = 0; i<10;i++) {
            System.out.println(str.format(Math.abs(rand.nextInt()%100)));
        }
    }
}