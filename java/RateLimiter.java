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
public class RateLimiter {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
double tokens=3; for(int i=0;i<3;i++) tokens--; if(tokens>=1) throw new AssertionError(); tokens=Math.min(3,tokens+2*.5); check(tokens==1);
System.out.println("PASS");
}}
