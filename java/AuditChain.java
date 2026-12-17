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
public class AuditChain {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
byte[] previous=new byte[32];var md=MessageDigest.getInstance("SHA-256");for(String event:List.of("create","update","delete")){md.update(previous);previous=md.digest(event.getBytes(StandardCharsets.UTF_8));}check(previous.length==32);
System.out.println("PASS");
}}
