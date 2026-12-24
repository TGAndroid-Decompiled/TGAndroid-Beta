package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class xue {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            os2 os2Var = (os2) obj;
            h83 h83Var = new h83(os2Var);
            for (kb9 kb9Var : os2Var.b) {
                boolean z2 = os2Var.e;
                i83 i83Var = new i83(kb9Var, z2);
                if (!hashMap.containsKey(i83Var)) {
                    hashMap.put(i83Var, new HashSet());
                }
                Set set = (Set) hashMap.get(i83Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + kb9Var + ".");
                }
                set.add(h83Var);
            }
        }
        for (Set<h83> set2 : hashMap.values()) {
            for (h83 h83Var2 : set2) {
                for (ih3 ih3Var : h83Var2.a.c) {
                    if (ih3Var.c == 0) {
                        kb9 kb9Var2 = ih3Var.a;
                        if (ih3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<h83> set3 = (Set) hashMap.get(new i83(kb9Var2, z));
                        if (set3 != null) {
                            for (h83 h83Var3 : set3) {
                                h83Var2.b.add(h83Var3);
                                h83Var3.c.add(h83Var2);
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
            h83 h83Var4 = (h83) it.next();
            if (h83Var4.c.isEmpty()) {
                hashSet2.add(h83Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            h83 h83Var5 = (h83) hashSet2.iterator().next();
            hashSet2.remove(h83Var5);
            i++;
            Iterator it2 = h83Var5.b.iterator();
            while (it2.hasNext()) {
                h83 h83Var6 = (h83) it2.next();
                h83Var6.c.remove(h83Var5);
                if (h83Var6.c.isEmpty()) {
                    hashSet2.add(h83Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            h83 h83Var7 = (h83) it3.next();
            if (!h83Var7.c.isEmpty() && !h83Var7.b.isEmpty()) {
                arrayList2.add(h83Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
