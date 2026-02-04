// TabooTest.java
// Taboo class tests -- nothing provided.

import java.util.*;

import junit.framework.TestCase;

public class TabooTest extends TestCase {

    public void testnoFollow1(){
        List<String> rules = Arrays.asList("a", "c","a" ,"b");
        Taboo<String> t = new Taboo<>(rules);
        assertTrue(Arrays.deepEquals( t.noFollow("a").toArray() , new String[]{"b","c"} ));
        assertTrue(Arrays.deepEquals( t.noFollow("c").toArray() , new String[]{"a"} ));
        assertTrue( t.noFollow("b").isEmpty());
        assertTrue( t.noFollow("x").isEmpty());
    }
    public void testnoFollow2(){
        List<Integer> rules = Arrays.asList(1,2, null,3,1);
        Taboo<Integer> t = new Taboo<>(rules);
        assertTrue(Arrays.deepEquals( t.noFollow(1).toArray() , new Integer[]{2} ));
        assertTrue(Arrays.deepEquals( t.noFollow(3).toArray() , new Integer[]{1} ));
        assertTrue( t.noFollow(2).isEmpty());
        assertTrue( t.noFollow(45).isEmpty());
    }
    public void testReduce1(){

        List<String> rules = Arrays.asList("a", "c","a" ,"b");
        Taboo<String> t = new Taboo<>(rules);
        List<String> input = new ArrayList<>(Arrays.asList("a", "c", "b", "x", "c", "a"));
        t.reduce(input);
        assertEquals(Arrays.asList("a", "x", "c"), input);
        input = new ArrayList<>();
        t.reduce(input);
        assertTrue(input.isEmpty());

    }
    public void testReduce2(){
        List<Integer> rules = Arrays.asList(1,2, null,3,1);
        Taboo<Integer> t = new Taboo<>(rules);
        List<Integer> input = new ArrayList<>(Arrays.asList(1,1,1,1,1,1));
        t.reduce(input);
        assertEquals(Arrays.asList(1,1,1,1,1,1), input);
        input = new ArrayList<>(Arrays.asList(1,2,1,3,1,1));
        t.reduce(input);
        assertEquals(Arrays.asList(1,1,3), input);

    }
    public void testReduce3(){
        List<String> rules = Arrays.asList("a", "c",null,"a" ,"b");
        Taboo<String> taboo = new Taboo<>(rules);
        List<String> input = new ArrayList<>(Arrays.asList("a", "c", "b", "x", "c", "a"));
        taboo.reduce(input);
        assertEquals(Arrays.asList("a", "x", "c","a"), input);


    }
    public void testReduce4(){
        List<String> rules = Arrays.asList("r","z","i","o");
        Taboo<String> taboo = new Taboo<>(rules);
        List<String> input = new ArrayList<>(Arrays.asList("a", "c", "b", "x", "c", "a"));
        taboo.reduce(input);
        assertEquals(Arrays.asList("a", "c", "b", "x", "c", "a"), input);


    }





}
