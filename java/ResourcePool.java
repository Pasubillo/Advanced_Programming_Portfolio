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
public class ResourcePool {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
var pool=new ArrayBlockingQueue<String>(2);pool.add("resource1");pool.add("resource2");String resource=pool.take();try{check(pool.size()==1);}finally{pool.put(resource);}check(pool.size()==2);
System.out.println("PASS");
}}
