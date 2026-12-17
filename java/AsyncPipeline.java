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
public class AsyncPipeline {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
var f=CompletableFuture.supplyAsync(()->List.of(1,2,3)).thenApply(xs->xs.stream().mapToInt(x->x*x).sum());check(f.get()==14);
System.out.println("PASS");
}}
