package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public final class wx2 implements rs4 {
    public final byte a;

    public wx2(sg5 sg5Var) {
        this.a = (byte) 2;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                tx2 tx2Var = (tx2) obj;
                if (!(tx2Var instanceof yx2)) {
                    return null;
                }
                return (yx2) tx2Var;
            case 1:
                iy2 iy2Var = (iy2) obj;
                iy2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", iy2Var);
                return pmf.e;
            default:
                bl7 bl7Var = (bl7) obj;
                Map a = bl7Var.a();
                LinkedHashMap linkedHashMap = bl7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            bm8 bm8Var = (bm8) entry.getKey();
                            String c = sg5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    bl7Var.c(bm8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    kr5.q(obj2, "duplicate element: ");
                                }
                            } else {
                                bm8Var.getClass();
                                bl7Var.b();
                                linkedHashMap.remove(bm8Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        bm8 bm8Var2 = sg5.c;
                        if (i == 0) {
                            bm8Var2.getClass();
                            bl7Var.b();
                            linkedHashMap.remove(bm8Var2);
                        } else {
                            bl7Var.c(bm8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public wx2(byte b) {
        this.a = b;
    }
}
