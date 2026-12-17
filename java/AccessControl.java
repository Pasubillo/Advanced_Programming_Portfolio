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
public class AccessControl {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
Map<String,Set<String>> roles=Map.of("nurse",Set.of("read"),"admin",Set.of("read","write"));check(!roles.getOrDefault("nurse",Set.of()).contains("write"));
System.out.println("PASS");
}}
