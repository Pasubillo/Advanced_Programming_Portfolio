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
public class Deduplication {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
Set<String> processed=ConcurrentHashMap.newKeySet();AtomicInteger count=new AtomicInteger();for(String id:List.of("a","b","a"))if(processed.add(id))count.incrementAndGet();check(count.get()==2);
System.out.println("PASS");
}}
