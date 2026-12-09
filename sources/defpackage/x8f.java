package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class x8f {
    public static HashMap a(ke1 ke1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", y8f.e((String) ke1Var.a));
        hashMap2.put("cvc", y8f.e((String) ke1Var.b));
        hashMap2.put("exp_month", (Integer) ke1Var.m);
        hashMap2.put("exp_year", (Integer) ke1Var.n);
        hashMap2.put("name", y8f.e((String) ke1Var.c));
        hashMap2.put("currency", y8f.e((String) ke1Var.l));
        hashMap2.put("address_line1", y8f.e((String) ke1Var.d));
        hashMap2.put("address_line2", y8f.e((String) ke1Var.e));
        hashMap2.put("address_city", y8f.e((String) ke1Var.f));
        hashMap2.put("address_zip", y8f.e((String) ke1Var.h));
        hashMap2.put("address_state", y8f.e((String) ke1Var.g));
        hashMap2.put("address_country", y8f.e((String) ke1Var.i));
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
