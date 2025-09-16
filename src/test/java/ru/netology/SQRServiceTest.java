package ru.netology;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class SQRServiceTest {

    @Test
    void shouldCountThreeSquaresInRange200To300() {
        SQRService service = new SQRService();

        int rangeFrom = 200;
        int rangeTo = 300;
        int expected = 3;

        int actual = service.countSquaresInRange(rangeFrom, rangeTo);

        assertEquals(expected, actual);
    }

    @Test
    void shouldReturnZeroWhenNoSquaresInRange10To99() {
        SQRService service = new SQRService();

        int rangeFrom = 10;
        int rangeTo = 99;
        int expected = 0;

        int actual = service.countSquaresInRange(rangeFrom, rangeTo);

        assertEquals(expected, actual);
    }

    @Test
    void shouldCountOneSquareWhenRangeStartsWithSquare() {
        SQRService service = new SQRService();

        int rangeFrom = 100;
        int rangeTo = 120;
        int expected = 1;

        int actual = service.countSquaresInRange(rangeFrom, rangeTo);

        assertEquals(expected, actual);
    }


    @Test
    void shouldCountOneSquareWhenRangeEndsWithSquare() {
        SQRService service = new SQRService();

        int rangeFrom = 80;
        int rangeTo = 100;
        int expected = 1;

        int actual = service.countSquaresInRange(rangeFrom, rangeTo);

        assertEquals(expected, actual);
    }


    @Test
    void shouldCountAllSquaresInFullRange100To980() {
        SQRService service = new SQRService();

        int rangeFrom = 100;
        int rangeTo = 9801;
        int expected = 90;

        int actual = service.countSquaresInRange(rangeFrom, rangeTo);

        assertEquals(expected, actual);
    }

    @Test
    void shouldCountAllSquaresWhenRangeExceedsBoundaries() {
        SQRService service = new SQRService();

        int rangeFrom = 50;
        int rangeTo = 10000;
        int expected = 90;

        int actual = service.countSquaresInRange(rangeFrom, rangeTo);

        assertEquals(expected, actual);
    }

    @Test
    void shouldReturnZeroWhenRangeBetweenSquares() {
        SQRService service = new SQRService();

        int rangeFrom = 300;
        int rangeTo = 320;
        int expected = 0;

        int actual = service.countSquaresInRange(rangeFrom, rangeTo);

        assertEquals(expected, actual);
    }
    
}
