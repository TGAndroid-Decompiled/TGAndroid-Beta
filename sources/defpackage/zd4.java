package defpackage;

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
public final class zd4 {
    public static final int c = 0;
    public final bva a = bva.g();
    public boolean b;

    static {
        new zd4(0);
    }

    public zd4(int i) {
        a();
        a();
    }

    public static void b(sm2 sm2Var, nbd nbdVar, int i, Object obj) {
        if (nbdVar == nbd.d) {
            sm2Var.A(i, 3);
            ((p3) obj).b(sm2Var);
            sm2Var.A(i, 4);
            return;
        }
        sm2Var.A(i, nbdVar.b);
        switch (nbdVar.ordinal()) {
            case 0:
                sm2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                sm2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                sm2Var.E(((Long) obj).longValue());
                return;
            case 3:
                sm2Var.E(((Long) obj).longValue());
                return;
            case 4:
                sm2Var.v(((Integer) obj).intValue());
                return;
            case 5:
                sm2Var.t(((Long) obj).longValue());
                return;
            case 6:
                sm2Var.r(((Integer) obj).intValue());
                return;
            case 7:
                sm2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof r61) {
                    sm2Var.p((r61) obj);
                    return;
                } else {
                    sm2Var.z((String) obj);
                    return;
                }
            case 9:
                ((p3) obj).b(sm2Var);
                return;
            case 10:
                p3 p3Var = (p3) obj;
                sm2Var.C(((hy4) p3Var).a(null));
                p3Var.b(sm2Var);
                return;
            case 11:
                if (obj instanceof r61) {
                    sm2Var.p((r61) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                sm2Var.C(length);
                sm2Var.m(bArr, 0, length);
                return;
            case 12:
                sm2Var.C(((Integer) obj).intValue());
                return;
            case 13:
                sm2Var.v(((Integer) obj).intValue());
                return;
            case 14:
                sm2Var.r(((Integer) obj).intValue());
                return;
            case 15:
                sm2Var.t(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                sm2Var.C((intValue << 1) ^ (intValue >> 31));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                sm2Var.E((longValue << 1) ^ (longValue >> 63));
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
        bva bvaVar = this.a;
        int size = bvaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = bvaVar.d(i);
            if (d.getValue() instanceof hy4) {
                hy4 hy4Var = (hy4) d.getValue();
                hy4Var.getClass();
                o39 o39Var = o39.c;
                o39Var.getClass();
                o39Var.a(hy4Var.getClass()).c(hy4Var);
                hy4Var.h();
            }
        }
        if (!bvaVar.c) {
            if (bvaVar.a.size() <= 0) {
                Iterator it = bvaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    lec.d();
                    return;
                }
            } else {
                bvaVar.d(0).getKey().getClass();
                lec.d();
                return;
            }
        }
        if (!bvaVar.c) {
            if (bvaVar.b.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(bvaVar.b);
            }
            bvaVar.b = unmodifiableMap;
            if (bvaVar.e.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = DesugarCollections.unmodifiableMap(bvaVar.e);
            }
            bvaVar.e = unmodifiableMap2;
            bvaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        zd4 zd4Var = new zd4();
        bva bvaVar = this.a;
        if (bvaVar.a.size() <= 0) {
            Iterator it = bvaVar.e().iterator();
            if (!it.hasNext()) {
                return zd4Var;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                lec.d();
                return null;
            }
            entry.getValue();
            throw null;
        }
        Map.Entry d = bvaVar.d(0);
        if (d.getKey() != null) {
            lec.d();
            return null;
        }
        d.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zd4)) {
            return false;
        }
        return this.a.equals(((zd4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public zd4() {
    }
}
