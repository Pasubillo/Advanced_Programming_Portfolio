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
public class PriorityDispatch {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
record Task(int priority,String id){}var q=new PriorityQueue<Task>(Comparator.comparingInt(Task::priority).reversed());q.add(new Task(1,"normal"));q.add(new Task(9,"urgent"));check(q.remove().id().equals("urgent"));
System.out.println("PASS");
}}
