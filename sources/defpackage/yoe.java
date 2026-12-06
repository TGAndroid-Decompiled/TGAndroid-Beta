package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public abstract class yoe {
    public static void a(ArrayList arrayList) {
        boolean z;
        HashMap hashMap = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            as2 as2Var = (as2) obj;
            u73 u73Var = new u73(as2Var);
            for (l79 l79Var : as2Var.b) {
                boolean z2 = as2Var.e;
                v73 v73Var = new v73(l79Var, z2);
                if (!hashMap.containsKey(v73Var)) {
                    hashMap.put(v73Var, new HashSet());
                }
                Set set = (Set) hashMap.get(v73Var);
                if (!set.isEmpty() && !z2) {
                    throw new IllegalArgumentException("Multiple components provide " + l79Var + ".");
                }
                set.add(u73Var);
            }
        }
        for (Set<u73> set2 : hashMap.values()) {
            for (u73 u73Var2 : set2) {
                for (vg3 vg3Var : u73Var2.a.c) {
                    if (vg3Var.c == 0) {
                        l79 l79Var2 = vg3Var.a;
                        if (vg3Var.b == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Set<u73> set3 = (Set) hashMap.get(new v73(l79Var2, z));
                        if (set3 != null) {
                            for (u73 u73Var3 : set3) {
                                u73Var2.b.add(u73Var3);
                                u73Var3.c.add(u73Var2);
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
            u73 u73Var4 = (u73) it.next();
            if (u73Var4.c.isEmpty()) {
                hashSet2.add(u73Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            u73 u73Var5 = (u73) hashSet2.iterator().next();
            hashSet2.remove(u73Var5);
            i++;
            Iterator it2 = u73Var5.b.iterator();
            while (it2.hasNext()) {
                u73 u73Var6 = (u73) it2.next();
                u73Var6.c.remove(u73Var5);
                if (u73Var6.c.isEmpty()) {
                    hashSet2.add(u73Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            u73 u73Var7 = (u73) it3.next();
            if (!u73Var7.c.isEmpty() && !u73Var7.b.isEmpty()) {
                arrayList2.add(u73Var7.a);
            }
        }
        throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
