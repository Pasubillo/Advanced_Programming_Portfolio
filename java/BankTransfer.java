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
public class BankTransfer {
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public static void main(String[] args) throws Exception {
var balances=new HashMap<String,BigDecimal>();balances.put("A",new BigDecimal("100"));balances.put("B",BigDecimal.ZERO);var amount=new BigDecimal("25");synchronized(balances){check(balances.get("A").compareTo(amount)>=0);balances.put("A",balances.get("A").subtract(amount));balances.put("B",balances.get("B").add(amount));}check(balances.get("B").equals(amount));
System.out.println("PASS");
}}
