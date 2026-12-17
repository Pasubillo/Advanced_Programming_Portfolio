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
public class TaskScheduler {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
try(var executor=Executors.newScheduledThreadPool(1)){var future=executor.schedule(()->42,10,TimeUnit.MILLISECONDS);check(future.get()==42);}
System.out.println("PASS");
}}
