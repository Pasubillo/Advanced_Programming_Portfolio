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
public class DependencyInjection {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
interface Service{String run();} Map<Class<?>,Supplier<?>> registry=new HashMap<>();registry.put(Service.class,()->(Service)()->"ready");Service s=Service.class.cast(registry.get(Service.class).get());check(s.run().equals("ready"));
System.out.println("PASS");
}}
