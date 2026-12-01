package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class yy9 {
    public static final Class a;
    public static final tec b;
    public static final tec c;

    static {
        Class<?> cls;
        Class<?> cls2;
        d19 d19Var = d19.c;
        tec tecVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            d19 d19Var2 = d19.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                tecVar = (tec) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = tecVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fu5) {
            fu5 fu5Var = (fu5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += am2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (am2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (am2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fu5) {
            fu5 fu5Var = (fu5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += am2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof bl6) {
            bl6 bl6Var = (bl6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += am2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof fu5) {
                et2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += am2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof bl6) {
                et2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += am2.i((longValue << 1) ^ (longValue >> 63));
                }
                return i;
            }
        }
        return 0;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof fu5) {
            fu5 fu5Var = (fu5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += am2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof bl6) {
            bl6 bl6Var = (bl6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += am2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(tec tecVar, Object obj, Object obj2) {
        tecVar.getClass();
        xw4 xw4Var = (xw4) obj;
        sec secVar = xw4Var.unknownFields;
        sec secVar2 = ((xw4) obj2).unknownFields;
        sec secVar3 = sec.f;
        if (!secVar3.equals(secVar2)) {
            if (secVar3.equals(secVar)) {
                int i = secVar.a + secVar2.a;
                int[] copyOf = Arrays.copyOf(secVar.b, i);
                System.arraycopy(secVar2.b, 0, copyOf, secVar.a, secVar2.a);
                Object[] copyOf2 = Arrays.copyOf(secVar.c, i);
                System.arraycopy(secVar2.c, 0, copyOf2, secVar.a, secVar2.a);
                secVar = new sec(i, copyOf, copyOf2, true);
            } else {
                secVar.getClass();
                if (!secVar2.equals(secVar3)) {
                    if (secVar.e) {
                        int i2 = secVar.a + secVar2.a;
                        secVar.a(i2);
                        System.arraycopy(secVar2.b, 0, secVar.b, secVar.a, secVar2.a);
                        System.arraycopy(secVar2.c, 0, secVar.c, secVar.a, secVar2.a);
                        secVar.a = i2;
                    } else {
                        p5d.b();
                        return;
                    }
                }
            }
        }
        xw4Var.unknownFields = secVar;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void m(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof rm0)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void n(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof vq3)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void o(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof fu5)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += am2.i(((Integer) list.get(i4)).intValue());
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void p(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof fu5)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void q(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof bl6)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void r(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof sm4)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void s(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof fu5)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += am2.i(((Integer) list.get(i4)).intValue());
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void t(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof bl6)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += am2.i(((Long) list.get(i4)).longValue());
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void u(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof fu5)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void v(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof bl6)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void w(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof fu5)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += am2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        am2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    am2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void x(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof bl6)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += am2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        am2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    am2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void y(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof fu5)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += am2.h(((Integer) list.get(i4)).intValue());
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static void z(int i, List list, l25 l25Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            am2 am2Var = (am2) l25Var.a;
            if (!(list instanceof bl6)) {
                int i2 = 0;
                if (z) {
                    am2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += am2.i(((Long) list.get(i4)).longValue());
                    }
                    am2Var.C(i3);
                    while (i2 < list.size()) {
                        am2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    am2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hic.d();
        }
    }

    public static Object j(Object obj, int i, ou5 ou5Var, Object obj2, tec tecVar) {
        return obj2;
    }
}
