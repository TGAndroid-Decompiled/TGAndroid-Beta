package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class x5f {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            yu2 yu2Var = (yu2) obj;
            wa3 wa3Var = new wa3(yu2Var);
            for (ei9 ei9Var : yu2Var.b) {
                boolean z2 = yu2Var.e;
                xa3 xa3Var = new xa3(ei9Var, z2);
                if (!hashMap.containsKey(xa3Var)) {
                    hashMap.put(xa3Var, new HashSet());
                }
                Set set = (Set) hashMap.get(xa3Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + ei9Var + ".");
                }
                set.add(wa3Var);
            }
        }
        for (Set<wa3> set2 : hashMap.values()) {
            for (wa3 wa3Var2 : set2) {
                for (fl3 fl3Var : wa3Var2.a.c) {
                    if (fl3Var.c == 0) {
                        ei9 ei9Var2 = fl3Var.a;
                        if (fl3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<wa3> set3 = (Set) hashMap.get(new xa3(ei9Var2, z));
                        if (set3 != null) {
                            for (wa3 wa3Var3 : set3) {
                                wa3Var2.b.add(wa3Var3);
                                wa3Var3.c.add(wa3Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Set set4 : hashMap.values()) {
            hashSet.addAll(set4);
        }
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            wa3 wa3Var4 = (wa3) it.next();
            if (wa3Var4.c.isEmpty()) {
                hashSet2.add(wa3Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            wa3 wa3Var5 = (wa3) hashSet2.iterator().next();
            hashSet2.remove(wa3Var5);
            i++;
            Iterator it2 = wa3Var5.b.iterator();
            while (it2.hasNext()) {
                wa3 wa3Var6 = (wa3) it2.next();
                wa3Var6.c.remove(wa3Var5);
                if (wa3Var6.c.isEmpty()) {
                    hashSet2.add(wa3Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            wa3 wa3Var7 = (wa3) it3.next();
            if (!wa3Var7.c.isEmpty() && !wa3Var7.b.isEmpty()) {
                arrayList2.add(wa3Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
