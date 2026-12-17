import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;
import java.util.stream.*;
import java.security.*;
import javax.crypto.*;
import javax.crypto.spec.*;
import java.nio.*;
import java.nio.file.*;
import java.nio.charset.*;
import java.math.*;
public class ParallelReduction {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
try(var pool=Executors.newFixedThreadPool(2)){var a=pool.submit(()->IntStream.range(0,50).sum());var b=pool.submit(()->IntStream.range(50,100).sum());check(a.get()+b.get()==4950);}
System.out.println("PASS");
}}
