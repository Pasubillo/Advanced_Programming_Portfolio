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
public class SlidingWindow {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
Deque<Long> events=new ArrayDeque<>();for(long now:new long[]{0,1,2,11}){while(!events.isEmpty()&&events.peekFirst()<=now-10)events.removeFirst();events.addLast(now);}check(events.size()==2);
System.out.println("PASS");
}}
