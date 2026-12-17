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
public class HttpParser {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
String raw="GET /health HTTP/1.1\r\nHost: localhost\r\n\r\n";String[] lines=raw.split("\r\n");String[] request=lines[0].split(" ");check(request.length==3&&request[1].equals("/health"));
System.out.println("PASS");
}}
