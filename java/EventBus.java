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
public class EventBus {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
List<Consumer<Integer>> handlers=new ArrayList<>();AtomicInteger total=new AtomicInteger();handlers.add(total::addAndGet);handlers.add(x->total.addAndGet(x*2));handlers.forEach(h->h.accept(4));check(total.get()==12);
System.out.println("PASS");
}}
