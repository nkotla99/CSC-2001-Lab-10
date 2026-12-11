import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HashTableTest {
    HashTable<Integer, String> test = HashTable.emptyHashTable();

    @Test
    void setAndGetItemTest(){
        test.setItem(1, "hello");
        test.setItem(6, "hi!");
        //IO.println(test.getItem(1));
        IO.println(test.getItem(1));
        assertTrue(test.contains(6));
    }

    @Test
    void setAndRemoveItemTest(){
        test.setItem(1, "hello");
        test.setItem(1, "heblo");
        IO.println(test.getItem(1));

        test.setItem(2, "heclo");
        test.setItem(3, "hedlo");
        test.setItem(8, "heyllo");
        test.setItem(4, "hezllo");
        test.setItem(9, "hezllo");
        test.setItem(13, "heckllo");

        IO.println(test.size());
        assertTrue(test.contains(3));
        assertTrue(test.contains(8));
        IO.print(test.removeItem(3));
        assertFalse(test.contains(3));
    }

    @Test
    void entriesTest(){
        test.setItem(1, "a");
        test.setItem(2, "b");
        test.setItem(3, "c");
        test.setItem(4, "d");
        test.setItem(5, "e");
        test.setItem(6, "f");

        IO.println(test.entries());
    }


}