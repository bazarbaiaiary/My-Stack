import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    @org.junit.jupiter.api.Test
    void push() {
        Stack s = new Stack();
        s.push(11);
        assertFalse(s.isEmpty());
    }

    @org.junit.jupiter.api.Test
    void pop() {
        Stack s = new Stack();
        s.push(11);
        s.push(22);
        assertEquals(22, s.pop());
        assertEquals(11, s.pop());
    }

    @org.junit.jupiter.api.Test
    void isEmpty() {
        Stack s = new Stack();
        assertTrue(s.isEmpty());
        s.push(10);
        assertFalse(s.isEmpty());
    }

    @org.junit.jupiter.api.Test
    void clear() {
        Stack s = new Stack();
        s.push(20);
        s.push(30);
        s.clear();
        assertTrue(s.isEmpty());
    }
}