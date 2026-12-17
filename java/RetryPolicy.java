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
public class RetryPolicy {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
AtomicInteger attempts=new AtomicInteger();Supplier<String> call=()->{if(attempts.incrementAndGet()<3)throw new IllegalStateException();return "ok";};String result=null;for(int i=0;i<3;i++){try{result=call.get();break;}catch(IllegalStateException e){if(i==2)throw e;}}check("ok".equals(result));
System.out.println("PASS");
}}
