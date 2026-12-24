package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class znf {
    public static HashMap a(eg1 eg1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", aof.e((String) eg1Var.a));
        hashMap2.put("cvc", aof.e((String) eg1Var.b));
        hashMap2.put("exp_month", (Integer) eg1Var.m);
        hashMap2.put("exp_year", (Integer) eg1Var.n);
        hashMap2.put("name", aof.e((String) eg1Var.c));
        hashMap2.put("currency", aof.e((String) eg1Var.l));
        hashMap2.put("address_line1", aof.e((String) eg1Var.d));
        hashMap2.put("address_line2", aof.e((String) eg1Var.e));
        hashMap2.put("address_city", aof.e((String) eg1Var.f));
        hashMap2.put("address_zip", aof.e((String) eg1Var.h));
        hashMap2.put("address_state", aof.e((String) eg1Var.g));
        hashMap2.put("address_country", aof.e((String) eg1Var.i));
        Iterator it = new HashSet(hashMap2.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (hashMap2.get(str) == null) {
                hashMap2.remove(str);
            }
        }
        hashMap.put("card", hashMap2);
        return hashMap;
    }
}
