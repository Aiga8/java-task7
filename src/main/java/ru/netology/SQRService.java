package ru.netology;

public class SQRService {

    // метод считает количество квадратов целых чисел в заданном диапазоне
    public int countSquaresInRange (int rangeFrom, int rangeTo){
        int count = 0;
        for(int i = 10; i <= 99; i++) {
            int square = i * i;
            if(square >= rangeFrom && square <= rangeTo) {
                count++;
            }
        }
        return count;
    }   
}
