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
public class FileIntegrity {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
Path p=Files.createTempFile("portfolio",".txt");try{Files.writeString(p,"sample");var md=MessageDigest.getInstance("SHA-256");byte[] a=md.digest(Files.readAllBytes(p));Files.writeString(p,"changed");check(!Arrays.equals(a,md.digest(Files.readAllBytes(p))));}finally{Files.deleteIfExists(p);}
System.out.println("PASS");
}}
