package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public final class yx2 implements ws4 {
    public final byte a;

    public yx2(wh5 wh5Var) {
        this.a = (byte) 2;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                vx2 vx2Var = (vx2) obj;
                if (!(vx2Var instanceof ay2)) {
                    return null;
                }
                return (ay2) vx2Var;
            case 1:
                ky2 ky2Var = (ky2) obj;
                ky2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", ky2Var);
                return hof.e;
            default:
                dm7 dm7Var = (dm7) obj;
                Map a = dm7Var.a();
                LinkedHashMap linkedHashMap = dm7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            kn8 kn8Var = (kn8) entry.getKey();
                            String c = wh5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    dm7Var.c(kn8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    wd6.h(obj2, "duplicate element: ");
                                }
                            } else {
                                kn8Var.getClass();
                                dm7Var.b();
                                linkedHashMap.remove(kn8Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        kn8 kn8Var2 = wh5.c;
                        if (i == 0) {
                            kn8Var2.getClass();
                            dm7Var.b();
                            linkedHashMap.remove(kn8Var2);
                        } else {
                            dm7Var.c(kn8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public yx2(byte b) {
        this.a = b;
    }
}
