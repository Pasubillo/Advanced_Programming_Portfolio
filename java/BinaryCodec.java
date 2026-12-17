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
public class BinaryCodec {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
var buffer=ByteBuffer.allocate(12);buffer.putInt(7).putLong(900L).flip();check(buffer.getInt()==7&&buffer.getLong()==900L);
System.out.println("PASS");
}}
