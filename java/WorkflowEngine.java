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
public class WorkflowEngine {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
Map<String,Set<String>> transitions=Map.of("NEW",Set.of("APPROVED"),"APPROVED",Set.of("DONE"));String state="NEW";for(String next:List.of("APPROVED","DONE")){check(transitions.getOrDefault(state,Set.of()).contains(next));state=next;}check(state.equals("DONE"));
System.out.println("PASS");
}}
