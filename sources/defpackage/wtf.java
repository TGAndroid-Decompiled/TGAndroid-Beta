package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class wtf {
    public static final Class a;
    public static final fuf b;
    public static final fuf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        fuf fufVar = null;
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
                fufVar = (fuf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = fufVar;
        c = new Object();
    }

    public static void a(int i, List list, crd crdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jrf jrfVar = (jrf) crdVar.a;
            int i2 = 0;
            if (z) {
                jrfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += jrf.o((intValue << 1) ^ (intValue >> 31));
                }
                jrfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    jrfVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                jrfVar.j(i << 3);
                jrfVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, crd crdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jrf jrfVar = (jrf) crdVar.a;
            int i2 = 0;
            if (z) {
                jrfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += jrf.p((longValue << 1) ^ (longValue >> 63));
                }
                jrfVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    jrfVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                jrfVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, crd crdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jrf jrfVar = (jrf) crdVar.a;
            int i2 = 0;
            if (z) {
                jrfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += jrf.o(((Integer) list.get(i4)).intValue());
                }
                jrfVar.j(i3);
                while (i2 < list.size()) {
                    jrfVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                jrfVar.j(i << 3);
                jrfVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, crd crdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jrf jrfVar = (jrf) crdVar.a;
            int i2 = 0;
            if (z) {
                jrfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += jrf.p(((Long) list.get(i4)).longValue());
                }
                jrfVar.j(i3);
                while (i2 < list.size()) {
                    jrfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                jrfVar.k(i, ((Long) list.get(i2)).longValue());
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
        if (list instanceof yrf) {
            yrf yrfVar = (yrf) list;
            int i2 = 0;
            while (i < size) {
                yrfVar.i(i);
                i2 += jrf.m(yrfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += jrf.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (jrf.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (jrf.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof yrf) {
            yrf yrfVar = (yrf) list;
            int i2 = 0;
            while (i < size) {
                yrfVar.i(i);
                i2 += jrf.m(yrfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += jrf.m(((Integer) list.get(i)).intValue());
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
        if (list instanceof btf) {
            btf btfVar = (btf) list;
            int i2 = 0;
            while (i < size) {
                btfVar.i(i);
                i2 += jrf.p(btfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += jrf.p(((Long) list.get(i)).longValue());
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
        if (list instanceof yrf) {
            yrf yrfVar = (yrf) list;
            int i2 = 0;
            while (i < size) {
                yrfVar.i(i);
                int i3 = yrfVar.b[i];
                i2 += jrf.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += jrf.o((intValue << 1) ^ (intValue >> 31));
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
        if (list instanceof btf) {
            btf btfVar = (btf) list;
            int i2 = 0;
            while (i < size) {
                btfVar.i(i);
                long j = btfVar.b[i];
                i2 += jrf.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += jrf.p((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof yrf) {
            yrf yrfVar = (yrf) list;
            int i2 = 0;
            while (i < size) {
                yrfVar.i(i);
                i2 += jrf.o(yrfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += jrf.o(((Integer) list.get(i)).intValue());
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
        if (list instanceof btf) {
            btf btfVar = (btf) list;
            int i2 = 0;
            while (i < size) {
                btfVar.i(i);
                i2 += jrf.p(btfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += jrf.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(fuf fufVar, Object obj, Object obj2) {
        fufVar.getClass();
        xrf xrfVar = (xrf) obj;
        euf eufVar = xrfVar.zzc;
        euf eufVar2 = ((xrf) obj2).zzc;
        euf eufVar3 = euf.e;
        if (!eufVar3.equals(eufVar2)) {
            if (eufVar3.equals(eufVar)) {
                eufVar.getClass();
                eufVar2.getClass();
                int[] copyOf = Arrays.copyOf(eufVar.a, 0);
                System.arraycopy(eufVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(eufVar.b, 0);
                System.arraycopy(eufVar2.b, 0, copyOf2, 0, 0);
                eufVar = new euf(copyOf, copyOf2, true);
            } else {
                eufVar.getClass();
                if (!eufVar2.equals(eufVar3)) {
                    if (eufVar.d) {
                        System.arraycopy(eufVar2.a, 0, eufVar.a, 0, 0);
                        System.arraycopy(eufVar2.b, 0, eufVar.b, 0, 0);
                    } else {
                        i8d.b();
                        return;
                    }
                }
            }
        }
        xrfVar.zzc = eufVar;
    }

    public static void p(int i, List list, crd crdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jrf jrfVar = (jrf) crdVar.a;
            int i2 = 0;
            if (z) {
                jrfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                jrfVar.j(i3);
                while (i2 < list.size()) {
                    jrfVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                jrfVar.j(i << 3);
                jrfVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, crd crdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jrf jrfVar = (jrf) crdVar.a;
            int i2 = 0;
            if (z) {
                jrfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                jrfVar.j(i3);
                while (i2 < list.size()) {
                    jrfVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                jrfVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, crd crdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jrf jrfVar = (jrf) crdVar.a;
            int i2 = 0;
            if (z) {
                jrfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += jrf.m(((Integer) list.get(i4)).intValue());
                }
                jrfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        jrfVar.j(intValue);
                    } else {
                        jrfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                jrfVar.j(i << 3);
                if (intValue2 >= 0) {
                    jrfVar.j(intValue2);
                } else {
                    jrfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, crd crdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jrf jrfVar = (jrf) crdVar.a;
            int i2 = 0;
            if (z) {
                jrfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                jrfVar.j(i3);
                while (i2 < list.size()) {
                    jrfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                jrfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, crd crdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jrf jrfVar = (jrf) crdVar.a;
            int i2 = 0;
            if (z) {
                jrfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                jrfVar.j(i3);
                while (i2 < list.size()) {
                    jrfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                jrfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, crd crdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jrf jrfVar = (jrf) crdVar.a;
            int i2 = 0;
            if (z) {
                jrfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                jrfVar.j(i3);
                while (i2 < list.size()) {
                    jrfVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                jrfVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, crd crdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jrf jrfVar = (jrf) crdVar.a;
            int i2 = 0;
            if (z) {
                jrfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += jrf.m(((Integer) list.get(i4)).intValue());
                }
                jrfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        jrfVar.j(intValue);
                    } else {
                        jrfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                jrfVar.j(i << 3);
                if (intValue2 >= 0) {
                    jrfVar.j(intValue2);
                } else {
                    jrfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, crd crdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jrf jrfVar = (jrf) crdVar.a;
            int i2 = 0;
            if (z) {
                jrfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += jrf.p(((Long) list.get(i4)).longValue());
                }
                jrfVar.j(i3);
                while (i2 < list.size()) {
                    jrfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                jrfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, crd crdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jrf jrfVar = (jrf) crdVar.a;
            int i2 = 0;
            if (z) {
                jrfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                jrfVar.j(i3);
                while (i2 < list.size()) {
                    jrfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                jrfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, crd crdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            jrf jrfVar = (jrf) crdVar.a;
            int i2 = 0;
            if (z) {
                jrfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                jrfVar.j(i3);
                while (i2 < list.size()) {
                    jrfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                jrfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
