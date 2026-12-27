package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
public abstract class y8h {
    public static final Class a;
    public static final fbh b;
    public static final fbh c;
    public static final fbh d;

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

    public static void B(int i, List list, tgf tgfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            if (z) {
                fvgVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += fvg.p(((Integer) list.get(i3)).intValue());
                }
                fvgVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    fvgVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                fvgVar.c(i, 0);
                fvgVar.b(intValue);
            }
        }
    }

    public static int C(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return fvg.r(i) * size;
    }

    public static int D(List list) {
        return list.size() << 3;
    }

    public static void E(int i, List list, tgf tgfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            if (z) {
                fvgVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += fvg.t(((Integer) list.get(i3)).intValue());
                }
                fvgVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    fvgVar.g(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                fvgVar.c(i, 0);
                fvgVar.g(intValue);
            }
        }
    }

    public static void F(int i, List list, tgf tgfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            if (z) {
                fvgVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    int intValue = ((Integer) list.get(i3)).intValue();
                    i2 += fvg.t((intValue << 1) ^ (intValue >> 31));
                }
                fvgVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    fvgVar.g((intValue2 << 1) ^ (intValue2 >> 31));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue3 = ((Integer) list.get(i5)).intValue();
                fvgVar.c(i, 0);
                fvgVar.g((intValue3 << 1) ^ (intValue3 >> 31));
            }
        }
    }

    public static void G(int i, List list, tgf tgfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            int i2 = 0;
            if (z) {
                fvgVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                fvgVar.g(i3);
                while (i2 < list.size()) {
                    fvgVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                fvgVar.c(i, 5);
                fvgVar.l(intValue);
                i2++;
            }
        }
    }

    public static void H(int i, List list, tgf tgfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            int i2 = 0;
            if (z) {
                fvgVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                fvgVar.g(i3);
                while (i2 < list.size()) {
                    fvgVar.l(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                fvgVar.c(i, 5);
                fvgVar.l(intValue);
                i2++;
            }
        }
    }

    public static void I(int i, List list, tgf tgfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            if (z) {
                fvgVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += fvg.p(((Integer) list.get(i3)).intValue());
                }
                fvgVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    fvgVar.b(((Integer) list.get(i4)).intValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                int intValue = ((Integer) list.get(i5)).intValue();
                fvgVar.c(i, 0);
                fvgVar.b(intValue);
            }
        }
    }

    public static void J(int i, List list, tgf tgfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            if (z) {
                fvgVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ((Boolean) list.get(i3)).getClass();
                    i2++;
                }
                fvgVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    fvgVar.a(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                boolean booleanValue = ((Boolean) list.get(i5)).booleanValue();
                fvgVar.c(i, 0);
                fvgVar.a(booleanValue ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static int a(int i, Object obj, q8h q8hVar) {
        kpg kpgVar = (kpg) obj;
        int t = fvg.t(i << 3);
        int c2 = kpgVar.c();
        if (c2 == -1) {
            c2 = q8hVar.zzb(kpgVar);
            kpgVar.b(c2);
        }
        return kuf.l(c2, c2, t);
    }

    public static int b(int i, List list, q8h q8hVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = fvg.m(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            kpg kpgVar = (kpg) list.get(i2);
            int c2 = kpgVar.c();
            if (c2 == -1) {
                c2 = q8hVar.zzb(kpgVar);
                kpgVar.b(c2);
            }
            m = kuf.l(c2, c2, m);
        }
        return m;
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof l3h) {
            l3h l3hVar = (l3h) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fvg.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static fbh d(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (fbh) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void e(int i, List list, tgf tgfVar) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            byte[] bArr = fvgVar.b;
            if (list instanceof y2h) {
                y2h y2hVar = (y2h) list;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    Object e = y2hVar.e(i2);
                    if (e instanceof String) {
                        String str = (String) e;
                        fvgVar.c(i, 2);
                        int i3 = fvgVar.d;
                        try {
                            int t = fvg.t(str.length() * 3);
                            int t2 = fvg.t(str.length());
                            if (t2 == t) {
                                int i4 = i3 + t2;
                                fvgVar.d = i4;
                                int b2 = kch.a.b(str, bArr, i4, fvgVar.e());
                                fvgVar.d = i3;
                                fvgVar.g((b2 - i3) - t2);
                                fvgVar.d = b2;
                            } else {
                                fvgVar.g(kch.a(str));
                                fvgVar.d = kch.a.b(str, bArr, fvgVar.d, fvgVar.e());
                            }
                        } catch (IndexOutOfBoundsException e2) {
                            throw new gvg(e2);
                        } catch (tch e3) {
                            fvgVar.d = i3;
                            fvg.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
                            byte[] bytes = str.getBytes(a0h.a);
                            try {
                                fvgVar.g(bytes.length);
                                fvgVar.k(bytes, 0, bytes.length);
                            } catch (gvg e4) {
                                throw e4;
                            } catch (IndexOutOfBoundsException e5) {
                                throw new gvg(e5);
                            }
                        }
                    } else {
                        mug mugVar = (mug) e;
                        fvgVar.c(i, 2);
                        fvgVar.g(mugVar.g());
                        fvgVar.k(mugVar.b, mugVar.m(), mugVar.g());
                    }
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                String str2 = (String) list.get(i5);
                fvgVar.c(i, 2);
                int i6 = fvgVar.d;
                try {
                    int t3 = fvg.t(str2.length() * 3);
                    int t4 = fvg.t(str2.length());
                    if (t4 == t3) {
                        int i7 = i6 + t4;
                        fvgVar.d = i7;
                        int b3 = kch.a.b(str2, bArr, i7, fvgVar.e());
                        fvgVar.d = i6;
                        fvgVar.g((b3 - i6) - t4);
                        fvgVar.d = b3;
                    } else {
                        fvgVar.g(kch.a(str2));
                        fvgVar.d = kch.a.b(str2, bArr, fvgVar.d, fvgVar.e());
                    }
                } catch (IndexOutOfBoundsException e6) {
                    throw new gvg(e6);
                } catch (tch e7) {
                    fvgVar.d = i6;
                    fvg.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e7);
                    byte[] bytes2 = str2.getBytes(a0h.a);
                    try {
                        fvgVar.g(bytes2.length);
                        fvgVar.k(bytes2, 0, bytes2.length);
                    } catch (gvg e8) {
                        throw e8;
                    } catch (IndexOutOfBoundsException e9) {
                        throw new gvg(e9);
                    }
                }
            }
        }
    }

    public static void f(int i, List list, tgf tgfVar, q8h q8hVar) {
        if (list != null && !list.isEmpty()) {
            tgfVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                tgfVar.a(i, list.get(i2), q8hVar);
            }
        }
    }

    public static void g(int i, List list, tgf tgfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            int i2 = 0;
            if (z) {
                fvgVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                fvgVar.g(i3);
                while (i2 < list.size()) {
                    fvgVar.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                fvgVar.c(i, 1);
                fvgVar.j(doubleToRawLongBits);
                i2++;
            }
        }
    }

    public static void h(fbh fbhVar, hzg hzgVar, hzg hzgVar2) {
        fbhVar.getClass();
        jbh jbhVar = hzgVar.zzb;
        jbh jbhVar2 = hzgVar2.zzb;
        if (!jbhVar2.equals(jbh.f)) {
            int i = jbhVar.a + jbhVar2.a;
            int[] copyOf = Arrays.copyOf(jbhVar.b, i);
            System.arraycopy(jbhVar2.b, 0, copyOf, jbhVar.a, jbhVar2.a);
            Object[] copyOf2 = Arrays.copyOf(jbhVar.c, i);
            System.arraycopy(jbhVar2.c, 0, copyOf2, jbhVar.a, jbhVar2.a);
            jbhVar = new jbh(i, copyOf, copyOf2, true);
        }
        hzgVar.zzb = jbhVar;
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
        int m = fvg.m(i) * size;
        if (list instanceof y2h) {
            y2h y2hVar = (y2h) list;
            while (i2 < size) {
                Object e = y2hVar.e(i2);
                if (e instanceof mug) {
                    int g = ((mug) e).g();
                    m = kuf.l(g, g, m);
                } else {
                    m = fvg.f((String) e) + m;
                }
                i2++;
            }
            return m;
        }
        while (i2 < size) {
            Object obj = list.get(i2);
            if (obj instanceof mug) {
                int g2 = ((mug) obj).g();
                m = kuf.l(g2, g2, m);
            } else {
                m = fvg.f((String) obj) + m;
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
        if (list instanceof l3h) {
            l3h l3hVar = (l3h) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += fvg.o(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void l(int i, List list, tgf tgfVar) {
        if (list != null && !list.isEmpty()) {
            tgfVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                fvg fvgVar = (fvg) tgfVar.b;
                mug mugVar = (mug) list.get(i2);
                fvgVar.c(i, 2);
                fvgVar.g(mugVar.g());
                fvgVar.k(mugVar.b, mugVar.m(), mugVar.g());
            }
        }
    }

    public static void m(int i, List list, tgf tgfVar, q8h q8hVar) {
        if (list != null && !list.isEmpty()) {
            tgfVar.getClass();
            for (int i2 = 0; i2 < list.size(); i2++) {
                tgfVar.c(i, list.get(i2), q8hVar);
            }
        }
    }

    public static void n(int i, List list, tgf tgfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            int i2 = 0;
            if (z) {
                fvgVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                fvgVar.g(i3);
                while (i2 < list.size()) {
                    fvgVar.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int floatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                fvgVar.c(i, 5);
                fvgVar.l(floatToRawIntBits);
                i2++;
            }
        }
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m = fvg.m(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int g = ((mug) list.get(i2)).g();
            m = kuf.l(g, g, m);
        }
        return m;
    }

    public static int p(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof l3h) {
                sw2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += fvg.o((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static void q(int i, List list, tgf tgfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            if (z) {
                fvgVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += fvg.o(((Long) list.get(i3)).longValue());
                }
                fvgVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    fvgVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                fvgVar.c(i, 0);
                fvgVar.d(longValue);
            }
        }
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof qzg) {
            qzg qzgVar = (qzg) list;
            int i2 = 0;
            while (i < size) {
                qzgVar.h(i);
                i2 += fvg.p(qzgVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += fvg.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void s(int i, List list, tgf tgfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            if (z) {
                fvgVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    i2 += fvg.o(((Long) list.get(i3)).longValue());
                }
                fvgVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    fvgVar.d(((Long) list.get(i4)).longValue());
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue = ((Long) list.get(i5)).longValue();
                fvgVar.c(i, 0);
                fvgVar.d(longValue);
            }
        }
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof qzg) {
            qzg qzgVar = (qzg) list;
            int i2 = 0;
            while (i < size) {
                qzgVar.h(i);
                i2 += fvg.p(qzgVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += fvg.p(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void u(int i, List list, tgf tgfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            if (z) {
                fvgVar.c(i, 2);
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    long longValue = ((Long) list.get(i3)).longValue();
                    i2 += fvg.o((longValue << 1) ^ (longValue >> 63));
                }
                fvgVar.g(i2);
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    fvgVar.d((longValue2 << 1) ^ (longValue2 >> 63));
                }
                return;
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                long longValue3 = ((Long) list.get(i5)).longValue();
                fvgVar.c(i, 0);
                fvgVar.d((longValue3 << 1) ^ (longValue3 >> 63));
            }
        }
    }

    public static int v(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof qzg) {
            qzg qzgVar = (qzg) list;
            int i2 = 0;
            while (i < size) {
                qzgVar.h(i);
                i2 += fvg.t(qzgVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += fvg.t(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static void w(int i, List list, tgf tgfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            int i2 = 0;
            if (z) {
                fvgVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                fvgVar.g(i3);
                while (i2 < list.size()) {
                    fvgVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                fvgVar.c(i, 1);
                fvgVar.j(longValue);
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
        if (list instanceof qzg) {
            qzg qzgVar = (qzg) list;
            int i2 = 0;
            while (i < size) {
                qzgVar.h(i);
                int i3 = qzgVar.b[i];
                i2 += fvg.t((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += fvg.t((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static void y(int i, List list, tgf tgfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            fvg fvgVar = (fvg) tgfVar.b;
            int i2 = 0;
            if (z) {
                fvgVar.c(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                fvgVar.g(i3);
                while (i2 < list.size()) {
                    fvgVar.j(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                fvgVar.c(i, 1);
                fvgVar.j(longValue);
                i2++;
            }
        }
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return fvg.v(i) * size;
    }
}
