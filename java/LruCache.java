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
public class LruCache {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
var cache=new LinkedHashMap<Integer,String>(4,.75f,true); cache.put(1,"a");cache.put(2,"b");cache.get(1);cache.put(3,"c");cache.remove(cache.keySet().iterator().next());check(!cache.containsKey(2));
System.out.println("PASS");
}}
