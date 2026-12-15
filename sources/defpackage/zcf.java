package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class zcf {
    public static final Class a;
    public static final gff b;
    public static final gff c;
    public static final gff d;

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

    public static void B(int i, List list, zid zidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            if (z) {
                fzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += fze.p(((Integer) list.get(i3)).intValue());
                }
                fzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    fzeVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                fzeVar.c(i, 0);
                fzeVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return fze.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, zid zidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            if (z) {
                fzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += fze.t(((Integer) list.get(i3)).intValue());
                }
                fzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    fzeVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                fzeVar.c(i, 0);
                fzeVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, zid zidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            if (z) {
                fzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += fze.t((intValue << 1) ^ (intValue >> 31));
                }
                fzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    fzeVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                fzeVar.c(i, 0);
                fzeVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, zid zidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            int i2 = 0;
            if (z) {
                fzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                fzeVar.g(i3);
                while (i2 < list.size()) {
                    fzeVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                fzeVar.c(i, 5);
                fzeVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, zid zidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            int i2 = 0;
            if (z) {
                fzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                fzeVar.g(i3);
                while (i2 < list.size()) {
                    fzeVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                fzeVar.c(i, 5);
                fzeVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, zid zidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            if (z) {
                fzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += fze.p(((Integer) list.get(i3)).intValue());
                }
                fzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    fzeVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                fzeVar.c(i, 0);
                fzeVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, zid zidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            if (z) {
                fzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                fzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    fzeVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                fzeVar.c(i, 0);
                fzeVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, rcf rcfVar) {
        kte kteVar = (kte) obj;
        int t = fze.t(i << 3);
        int c2 = kteVar.c();
        if (c2 == -1) {
            c2 = rcfVar.zzb(kteVar);
            kteVar.b(c2);
        }
        return n4c.A(c2, c2, t);
    }

    public static int b(int i, List list, rcf rcfVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = fze.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            kte kteVar = (kte) list.get(i2);
            int c2 = kteVar.c();
            if (c2 == -1) {
                c2 = rcfVar.zzb(kteVar);
                kteVar.b(c2);
            }
            m = n4c.A(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof l7f) {
            l7f l7fVar = (l7f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fze.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static gff d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (gff) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, zid zidVar) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            byte[] bArr = fzeVar.b;
            if (list instanceof y6f) {
                y6f y6fVar = (y6f) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object d2 = y6fVar.d(i2);
                    if (d2 instanceof String) {
                        String str = (String) d2;
                        fzeVar.c(i, 2);
                        int i3 = fzeVar.d;
                        try {
                            int t = fze.t(str.length() * 3);
                            int t2 = fze.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                fzeVar.d = i4;
                                int b2 = lgf.a.b(str, bArr, i4, fzeVar.e());
                                fzeVar.d = i3;
                                fzeVar.g((b2 - i3) - t2);
                                fzeVar.d = b2;
                            } else {
                                fzeVar.g(lgf.a(str));
                                fzeVar.d = lgf.a.b(str, bArr, fzeVar.d, fzeVar.e());
                            }
                        } catch (IndexOutOfBoundsException e) {
                            throw new gze(e);
                        } catch (tgf e2) {
                            fzeVar.d = i3;
                            fze.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
                            byte[] bytes = str.getBytes(a4f.a);
                            try {
                                fzeVar.g(bytes.length);
                                fzeVar.k(bytes, 0, bytes.length);
                            } catch (gze e3) {
                                throw e3;
                            } catch (IndexOutOfBoundsException e4) {
                                throw new gze(e4);
                            }
                        }
                    } else {
                        mye myeVar = (mye) d2;
                        fzeVar.c(i, 2);
                        fzeVar.g(myeVar.i());
                        fzeVar.k(myeVar.b, myeVar.m(), myeVar.i());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                fzeVar.c(i, 2);
                int i6 = fzeVar.d;
                try {
                    int t3 = fze.t(str2.length() * 3);
                    int t4 = fze.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        fzeVar.d = i7;
                        int b3 = lgf.a.b(str2, bArr, i7, fzeVar.e());
                        fzeVar.d = i6;
                        fzeVar.g((b3 - i6) - t4);
                        fzeVar.d = b3;
                    } else {
                        fzeVar.g(lgf.a(str2));
                        fzeVar.d = lgf.a.b(str2, bArr, fzeVar.d, fzeVar.e());
                    }
                } catch (IndexOutOfBoundsException e5) {
                    throw new gze(e5);
                } catch (tgf e6) {
                    fzeVar.d = i6;
                    fze.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e6);
                    byte[] bytes2 = str2.getBytes(a4f.a);
                    try {
                        fzeVar.g(bytes2.length);
                        fzeVar.k(bytes2, 0, bytes2.length);
                    } catch (gze e7) {
                        throw e7;
                    } catch (IndexOutOfBoundsException e8) {
                        throw new gze(e8);
                    }
                }
            }
        }
    }

    public static void f(int i, List list, zid zidVar, rcf rcfVar) {
        if (list != null && !list.isEmpty()) {
            zidVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                zidVar.h(i, list.get(i2), rcfVar);
            }
        }
    }

    public static void g(int i, List list, zid zidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            int i2 = 0;
            if (z) {
                fzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                fzeVar.g(i3);
                while (i2 < list.size()) {
                    fzeVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                fzeVar.c(i, 1);
                fzeVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(gff gffVar, h3f h3fVar, h3f h3fVar2) {
        gffVar.getClass();
        kff kffVar = h3fVar.zzb;
        kff kffVar2 = h3fVar2.zzb;
        if (!kffVar2.equals(kff.f)) {
            int i = kffVar.a + kffVar2.a;
            int[] copyOf = Arrays.copyOf(kffVar.b, i);
            System.arraycopy(kffVar2.b, 0, copyOf, kffVar.a, kffVar2.a);
            Object[] copyOf2 = Arrays.copyOf(kffVar.c, i);
            System.arraycopy(kffVar2.c, 0, copyOf2, kffVar.a, kffVar2.a);
            kffVar = new kff(i, copyOf, copyOf2, true);
        }
        h3fVar.zzb = kffVar;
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
        int m = fze.m(i) * size;
        if (list instanceof y6f) {
            y6f y6fVar = (y6f) list;
            while (i2 < size) {
                Object d2 = y6fVar.d(i2);
                if (d2 instanceof mye) {
                    int i3 = ((mye) d2).i();
                    m = n4c.A(i3, i3, m);
                } else {
                    m = fze.f((String) d2) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof mye) {
                int i4 = ((mye) obj).i();
                m = n4c.A(i4, i4, m);
            } else {
                m = fze.f((String) obj) + m;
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
        if (list instanceof l7f) {
            l7f l7fVar = (l7f) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fze.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, zid zidVar) {
        if (list != null && !list.isEmpty()) {
            zidVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                fze fzeVar = (fze) zidVar.b;
                mye myeVar = (mye) list.get(i2);
                fzeVar.c(i, 2);
                fzeVar.g(myeVar.i());
                fzeVar.k(myeVar.b, myeVar.m(), myeVar.i());
            }
        }
    }

    public static void m(int i, List list, zid zidVar, rcf rcfVar) {
        if (list != null && !list.isEmpty()) {
            zidVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                zidVar.k(i, list.get(i2), rcfVar);
            }
        }
    }

    public static void n(int i, List list, zid zidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            int i2 = 0;
            if (z) {
                fzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                fzeVar.g(i3);
                while (i2 < list.size()) {
                    fzeVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                fzeVar.c(i, 5);
                fzeVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = fze.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((mye) list.get(i2)).i();
            m = n4c.A(i3, i3, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof l7f) {
                zu2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += fze.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, zid zidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            if (z) {
                fzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += fze.o(((Long) list.get(i3)).longValue());
                }
                fzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    fzeVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                fzeVar.c(i, 0);
                fzeVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof q3f) {
            q3f q3fVar = (q3f) list;
            int i2 = 0;
            while (i < size) {
                q3fVar.j(i);
                i2 += fze.p(q3fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += fze.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, zid zidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            if (z) {
                fzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += fze.o(((Long) list.get(i3)).longValue());
                }
                fzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    fzeVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                fzeVar.c(i, 0);
                fzeVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof q3f) {
            q3f q3fVar = (q3f) list;
            int i2 = 0;
            while (i < size) {
                q3fVar.j(i);
                i2 += fze.p(q3fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += fze.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, zid zidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            if (z) {
                fzeVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += fze.o((longValue << 1) ^ (longValue >> 63));
                }
                fzeVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    fzeVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                fzeVar.c(i, 0);
                fzeVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof q3f) {
            q3f q3fVar = (q3f) list;
            int i2 = 0;
            while (i < size) {
                q3fVar.j(i);
                i2 += fze.t(q3fVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += fze.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, zid zidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            int i2 = 0;
            if (z) {
                fzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                fzeVar.g(i3);
                while (i2 < list.size()) {
                    fzeVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                fzeVar.c(i, 1);
                fzeVar.j(longValue);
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
        if (list instanceof q3f) {
            q3f q3fVar = (q3f) list;
            int i2 = 0;
            while (i < size) {
                q3fVar.j(i);
                int i3 = q3fVar.b[i];
                i2 += fze.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += fze.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, zid zidVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fze fzeVar = (fze) zidVar.b;
            int i2 = 0;
            if (z) {
                fzeVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                fzeVar.g(i3);
                while (i2 < list.size()) {
                    fzeVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                fzeVar.c(i, 1);
                fzeVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return fze.v(i) * size;
    }
}
