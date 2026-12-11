package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class w1a {
    public static final Class a;
    public static final zhc b;
    public static final zhc c;

    static {
        Class<?> cls;
        Class<?> cls2;
        o49 o49Var = o49.c;
        zhc zhcVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            o49 o49Var2 = o49.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                zhcVar = (zhc) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = zhcVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof qw5) {
            qw5 qw5Var = (qw5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += xm2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (xm2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (xm2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof qw5) {
            qw5 qw5Var = (qw5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += xm2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof rn6) {
            rn6 rn6Var = (rn6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += xm2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof qw5) {
                ku2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += xm2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof rn6) {
                ku2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += xm2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof qw5) {
            qw5 qw5Var = (qw5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += xm2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof rn6) {
            rn6 rn6Var = (rn6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += xm2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(zhc zhcVar, Object obj, Object obj2) {
        zhcVar.getClass();
        jy4 jy4Var = (jy4) obj;
        yhc yhcVar = jy4Var.unknownFields;
        yhc yhcVar2 = ((jy4) obj2).unknownFields;
        yhc yhcVar3 = yhc.f;
        if (!yhcVar3.equals(yhcVar2)) {
            if (yhcVar3.equals(yhcVar)) {
                int i = yhcVar.a + yhcVar2.a;
                int[] copyOf = Arrays.copyOf(yhcVar.b, i);
                System.arraycopy(yhcVar2.b, 0, copyOf, yhcVar.a, yhcVar2.a);
                Object[] copyOf2 = Arrays.copyOf(yhcVar.c, i);
                System.arraycopy(yhcVar2.c, 0, copyOf2, yhcVar.a, yhcVar2.a);
                yhcVar = new yhc(i, copyOf, copyOf2, true);
            } else {
                yhcVar.getClass();
                if (!yhcVar2.equals(yhcVar3)) {
                    if (yhcVar.e) {
                        int i2 = yhcVar.a + yhcVar2.a;
                        yhcVar.a(i2);
                        System.arraycopy(yhcVar2.b, 0, yhcVar.b, yhcVar.a, yhcVar2.a);
                        System.arraycopy(yhcVar2.c, 0, yhcVar.c, yhcVar.a, yhcVar2.a);
                        yhcVar.a = i2;
                    } else {
                        t8d.b();
                        return;
                    }
                }
            }
        }
        jy4Var.unknownFields = yhcVar;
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

    public static void m(int i, List list, a55 a55Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) a55Var.a;
            if (!(list instanceof pn0)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            odc.d();
        }
    }

    public static void n(int i, List list, a55 a55Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) a55Var.a;
            if (!(list instanceof xr3)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            odc.d();
        }
    }

    public static void o(int i, List list, a55 a55Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) a55Var.a;
            if (!(list instanceof qw5)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += xm2.i(((Integer) list.get(i4)).intValue());
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            odc.d();
        }
    }

    public static void p(int i, List list, a55 a55Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) a55Var.a;
            if (!(list instanceof qw5)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            odc.d();
        }
    }

    public static void q(int i, List list, a55 a55Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) a55Var.a;
            if (!(list instanceof rn6)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            odc.d();
        }
    }

    public static void r(int i, List list, a55 a55Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) a55Var.a;
            if (!(list instanceof bo4)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            odc.d();
        }
    }

    public static void s(int i, List list, a55 a55Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) a55Var.a;
            if (!(list instanceof qw5)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += xm2.i(((Integer) list.get(i4)).intValue());
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            odc.d();
        }
    }

    public static void t(int i, List list, a55 a55Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) a55Var.a;
            if (!(list instanceof rn6)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += xm2.i(((Long) list.get(i4)).longValue());
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            odc.d();
        }
    }

    public static void u(int i, List list, a55 a55Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) a55Var.a;
            if (!(list instanceof qw5)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            odc.d();
        }
    }

    public static void v(int i, List list, a55 a55Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) a55Var.a;
            if (!(list instanceof rn6)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            odc.d();
        }
    }

    public static void w(int i, List list, a55 a55Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) a55Var.a;
            if (!(list instanceof qw5)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += xm2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        xm2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    xm2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            odc.d();
        }
    }

    public static void x(int i, List list, a55 a55Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) a55Var.a;
            if (!(list instanceof rn6)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += xm2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        xm2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    xm2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            odc.d();
        }
    }

    public static void y(int i, List list, a55 a55Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) a55Var.a;
            if (!(list instanceof qw5)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += xm2.h(((Integer) list.get(i4)).intValue());
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            odc.d();
        }
    }

    public static void z(int i, List list, a55 a55Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            xm2 xm2Var = (xm2) a55Var.a;
            if (!(list instanceof rn6)) {
                int i2 = 0;
                if (z) {
                    xm2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += xm2.i(((Long) list.get(i4)).longValue());
                    }
                    xm2Var.C(i3);
                    while (i2 < list.size()) {
                        xm2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    xm2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            odc.d();
        }
    }

    public static Object j(Object obj, int i, zw5 zw5Var, Object obj2, zhc zhcVar) {
        return obj2;
    }
}
