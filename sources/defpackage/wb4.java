package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class wb4 {
    public static final int c = 0;
    public final kqa a = kqa.g();
    public boolean b;

    static {
        new wb4(0);
    }

    public wb4(int i) {
        a();
        a();
    }

    public static void b(em2 em2Var, i6d i6dVar, int i, Object obj) {
        if (i6dVar == i6d.d) {
            em2Var.A(i, 3);
            ((p3) obj).b(em2Var);
            em2Var.A(i, 4);
            return;
        }
        em2Var.A(i, i6dVar.b);
        switch (i6dVar.ordinal()) {
            case 0:
                em2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                em2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                em2Var.E(((Long) obj).longValue());
                return;
            case 3:
                em2Var.E(((Long) obj).longValue());
                return;
            case 4:
                em2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                em2Var.t(((Long) obj).longValue());
                return;
            case 6:
                em2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                em2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof n61) {
                    em2Var.p((n61) obj);
                    return;
                } else {
                    em2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(em2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                em2Var.C(((bw4) p3Var).a(null));
                p3Var.b(em2Var);
                return;
            case 11:
                if (obj instanceof n61) {
                    em2Var.p((n61) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                em2Var.C(length);
                em2Var.m(bArr, 0, length);
                return;
            case 12:
                em2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                em2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                em2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                em2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                em2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                em2Var.E((longValue << 1) ^ (longValue >> 63));
                return;
            default:
                return;
        }
    }

    public final void a() {
        Map unmodifiableMap;
        Map unmodifiableMap2;
        if (this.b) {
            return;
        }
        kqa kqaVar = this.a;
        int size = kqaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = kqaVar.d(i);
            if (d.getValue() instanceof bw4) {
                bw4 bw4Var = (bw4) d.getValue();
                bw4Var.getClass();
                dz8 dz8Var = dz8.c;
                dz8Var.getClass();
                dz8Var.a(bw4Var.getClass()).c(bw4Var);
                bw4Var.h();
            }
        }
        if (!kqaVar.c) {
            if (kqaVar.a.size() <= 0) {
                Iterator it = kqaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    xjc.d();
                    return;
                }
            } else {
                kqaVar.d(0).getKey().getClass();
                xjc.d();
                return;
            }
        }
        if (!kqaVar.c) {
            if (kqaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(kqaVar.b);
            }
            kqaVar.b = unmodifiableMap;
            if (kqaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(kqaVar.e);
            }
            kqaVar.e = unmodifiableMap2;
            kqaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        wb4 wb4Var = new wb4();
        kqa kqaVar = this.a;
        if (kqaVar.a.size() <= 0) {
            Iterator it = kqaVar.e().iterator();
            if (!it.hasNext()) {
                return wb4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                xjc.d();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = kqaVar.d(0);
        if (d.getKey() != null) {
            xjc.d();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb4)) {
            return false;
        }
        return this.a.equals(((wb4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public wb4() {
    }
}
