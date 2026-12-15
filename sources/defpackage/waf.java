package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public abstract class waf {
    public static HashMap a(ne1 ne1Var) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("number", yaf.e((String) ne1Var.a));
        hashMap2.put("cvc", yaf.e((String) ne1Var.b));
        hashMap2.put("exp_month", (Integer) ne1Var.m);
        hashMap2.put("exp_year", (Integer) ne1Var.n);
        hashMap2.put("name", yaf.e((String) ne1Var.c));
        hashMap2.put("currency", yaf.e((String) ne1Var.l));
        hashMap2.put("address_line1", yaf.e((String) ne1Var.d));
        hashMap2.put("address_line2", yaf.e((String) ne1Var.e));
        hashMap2.put("address_city", yaf.e((String) ne1Var.f));
        hashMap2.put("address_zip", yaf.e((String) ne1Var.h));
        hashMap2.put("address_state", yaf.e((String) ne1Var.g));
        hashMap2.put("address_country", yaf.e((String) ne1Var.i));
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
