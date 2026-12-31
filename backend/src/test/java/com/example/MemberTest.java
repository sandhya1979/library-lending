package com.example;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class MemberTest {
    @Test
    void cannotBorrowMoreThanThreeBooks() {
        var member = new Member("Asha");
        member.borrow(new Book("Emma"));
        member.borrow(new Book("Dune"));
        member.borrow(new Book("Ulysses"));

        assertThrows(IllegalStateException.class,
                () -> member.borrow(new Book("Beloved")));
    }
}