package catalog.check;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import static org.junit.Assert.*;

public class TestSomethingTest {

    @Test
    public void testSomething() {
        TestSomething testSomething = new TestSomething();
        assertNotNull(testSomething);
    }

    @Test
    public void listTest(){
        List<String> l1 = new ArrayList<>();
        List<String> l2 = new ArrayList<>();
        l1.add("a");
        l2.add("a");
        assertFalse(l1.stream().noneMatch(l2::contains));
    }

    List<Integer> list = List.of(1, 2, 3);

    @Test
    public void testPredicate(){

        List<Integer> productConfigurationActions = new ArrayList<>();
        //productConfigurationActions.add(1);
        productConfigurationActions.removeIf(isRemoveTrue());

        assertTrue(productConfigurationActions.isEmpty());
    }

    private Predicate<? super Integer> isRemoveTrue() {
        return i -> {
            System.out.println("i = " + i);
            return list.contains(i);
        };
    }

}