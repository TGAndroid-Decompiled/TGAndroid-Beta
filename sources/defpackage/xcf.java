package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class xcf {
    public static final Class a;
    public static final eff b;
    public static final eff c;
    public static final eff d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = d(false);
        c = d(true);
        d = new Object();
    }

    public static int A(List list) {
        return list.size() << 2;
    }

    public static void B(int i, List list, xid xidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            if (z) {
                dzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += dze.p(((Integer) list.get(i3)).intValue());
                }
                dzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    dzeVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                dzeVar.c(i, 0);
                dzeVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return dze.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, xid xidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            if (z) {
                dzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += dze.t(((Integer) list.get(i3)).intValue());
                }
                dzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    dzeVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                dzeVar.c(i, 0);
                dzeVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, xid xidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            if (z) {
                dzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += dze.t((intValue << 1) ^ (intValue >> 31));
                }
                dzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    dzeVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                dzeVar.c(i, 0);
                dzeVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, xid xidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            int i2 = 0;
            if (z) {
                dzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                dzeVar.g(i3);
                while (i2 < list.size()) {
                    dzeVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                dzeVar.c(i, 5);
                dzeVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, xid xidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            int i2 = 0;
            if (z) {
                dzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                dzeVar.g(i3);
                while (i2 < list.size()) {
                    dzeVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                dzeVar.c(i, 5);
                dzeVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, xid xidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            if (z) {
                dzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += dze.p(((Integer) list.get(i3)).intValue());
                }
                dzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    dzeVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                dzeVar.c(i, 0);
                dzeVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, xid xidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            if (z) {
                dzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                dzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    dzeVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                dzeVar.c(i, 0);
                dzeVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, pcf pcfVar) {
        ite iteVar = (ite) obj;
        int t = dze.t(i << 3);
        int c2 = iteVar.c();
        if (c2 == -1) {
            c2 = pcfVar.zzb(iteVar);
            iteVar.b(c2);
        }
        return l4c.A(c2, c2, t);
    }

    public static int b(int i, List list, pcf pcfVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = dze.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            ite iteVar = (ite) list.get(i2);
            int c2 = iteVar.c();
            if (c2 == -1) {
                c2 = pcfVar.zzb(iteVar);
                iteVar.b(c2);
            }
            m = l4c.A(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof j7f) {
            j7f j7fVar = (j7f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += dze.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static eff d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (eff) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, xid xidVar) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            byte[] bArr = dzeVar.b;
            if (list instanceof w6f) {
                w6f w6fVar = (w6f) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = w6fVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        dzeVar.c(i, 2);
                        int i3 = dzeVar.d;
                        try {
                            int t = dze.t(str.length() * 3);
                            int t2 = dze.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                dzeVar.d = i4;
                                int b2 = jgf.a.b(str, bArr, i4, dzeVar.e());
                                dzeVar.d = i3;
                                dzeVar.g((b2 - i3) - t2);
                                dzeVar.d = b2;
                            } else {
                                dzeVar.g(jgf.a(str));
                                dzeVar.d = jgf.a.b(str, bArr, dzeVar.d, dzeVar.e());
                            }
                        } catch (IndexOutOfBoundsException e) {
                            throw new eze(e);
                        } catch (rgf e2) {
                            dzeVar.d = i3;
                            dze.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                            byte[] bytes = str.getBytes(y3f.a);
                            try {
                                dzeVar.g(bytes.length);
                                dzeVar.k(bytes, 0, bytes.length);
                            } catch (eze e3) {
                                throw e3;
                            } catch (IndexOutOfBoundsException e4) {
                                throw new eze(e4);
                            }
                        }
                    } else {
                        kye kyeVar = (kye) d2;
                        dzeVar.c(i, 2);
                        dzeVar.g(kyeVar.i());
                        dzeVar.k(kyeVar.b, kyeVar.m(), kyeVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                dzeVar.c(i, 2);
                int i6 = dzeVar.d;
                try {
                    int t3 = dze.t(str2.length() * 3);
                    int t4 = dze.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        dzeVar.d = i7;
                        int b3 = jgf.a.b(str2, bArr, i7, dzeVar.e());
                        dzeVar.d = i6;
                        dzeVar.g((b3 - i6) - t4);
                        dzeVar.d = b3;
                    } else {
                        dzeVar.g(jgf.a(str2));
                        dzeVar.d = jgf.a.b(str2, bArr, dzeVar.d, dzeVar.e());
                    }
                } catch (IndexOutOfBoundsException e5) {
                    throw new eze(e5);
                } catch (rgf e6) {
                    dzeVar.d = i6;
                    dze.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(y3f.a);
                    try {
                        dzeVar.g(bytes2.length);
                        dzeVar.k(bytes2, 0, bytes2.length);
                    } catch (eze e7) {
                        throw e7;
                    } catch (IndexOutOfBoundsException e8) {
                        throw new eze(e8);
                    }
                }
            }
        }
    }

    public static void f(int i, List list, xid xidVar, pcf pcfVar) {
        if (list != null && !list.isEmpty()) {
            xidVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                xidVar.h(i, list.get(i2), pcfVar);
            }
        }
    }

    public static void g(int i, List list, xid xidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            int i2 = 0;
            if (z) {
                dzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                dzeVar.g(i3);
                while (i2 < list.size()) {
                    dzeVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                dzeVar.c(i, 1);
                dzeVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(eff effVar, f3f f3fVar, f3f f3fVar2) {
        effVar.getClass();
        iff iffVar = f3fVar.zzb;
        iff iffVar2 = f3fVar2.zzb;
        if (!iffVar2.equals(iff.f)) {
            int i = iffVar.a + iffVar2.a;
            int[] copyOf = Arrays.copyOf(iffVar.b, i);
            System.arraycopy(iffVar2.b, 0, copyOf, iffVar.a, iffVar2.a);
            Object[] copyOf2 = Arrays.copyOf(iffVar.c, i);
            System.arraycopy(iffVar2.c, 0, copyOf2, iffVar.a, iffVar2.a);
            iffVar = new iff(i, copyOf, copyOf2, true);
        }
        f3fVar.zzb = iffVar;
    }

    public static boolean i(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static int j(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int m = dze.m(i) * size;
        if (list instanceof w6f) {
            w6f w6fVar = (w6f) list;
            while (i2 < size) {
                Object d2 = w6fVar.d(i2);
                if (d2 instanceof kye) {
                    int i3 = ((kye) d2).i();
                    m = l4c.A(i3, i3, m);
                } else {
                    m = dze.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof kye) {
                int i4 = ((kye) obj).i();
                m = l4c.A(i4, i4, m);
            } else {
                m = dze.f((String) obj) + m;
            }
            i2++;
        }
        return m;
    }

    public static int k(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof j7f) {
            j7f j7fVar = (j7f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += dze.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, xid xidVar) {
        if (list != null && !list.isEmpty()) {
            xidVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                dze dzeVar = (dze) xidVar.b;
                kye kyeVar = (kye) list.get(i2);
                dzeVar.c(i, 2);
                dzeVar.g(kyeVar.i());
                dzeVar.k(kyeVar.b, kyeVar.m(), kyeVar.i());
            }
        }
    }

    public static void m(int i, List list, xid xidVar, pcf pcfVar) {
        if (list != null && !list.isEmpty()) {
            xidVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                xidVar.k(i, list.get(i2), pcfVar);
            }
        }
    }

    public static void n(int i, List list, xid xidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            int i2 = 0;
            if (z) {
                dzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                dzeVar.g(i3);
                while (i2 < list.size()) {
                    dzeVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                dzeVar.c(i, 5);
                dzeVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = dze.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((kye) list.get(i2)).i();
            m = l4c.A(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof j7f) {
                zu2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += dze.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, xid xidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            if (z) {
                dzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += dze.o(((Long) list.get(i3)).longValue());
                }
                dzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    dzeVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                dzeVar.c(i, 0);
                dzeVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof o3f) {
            o3f o3fVar = (o3f) list;
            int i2 = 0;
            while (i < size) {
                o3fVar.j(i);
                i2 += dze.p(o3fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += dze.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, xid xidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            if (z) {
                dzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += dze.o(((Long) list.get(i3)).longValue());
                }
                dzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    dzeVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                dzeVar.c(i, 0);
                dzeVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof o3f) {
            o3f o3fVar = (o3f) list;
            int i2 = 0;
            while (i < size) {
                o3fVar.j(i);
                i2 += dze.p(o3fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += dze.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, xid xidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            if (z) {
                dzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += dze.o((longValue << 1) ^ (longValue >> 63));
                }
                dzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    dzeVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                dzeVar.c(i, 0);
                dzeVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof o3f) {
            o3f o3fVar = (o3f) list;
            int i2 = 0;
            while (i < size) {
                o3fVar.j(i);
                i2 += dze.t(o3fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += dze.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, xid xidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            int i2 = 0;
            if (z) {
                dzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                dzeVar.g(i3);
                while (i2 < list.size()) {
                    dzeVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                dzeVar.c(i, 1);
                dzeVar.j(longValue);
                i2++;
            }
        }
    }

    public static int x(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof o3f) {
            o3f o3fVar = (o3f) list;
            int i2 = 0;
            while (i < size) {
                o3fVar.j(i);
                int i3 = o3fVar.b[i];
                i2 += dze.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += dze.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, xid xidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            dze dzeVar = (dze) xidVar.b;
            int i2 = 0;
            if (z) {
                dzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                dzeVar.g(i3);
                while (i2 < list.size()) {
                    dzeVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                dzeVar.c(i, 1);
                dzeVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return dze.v(i) * size;
    }
}
