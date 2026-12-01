package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class yqf {
    public static final Class a;
    public static final hrf b;
    public static final hrf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        hrf hrfVar = null;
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
                hrfVar = (hrf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = hrfVar;
        c = new Object();
    }

    public static void a(int i, List list, gge ggeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lof lofVar = (lof) ggeVar.a;
            int i2 = 0;
            if (z) {
                lofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += lof.o((intValue << 1) ^ (intValue >> 31));
                }
                lofVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    lofVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                lofVar.j(i << 3);
                lofVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, gge ggeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lof lofVar = (lof) ggeVar.a;
            int i2 = 0;
            if (z) {
                lofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += lof.p((longValue << 1) ^ (longValue >> 63));
                }
                lofVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    lofVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                lofVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, gge ggeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lof lofVar = (lof) ggeVar.a;
            int i2 = 0;
            if (z) {
                lofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += lof.o(((Integer) list.get(i4)).intValue());
                }
                lofVar.j(i3);
                while (i2 < list.size()) {
                    lofVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                lofVar.j(i << 3);
                lofVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, gge ggeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lof lofVar = (lof) ggeVar.a;
            int i2 = 0;
            if (z) {
                lofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += lof.p(((Long) list.get(i4)).longValue());
                }
                lofVar.j(i3);
                while (i2 < list.size()) {
                    lofVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                lofVar.k(i, ((Long) list.get(i2)).longValue());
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
        if (list instanceof apf) {
            apf apfVar = (apf) list;
            int i2 = 0;
            while (i < size) {
                apfVar.i(i);
                i2 += lof.m(apfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += lof.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (lof.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (lof.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof apf) {
            apf apfVar = (apf) list;
            int i2 = 0;
            while (i < size) {
                apfVar.i(i);
                i2 += lof.m(apfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += lof.m(((Integer) list.get(i)).intValue());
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
        if (list instanceof dqf) {
            dqf dqfVar = (dqf) list;
            int i2 = 0;
            while (i < size) {
                dqfVar.i(i);
                i2 += lof.p(dqfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += lof.p(((Long) list.get(i)).longValue());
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
        if (list instanceof apf) {
            apf apfVar = (apf) list;
            int i2 = 0;
            while (i < size) {
                apfVar.i(i);
                int i3 = apfVar.b[i];
                i2 += lof.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += lof.o((intValue << 1) ^ (intValue >> 31));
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
        if (list instanceof dqf) {
            dqf dqfVar = (dqf) list;
            int i2 = 0;
            while (i < size) {
                dqfVar.i(i);
                long j = dqfVar.b[i];
                i2 += lof.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += lof.p((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof apf) {
            apf apfVar = (apf) list;
            int i2 = 0;
            while (i < size) {
                apfVar.i(i);
                i2 += lof.o(apfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += lof.o(((Integer) list.get(i)).intValue());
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
        if (list instanceof dqf) {
            dqf dqfVar = (dqf) list;
            int i2 = 0;
            while (i < size) {
                dqfVar.i(i);
                i2 += lof.p(dqfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += lof.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(hrf hrfVar, Object obj, Object obj2) {
        hrfVar.getClass();
        zof zofVar = (zof) obj;
        grf grfVar = zofVar.zzc;
        grf grfVar2 = ((zof) obj2).zzc;
        grf grfVar3 = grf.e;
        if (!grfVar3.equals(grfVar2)) {
            if (grfVar3.equals(grfVar)) {
                grfVar.getClass();
                grfVar2.getClass();
                int[] copyOf = Arrays.copyOf(grfVar.a, 0);
                System.arraycopy(grfVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(grfVar.b, 0);
                System.arraycopy(grfVar2.b, 0, copyOf2, 0, 0);
                grfVar = new grf(copyOf, copyOf2, true);
            } else {
                grfVar.getClass();
                if (!grfVar2.equals(grfVar3)) {
                    if (grfVar.d) {
                        System.arraycopy(grfVar2.a, 0, grfVar.a, 0, 0);
                        System.arraycopy(grfVar2.b, 0, grfVar.b, 0, 0);
                    } else {
                        p5d.b();
                        return;
                    }
                }
            }
        }
        zofVar.zzc = grfVar;
    }

    public static void p(int i, List list, gge ggeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lof lofVar = (lof) ggeVar.a;
            int i2 = 0;
            if (z) {
                lofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                lofVar.j(i3);
                while (i2 < list.size()) {
                    lofVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                lofVar.j(i << 3);
                lofVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, gge ggeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lof lofVar = (lof) ggeVar.a;
            int i2 = 0;
            if (z) {
                lofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                lofVar.j(i3);
                while (i2 < list.size()) {
                    lofVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                lofVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, gge ggeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lof lofVar = (lof) ggeVar.a;
            int i2 = 0;
            if (z) {
                lofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += lof.m(((Integer) list.get(i4)).intValue());
                }
                lofVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        lofVar.j(intValue);
                    } else {
                        lofVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                lofVar.j(i << 3);
                if (intValue2 >= 0) {
                    lofVar.j(intValue2);
                } else {
                    lofVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, gge ggeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lof lofVar = (lof) ggeVar.a;
            int i2 = 0;
            if (z) {
                lofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                lofVar.j(i3);
                while (i2 < list.size()) {
                    lofVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                lofVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, gge ggeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lof lofVar = (lof) ggeVar.a;
            int i2 = 0;
            if (z) {
                lofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                lofVar.j(i3);
                while (i2 < list.size()) {
                    lofVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                lofVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, gge ggeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lof lofVar = (lof) ggeVar.a;
            int i2 = 0;
            if (z) {
                lofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                lofVar.j(i3);
                while (i2 < list.size()) {
                    lofVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                lofVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, gge ggeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lof lofVar = (lof) ggeVar.a;
            int i2 = 0;
            if (z) {
                lofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += lof.m(((Integer) list.get(i4)).intValue());
                }
                lofVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        lofVar.j(intValue);
                    } else {
                        lofVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                lofVar.j(i << 3);
                if (intValue2 >= 0) {
                    lofVar.j(intValue2);
                } else {
                    lofVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, gge ggeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lof lofVar = (lof) ggeVar.a;
            int i2 = 0;
            if (z) {
                lofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += lof.p(((Long) list.get(i4)).longValue());
                }
                lofVar.j(i3);
                while (i2 < list.size()) {
                    lofVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                lofVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, gge ggeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lof lofVar = (lof) ggeVar.a;
            int i2 = 0;
            if (z) {
                lofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                lofVar.j(i3);
                while (i2 < list.size()) {
                    lofVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                lofVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, gge ggeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            lof lofVar = (lof) ggeVar.a;
            int i2 = 0;
            if (z) {
                lofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                lofVar.j(i3);
                while (i2 < list.size()) {
                    lofVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                lofVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
