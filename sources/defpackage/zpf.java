package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class zpf {
    public static final Class a;
    public static final iqf b;
    public static final iqf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        iqf iqfVar = null;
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
                iqfVar = (iqf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = iqfVar;
        c = new Object();
    }

    public static void a(int i, List list, fge fgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mnf mnfVar = (mnf) fgeVar.a;
            int i2 = 0;
            if (z) {
                mnfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += mnf.o((intValue << 1) ^ (intValue >> 31));
                }
                mnfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    mnfVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                mnfVar.j(i << 3);
                mnfVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, fge fgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mnf mnfVar = (mnf) fgeVar.a;
            int i2 = 0;
            if (z) {
                mnfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += mnf.p((longValue << 1) ^ (longValue >> 63));
                }
                mnfVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    mnfVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                mnfVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, fge fgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mnf mnfVar = (mnf) fgeVar.a;
            int i2 = 0;
            if (z) {
                mnfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += mnf.o(((Integer) list.get(i4)).intValue());
                }
                mnfVar.j(i3);
                while (i2 < list.size()) {
                    mnfVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                mnfVar.j(i << 3);
                mnfVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, fge fgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mnf mnfVar = (mnf) fgeVar.a;
            int i2 = 0;
            if (z) {
                mnfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += mnf.p(((Long) list.get(i4)).longValue());
                }
                mnfVar.j(i3);
                while (i2 < list.size()) {
                    mnfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mnfVar.k(i, ((Long) list.get(i2)).longValue());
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
        if (list instanceof bof) {
            bof bofVar = (bof) list;
            int i2 = 0;
            while (i < size) {
                bofVar.i(i);
                i2 += mnf.m(bofVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += mnf.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (mnf.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (mnf.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof bof) {
            bof bofVar = (bof) list;
            int i2 = 0;
            while (i < size) {
                bofVar.i(i);
                i2 += mnf.m(bofVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += mnf.m(((Integer) list.get(i)).intValue());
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
        if (list instanceof epf) {
            epf epfVar = (epf) list;
            int i2 = 0;
            while (i < size) {
                epfVar.i(i);
                i2 += mnf.p(epfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += mnf.p(((Long) list.get(i)).longValue());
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
        if (list instanceof bof) {
            bof bofVar = (bof) list;
            int i2 = 0;
            while (i < size) {
                bofVar.i(i);
                int i3 = bofVar.b[i];
                i2 += mnf.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += mnf.o((intValue << 1) ^ (intValue >> 31));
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
        if (list instanceof epf) {
            epf epfVar = (epf) list;
            int i2 = 0;
            while (i < size) {
                epfVar.i(i);
                long j = epfVar.b[i];
                i2 += mnf.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += mnf.p((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof bof) {
            bof bofVar = (bof) list;
            int i2 = 0;
            while (i < size) {
                bofVar.i(i);
                i2 += mnf.o(bofVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += mnf.o(((Integer) list.get(i)).intValue());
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
        if (list instanceof epf) {
            epf epfVar = (epf) list;
            int i2 = 0;
            while (i < size) {
                epfVar.i(i);
                i2 += mnf.p(epfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += mnf.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(iqf iqfVar, Object obj, Object obj2) {
        iqfVar.getClass();
        aof aofVar = (aof) obj;
        hqf hqfVar = aofVar.zzc;
        hqf hqfVar2 = ((aof) obj2).zzc;
        hqf hqfVar3 = hqf.e;
        if (!hqfVar3.equals(hqfVar2)) {
            if (hqfVar3.equals(hqfVar)) {
                hqfVar.getClass();
                hqfVar2.getClass();
                int[] copyOf = Arrays.copyOf(hqfVar.a, 0);
                System.arraycopy(hqfVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(hqfVar.b, 0);
                System.arraycopy(hqfVar2.b, 0, copyOf2, 0, 0);
                hqfVar = new hqf(copyOf, copyOf2, true);
            } else {
                hqfVar.getClass();
                if (!hqfVar2.equals(hqfVar3)) {
                    if (hqfVar.d) {
                        System.arraycopy(hqfVar2.a, 0, hqfVar.a, 0, 0);
                        System.arraycopy(hqfVar2.b, 0, hqfVar.b, 0, 0);
                    } else {
                        p4d.b();
                        return;
                    }
                }
            }
        }
        aofVar.zzc = hqfVar;
    }

    public static void p(int i, List list, fge fgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mnf mnfVar = (mnf) fgeVar.a;
            int i2 = 0;
            if (z) {
                mnfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                mnfVar.j(i3);
                while (i2 < list.size()) {
                    mnfVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                mnfVar.j(i << 3);
                mnfVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, fge fgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mnf mnfVar = (mnf) fgeVar.a;
            int i2 = 0;
            if (z) {
                mnfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                mnfVar.j(i3);
                while (i2 < list.size()) {
                    mnfVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mnfVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, fge fgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mnf mnfVar = (mnf) fgeVar.a;
            int i2 = 0;
            if (z) {
                mnfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += mnf.m(((Integer) list.get(i4)).intValue());
                }
                mnfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        mnfVar.j(intValue);
                    } else {
                        mnfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                mnfVar.j(i << 3);
                if (intValue2 >= 0) {
                    mnfVar.j(intValue2);
                } else {
                    mnfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, fge fgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mnf mnfVar = (mnf) fgeVar.a;
            int i2 = 0;
            if (z) {
                mnfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                mnfVar.j(i3);
                while (i2 < list.size()) {
                    mnfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mnfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, fge fgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mnf mnfVar = (mnf) fgeVar.a;
            int i2 = 0;
            if (z) {
                mnfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                mnfVar.j(i3);
                while (i2 < list.size()) {
                    mnfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mnfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, fge fgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mnf mnfVar = (mnf) fgeVar.a;
            int i2 = 0;
            if (z) {
                mnfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                mnfVar.j(i3);
                while (i2 < list.size()) {
                    mnfVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mnfVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, fge fgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mnf mnfVar = (mnf) fgeVar.a;
            int i2 = 0;
            if (z) {
                mnfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += mnf.m(((Integer) list.get(i4)).intValue());
                }
                mnfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        mnfVar.j(intValue);
                    } else {
                        mnfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                mnfVar.j(i << 3);
                if (intValue2 >= 0) {
                    mnfVar.j(intValue2);
                } else {
                    mnfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, fge fgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mnf mnfVar = (mnf) fgeVar.a;
            int i2 = 0;
            if (z) {
                mnfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += mnf.p(((Long) list.get(i4)).longValue());
                }
                mnfVar.j(i3);
                while (i2 < list.size()) {
                    mnfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mnfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, fge fgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mnf mnfVar = (mnf) fgeVar.a;
            int i2 = 0;
            if (z) {
                mnfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                mnfVar.j(i3);
                while (i2 < list.size()) {
                    mnfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mnfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, fge fgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mnf mnfVar = (mnf) fgeVar.a;
            int i2 = 0;
            if (z) {
                mnfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                mnfVar.j(i3);
                while (i2 < list.size()) {
                    mnfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mnfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
