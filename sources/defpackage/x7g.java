package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class x7g {
    public static final Class a;
    public static final g8g b;
    public static final g8g c;

    static {
        Class<?> cls;
        Class<?> cls2;
        g8g g8gVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                g8gVar = (g8g) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = g8gVar;
        c = new Object();
    }

    public static void a(int i, List list, mkd mkdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k5g k5gVar = (k5g) mkdVar.b;
            int i2 = 0;
            if (z) {
                k5gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += k5g.o((intValue << 1) ^ (intValue >> 31));
                }
                k5gVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    k5gVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                k5gVar.j(i << 3);
                k5gVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, mkd mkdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k5g k5gVar = (k5g) mkdVar.b;
            int i2 = 0;
            if (z) {
                k5gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += k5g.p((longValue << 1) ^ (longValue >> 63));
                }
                k5gVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    k5gVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                k5gVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, mkd mkdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k5g k5gVar = (k5g) mkdVar.b;
            int i2 = 0;
            if (z) {
                k5gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += k5g.o(((Integer) list.get(i4)).intValue());
                }
                k5gVar.j(i3);
                while (i2 < list.size()) {
                    k5gVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                k5gVar.j(i << 3);
                k5gVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, mkd mkdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k5g k5gVar = (k5g) mkdVar.b;
            int i2 = 0;
            if (z) {
                k5gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += k5g.p(((Long) list.get(i4)).longValue());
                }
                k5gVar.j(i3);
                while (i2 < list.size()) {
                    k5gVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                k5gVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof z5g) {
            z5g z5gVar = (z5g) list;
            int i2 = 0;
            while (i < size) {
                z5gVar.g(i);
                i2 += k5g.m(z5gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += k5g.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (k5g.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (k5g.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof z5g) {
            z5g z5gVar = (z5g) list;
            int i2 = 0;
            while (i < size) {
                z5gVar.g(i);
                i2 += k5g.m(z5gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += k5g.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c7g) {
            c7g c7gVar = (c7g) list;
            int i2 = 0;
            while (i < size) {
                c7gVar.g(i);
                i2 += k5g.p(c7gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += k5g.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof z5g) {
            z5g z5gVar = (z5g) list;
            int i2 = 0;
            while (i < size) {
                z5gVar.g(i);
                int i3 = z5gVar.b[i];
                i2 += k5g.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += k5g.o((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c7g) {
            c7g c7gVar = (c7g) list;
            int i2 = 0;
            while (i < size) {
                c7gVar.g(i);
                long j = c7gVar.b[i];
                i2 += k5g.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += k5g.p((longValue << 1) ^ (longValue >> 63));
            i++;
        }
        return i3;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof z5g) {
            z5g z5gVar = (z5g) list;
            int i2 = 0;
            while (i < size) {
                z5gVar.g(i);
                i2 += k5g.o(z5gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += k5g.o(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c7g) {
            c7g c7gVar = (c7g) list;
            int i2 = 0;
            while (i < size) {
                c7gVar.g(i);
                i2 += k5g.p(c7gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += k5g.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(g8g g8gVar, Object obj, Object obj2) {
        g8gVar.getClass();
        y5g y5gVar = (y5g) obj;
        f8g f8gVar = y5gVar.zzc;
        f8g f8gVar2 = ((y5g) obj2).zzc;
        f8g f8gVar3 = f8g.e;
        if (!f8gVar3.equals(f8gVar2)) {
            if (f8gVar3.equals(f8gVar)) {
                f8gVar.getClass();
                f8gVar2.getClass();
                int[] copyOf = Arrays.copyOf(f8gVar.a, 0);
                System.arraycopy(f8gVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(f8gVar.b, 0);
                System.arraycopy(f8gVar2.b, 0, copyOf2, 0, 0);
                f8gVar = new f8g(copyOf, copyOf2, true);
            } else {
                f8gVar.getClass();
                if (!f8gVar2.equals(f8gVar3)) {
                    if (f8gVar.d) {
                        System.arraycopy(f8gVar2.a, 0, f8gVar.a, 0, 0);
                        System.arraycopy(f8gVar2.b, 0, f8gVar.b, 0, 0);
                    } else {
                        pod.b();
                        return;
                    }
                }
            }
        }
        y5gVar.zzc = f8gVar;
    }

    public static void p(int i, List list, mkd mkdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k5g k5gVar = (k5g) mkdVar.b;
            int i2 = 0;
            if (z) {
                k5gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                k5gVar.j(i3);
                while (i2 < list.size()) {
                    k5gVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                k5gVar.j(i << 3);
                k5gVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, mkd mkdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k5g k5gVar = (k5g) mkdVar.b;
            int i2 = 0;
            if (z) {
                k5gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                k5gVar.j(i3);
                while (i2 < list.size()) {
                    k5gVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                k5gVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, mkd mkdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k5g k5gVar = (k5g) mkdVar.b;
            int i2 = 0;
            if (z) {
                k5gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += k5g.m(((Integer) list.get(i4)).intValue());
                }
                k5gVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        k5gVar.j(intValue);
                    } else {
                        k5gVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                k5gVar.j(i << 3);
                if (intValue2 >= 0) {
                    k5gVar.j(intValue2);
                } else {
                    k5gVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, mkd mkdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k5g k5gVar = (k5g) mkdVar.b;
            int i2 = 0;
            if (z) {
                k5gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                k5gVar.j(i3);
                while (i2 < list.size()) {
                    k5gVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                k5gVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, mkd mkdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k5g k5gVar = (k5g) mkdVar.b;
            int i2 = 0;
            if (z) {
                k5gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                k5gVar.j(i3);
                while (i2 < list.size()) {
                    k5gVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                k5gVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, mkd mkdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k5g k5gVar = (k5g) mkdVar.b;
            int i2 = 0;
            if (z) {
                k5gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                k5gVar.j(i3);
                while (i2 < list.size()) {
                    k5gVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                k5gVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, mkd mkdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k5g k5gVar = (k5g) mkdVar.b;
            int i2 = 0;
            if (z) {
                k5gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += k5g.m(((Integer) list.get(i4)).intValue());
                }
                k5gVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        k5gVar.j(intValue);
                    } else {
                        k5gVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                k5gVar.j(i << 3);
                if (intValue2 >= 0) {
                    k5gVar.j(intValue2);
                } else {
                    k5gVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, mkd mkdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k5g k5gVar = (k5g) mkdVar.b;
            int i2 = 0;
            if (z) {
                k5gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += k5g.p(((Long) list.get(i4)).longValue());
                }
                k5gVar.j(i3);
                while (i2 < list.size()) {
                    k5gVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                k5gVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, mkd mkdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k5g k5gVar = (k5g) mkdVar.b;
            int i2 = 0;
            if (z) {
                k5gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                k5gVar.j(i3);
                while (i2 < list.size()) {
                    k5gVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                k5gVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, mkd mkdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k5g k5gVar = (k5g) mkdVar.b;
            int i2 = 0;
            if (z) {
                k5gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                k5gVar.j(i3);
                while (i2 < list.size()) {
                    k5gVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                k5gVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
