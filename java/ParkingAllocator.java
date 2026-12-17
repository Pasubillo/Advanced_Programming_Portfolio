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
public class ParkingAllocator {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
var free=new TreeSet<>(List.of(1,2,3));var assigned=new HashMap<String,Integer>();assigned.put("car",free.pollFirst());free.add(assigned.remove("car"));check(free.size()==3);
System.out.println("PASS");
}}
