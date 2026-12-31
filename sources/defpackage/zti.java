package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class zti {
    public static final Class a;
    public static final iui b;
    public static final iui c;

    static {
        Class<?> cls;
        Class<?> cls2;
        iui iuiVar = null;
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
                iuiVar = (iui) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = iuiVar;
        c = new Object();
    }

    public static void a(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mri mriVar = (mri) w6bVar.b;
            int i2 = 0;
            if (z) {
                mriVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += mri.o((intValue << 1) ^ (intValue >> 31));
                }
                mriVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    mriVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                mriVar.j(i << 3);
                mriVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mri mriVar = (mri) w6bVar.b;
            int i2 = 0;
            if (z) {
                mriVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += mri.p((longValue << 1) ^ (longValue >> 63));
                }
                mriVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    mriVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                mriVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mri mriVar = (mri) w6bVar.b;
            int i2 = 0;
            if (z) {
                mriVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += mri.o(((Integer) list.get(i4)).intValue());
                }
                mriVar.j(i3);
                while (i2 < list.size()) {
                    mriVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                mriVar.j(i << 3);
                mriVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mri mriVar = (mri) w6bVar.b;
            int i2 = 0;
            if (z) {
                mriVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += mri.p(((Long) list.get(i4)).longValue());
                }
                mriVar.j(i3);
                while (i2 < list.size()) {
                    mriVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mriVar.k(i, ((Long) list.get(i2)).longValue());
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
        if (list instanceof bsi) {
            bsi bsiVar = (bsi) list;
            int i2 = 0;
            while (i < size) {
                bsiVar.g(i);
                i2 += mri.m(bsiVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += mri.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (mri.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (mri.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof bsi) {
            bsi bsiVar = (bsi) list;
            int i2 = 0;
            while (i < size) {
                bsiVar.g(i);
                i2 += mri.m(bsiVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += mri.m(((Integer) list.get(i)).intValue());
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
        if (list instanceof eti) {
            eti etiVar = (eti) list;
            int i2 = 0;
            while (i < size) {
                etiVar.g(i);
                i2 += mri.p(etiVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += mri.p(((Long) list.get(i)).longValue());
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
        if (list instanceof bsi) {
            bsi bsiVar = (bsi) list;
            int i2 = 0;
            while (i < size) {
                bsiVar.g(i);
                int i3 = bsiVar.b[i];
                i2 += mri.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += mri.o((intValue << 1) ^ (intValue >> 31));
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
        if (list instanceof eti) {
            eti etiVar = (eti) list;
            int i2 = 0;
            while (i < size) {
                etiVar.g(i);
                long j = etiVar.b[i];
                i2 += mri.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += mri.p((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof bsi) {
            bsi bsiVar = (bsi) list;
            int i2 = 0;
            while (i < size) {
                bsiVar.g(i);
                i2 += mri.o(bsiVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += mri.o(((Integer) list.get(i)).intValue());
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
        if (list instanceof eti) {
            eti etiVar = (eti) list;
            int i2 = 0;
            while (i < size) {
                etiVar.g(i);
                i2 += mri.p(etiVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += mri.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(iui iuiVar, Object obj, Object obj2) {
        iuiVar.getClass();
        asi asiVar = (asi) obj;
        hui huiVar = asiVar.zzc;
        hui huiVar2 = ((asi) obj2).zzc;
        hui huiVar3 = hui.e;
        if (!huiVar3.equals(huiVar2)) {
            if (huiVar3.equals(huiVar)) {
                huiVar.getClass();
                huiVar2.getClass();
                int[] copyOf = Arrays.copyOf(huiVar.a, 0);
                System.arraycopy(huiVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(huiVar.b, 0);
                System.arraycopy(huiVar2.b, 0, copyOf2, 0, 0);
                huiVar = new hui(copyOf, copyOf2, true);
            } else {
                huiVar.getClass();
                if (!huiVar2.equals(huiVar3)) {
                    if (huiVar.d) {
                        System.arraycopy(huiVar2.a, 0, huiVar.a, 0, 0);
                        System.arraycopy(huiVar2.b, 0, huiVar.b, 0, 0);
                    } else {
                        scg.a();
                        return;
                    }
                }
            }
        }
        asiVar.zzc = huiVar;
    }

    public static void p(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mri mriVar = (mri) w6bVar.b;
            int i2 = 0;
            if (z) {
                mriVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                mriVar.j(i3);
                while (i2 < list.size()) {
                    mriVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                mriVar.j(i << 3);
                mriVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mri mriVar = (mri) w6bVar.b;
            int i2 = 0;
            if (z) {
                mriVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                mriVar.j(i3);
                while (i2 < list.size()) {
                    mriVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mriVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mri mriVar = (mri) w6bVar.b;
            int i2 = 0;
            if (z) {
                mriVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += mri.m(((Integer) list.get(i4)).intValue());
                }
                mriVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        mriVar.j(intValue);
                    } else {
                        mriVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                mriVar.j(i << 3);
                if (intValue2 >= 0) {
                    mriVar.j(intValue2);
                } else {
                    mriVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mri mriVar = (mri) w6bVar.b;
            int i2 = 0;
            if (z) {
                mriVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                mriVar.j(i3);
                while (i2 < list.size()) {
                    mriVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mriVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mri mriVar = (mri) w6bVar.b;
            int i2 = 0;
            if (z) {
                mriVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                mriVar.j(i3);
                while (i2 < list.size()) {
                    mriVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mriVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mri mriVar = (mri) w6bVar.b;
            int i2 = 0;
            if (z) {
                mriVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                mriVar.j(i3);
                while (i2 < list.size()) {
                    mriVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mriVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mri mriVar = (mri) w6bVar.b;
            int i2 = 0;
            if (z) {
                mriVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += mri.m(((Integer) list.get(i4)).intValue());
                }
                mriVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        mriVar.j(intValue);
                    } else {
                        mriVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                mriVar.j(i << 3);
                if (intValue2 >= 0) {
                    mriVar.j(intValue2);
                } else {
                    mriVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mri mriVar = (mri) w6bVar.b;
            int i2 = 0;
            if (z) {
                mriVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += mri.p(((Long) list.get(i4)).longValue());
                }
                mriVar.j(i3);
                while (i2 < list.size()) {
                    mriVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mriVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mri mriVar = (mri) w6bVar.b;
            int i2 = 0;
            if (z) {
                mriVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                mriVar.j(i3);
                while (i2 < list.size()) {
                    mriVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mriVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mri mriVar = (mri) w6bVar.b;
            int i2 = 0;
            if (z) {
                mriVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                mriVar.j(i3);
                while (i2 < list.size()) {
                    mriVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                mriVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
