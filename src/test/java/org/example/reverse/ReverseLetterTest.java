package org.example.reverse;

import org.example.Reverse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class ReverseLetterTest {
    private Reverse reverse = new Reverse();

    @Test
    public void reverse_shouldReverseString() {
        String result = reverse.reverse("J@va the be$t!123");
        Assertions.assertEquals("t@eb eht av$J!123", result);
    }

    @Test
    public void reverse_shouldReturnEmptyString_whenInputIsEmpty() {
        String result = reverse.reverse("");
        Assertions.assertEquals("", result);
    }

    @Test
    public void reverse_shouldReturnSameChar() {
        String result = reverse.reverse("a");
        Assertions.assertEquals("a", result);
    }

    @Test
    public void reverse_shouldKeepNonLettersInPlace() {
        String result = reverse.reverse("123 !@#");
        Assertions.assertEquals("123 !@#", result);
    }

    @Test
    public void reverse_shouldReverseOnlyLetters() {
        String result = reverse.reverse("abcd");
        Assertions.assertEquals("dcba", result);
    }

    @Test
    public void reverse_shouldKeepNonLettersInPlace_whenLettersAreMixedWithSymbols() {
        String result = reverse.reverse("a!b@c");
        Assertions.assertEquals("c!b@a", result);
    }

    @Test
    public void reverse_shouldPreserveLetterCase() {
        String result = reverse.reverse("JaVa");
        Assertions.assertEquals("aVaJ", result);
    }

    @Test
    public void reverse_shouldReturnEmptyString_ifContainsNull() {
        String result = reverse.reverse(null);
        Assertions.assertEquals("", result);
    }

}

