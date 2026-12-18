package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class yaa {
    public static final Class a;
    public static final tsc b;
    public static final tsc c;

    static {
        Class<?> cls;
        Class<?> cls2;
        oc9 oc9Var = oc9.c;
        tsc tscVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            oc9 oc9Var2 = oc9.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                tscVar = (tsc) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = tscVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof u26) {
            u26 u26Var = (u26) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += mo2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (mo2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (mo2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof u26) {
            u26 u26Var = (u26) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += mo2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof yt6) {
            yt6 yt6Var = (yt6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += mo2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof u26) {
                xv2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += mo2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof yt6) {
                xv2.u(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += mo2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof u26) {
            u26 u26Var = (u26) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += mo2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof yt6) {
            yt6 yt6Var = (yt6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += mo2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(tsc tscVar, Object obj, Object obj2) {
        tscVar.getClass();
        d35 d35Var = (d35) obj;
        ssc sscVar = d35Var.unknownFields;
        ssc sscVar2 = ((d35) obj2).unknownFields;
        ssc sscVar3 = ssc.f;
        if (!sscVar3.equals(sscVar2)) {
            if (sscVar3.equals(sscVar)) {
                int i = sscVar.a + sscVar2.a;
                int[] copyOf = Arrays.copyOf(sscVar.b, i);
                System.arraycopy(sscVar2.b, 0, copyOf, sscVar.a, sscVar2.a);
                Object[] copyOf2 = Arrays.copyOf(sscVar.c, i);
                System.arraycopy(sscVar2.c, 0, copyOf2, sscVar.a, sscVar2.a);
                sscVar = new ssc(i, copyOf, copyOf2, true);
            } else {
                sscVar.getClass();
                if (!sscVar2.equals(sscVar3)) {
                    if (sscVar.e) {
                        int i2 = sscVar.a + sscVar2.a;
                        sscVar.a(i2);
                        System.arraycopy(sscVar2.b, 0, sscVar.b, sscVar.a, sscVar2.a);
                        System.arraycopy(sscVar2.c, 0, sscVar.c, sscVar.a, sscVar2.a);
                        sscVar.a = i2;
                    } else {
                        hpd.a();
                        return;
                    }
                }
            }
        }
        d35Var.unknownFields = sscVar;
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

    public static void m(int i, List list, sud sudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mo2 mo2Var = (mo2) sudVar.b;
            if (!(list instanceof go0)) {
                int i2 = 0;
                if (z) {
                    mo2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    mo2Var.C(i3);
                    while (i2 < list.size()) {
                        mo2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    mo2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void n(int i, List list, sud sudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mo2 mo2Var = (mo2) sudVar.b;
            if (!(list instanceof ev3)) {
                int i2 = 0;
                if (z) {
                    mo2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    mo2Var.C(i3);
                    while (i2 < list.size()) {
                        mo2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    mo2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void o(int i, List list, sud sudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mo2 mo2Var = (mo2) sudVar.b;
            if (!(list instanceof u26)) {
                int i2 = 0;
                if (z) {
                    mo2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += mo2.i(((Integer) list.get(i4)).intValue());
                    }
                    mo2Var.C(i3);
                    while (i2 < list.size()) {
                        mo2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    mo2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void p(int i, List list, sud sudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mo2 mo2Var = (mo2) sudVar.b;
            if (!(list instanceof u26)) {
                int i2 = 0;
                if (z) {
                    mo2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    mo2Var.C(i3);
                    while (i2 < list.size()) {
                        mo2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    mo2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void q(int i, List list, sud sudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mo2 mo2Var = (mo2) sudVar.b;
            if (!(list instanceof yt6)) {
                int i2 = 0;
                if (z) {
                    mo2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    mo2Var.C(i3);
                    while (i2 < list.size()) {
                        mo2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    mo2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void r(int i, List list, sud sudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mo2 mo2Var = (mo2) sudVar.b;
            if (!(list instanceof ks4)) {
                int i2 = 0;
                if (z) {
                    mo2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    mo2Var.C(i3);
                    while (i2 < list.size()) {
                        mo2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    mo2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void s(int i, List list, sud sudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mo2 mo2Var = (mo2) sudVar.b;
            if (!(list instanceof u26)) {
                int i2 = 0;
                if (z) {
                    mo2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += mo2.i(((Integer) list.get(i4)).intValue());
                    }
                    mo2Var.C(i3);
                    while (i2 < list.size()) {
                        mo2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    mo2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void t(int i, List list, sud sudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mo2 mo2Var = (mo2) sudVar.b;
            if (!(list instanceof yt6)) {
                int i2 = 0;
                if (z) {
                    mo2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += mo2.i(((Long) list.get(i4)).longValue());
                    }
                    mo2Var.C(i3);
                    while (i2 < list.size()) {
                        mo2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    mo2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void u(int i, List list, sud sudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mo2 mo2Var = (mo2) sudVar.b;
            if (!(list instanceof u26)) {
                int i2 = 0;
                if (z) {
                    mo2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    mo2Var.C(i3);
                    while (i2 < list.size()) {
                        mo2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    mo2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void v(int i, List list, sud sudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mo2 mo2Var = (mo2) sudVar.b;
            if (!(list instanceof yt6)) {
                int i2 = 0;
                if (z) {
                    mo2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    mo2Var.C(i3);
                    while (i2 < list.size()) {
                        mo2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    mo2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void w(int i, List list, sud sudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mo2 mo2Var = (mo2) sudVar.b;
            if (!(list instanceof u26)) {
                int i2 = 0;
                if (z) {
                    mo2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += mo2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    mo2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        mo2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    mo2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void x(int i, List list, sud sudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mo2 mo2Var = (mo2) sudVar.b;
            if (!(list instanceof yt6)) {
                int i2 = 0;
                if (z) {
                    mo2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += mo2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    mo2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        mo2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    mo2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void y(int i, List list, sud sudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mo2 mo2Var = (mo2) sudVar.b;
            if (!(list instanceof u26)) {
                int i2 = 0;
                if (z) {
                    mo2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += mo2.h(((Integer) list.get(i4)).intValue());
                    }
                    mo2Var.C(i3);
                    while (i2 < list.size()) {
                        mo2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    mo2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static void z(int i, List list, sud sudVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            mo2 mo2Var = (mo2) sudVar.b;
            if (!(list instanceof yt6)) {
                int i2 = 0;
                if (z) {
                    mo2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += mo2.i(((Long) list.get(i4)).longValue());
                    }
                    mo2Var.C(i3);
                    while (i2 < list.size()) {
                        mo2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    mo2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nhc.g();
        }
    }

    public static Object j(Object obj, int i, d36 d36Var, Object obj2, tsc tscVar) {
        return obj2;
    }
}
