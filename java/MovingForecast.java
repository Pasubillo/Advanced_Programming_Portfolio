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
public class MovingForecast {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
var sales=List.of(100,120,140,160);double forecast=sales.subList(1,4).stream().mapToInt(Integer::intValue).average().orElseThrow();check(forecast==140);
System.out.println("PASS");
}}
