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
public class FraudRules {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
record Tx(double amount,int attempts){} var tx=new Tx(15000,6);List<Predicate<Tx>> rules=List.of(t->t.amount()>10000,t->t.attempts()>5);check(rules.stream().filter(p->p.test(tx)).count()==2);
System.out.println("PASS");
}}
