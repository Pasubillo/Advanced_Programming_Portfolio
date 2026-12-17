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
public class InventoryLedger {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
var stock=new ConcurrentHashMap<String,Integer>();stock.put("A",10);stock.compute("A",(k,v)->{if(v<3)throw new IllegalStateException();return v-3;});check(stock.get("A")==7);
System.out.println("PASS");
}}
