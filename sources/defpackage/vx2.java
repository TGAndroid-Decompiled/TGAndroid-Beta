package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
public final class vx2 implements hu4 {
    public final byte a;

    public vx2(fj5 fj5Var) {
        this.a = (byte) 2;
    }

    @Override
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                sx2 sx2Var = (sx2) obj;
                if (!(sx2Var instanceof xx2)) {
                    return null;
                }
                return (xx2) sx2Var;
            case 1:
                hy2 hy2Var = (hy2) obj;
                hy2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", hy2Var);
                return yj2.e;
            default:
                in7 in7Var = (in7) obj;
                Map a = in7Var.a();
                LinkedHashMap linkedHashMap = in7Var.a;
                Iterator it = a.entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            hp8 hp8Var = (hp8) entry.getKey();
                            String c = fj5.c(System.currentTimeMillis());
                            if (((Set) entry.getValue()).contains(c)) {
                                Object[] objArr = {c};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    in7Var.c(hp8Var, DesugarCollections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    qf6.i(obj2, "duplicate element: ");
                                }
                            } else {
                                hp8Var.getClass();
                                in7Var.b();
                                linkedHashMap.remove(hp8Var);
                            }
                        }
                    } else {
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        hp8 hp8Var2 = fj5.c;
                        if (i == 0) {
                            hp8Var2.getClass();
                            in7Var.b();
                            linkedHashMap.remove(hp8Var2);
                        } else {
                            in7Var.c(hp8Var2, Long.valueOf(j));
                        }
                    }
                }
                return null;
        }
    }

    public vx2(byte b) {
        this.a = b;
    }
}
