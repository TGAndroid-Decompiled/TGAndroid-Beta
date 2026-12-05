package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class z0a {
    public static final Class a;
    public static final ihc b;
    public static final ihc c;

    static {
        Class<?> cls;
        Class<?> cls2;
        f39 f39Var = f39.c;
        ihc ihcVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            f39 f39Var2 = f39.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                ihcVar = (ihc) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = ihcVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof jv5) {
            jv5 jv5Var = (jv5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += om2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (om2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (om2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof jv5) {
            jv5 jv5Var = (jv5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += om2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof hm6) {
            hm6 hm6Var = (hm6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += om2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof jv5) {
                zt2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += om2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof hm6) {
                zt2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += om2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof jv5) {
            jv5 jv5Var = (jv5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += om2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof hm6) {
            hm6 hm6Var = (hm6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += om2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(ihc ihcVar, Object obj, Object obj2) {
        ihcVar.getClass();
        by4 by4Var = (by4) obj;
        hhc hhcVar = by4Var.unknownFields;
        hhc hhcVar2 = ((by4) obj2).unknownFields;
        hhc hhcVar3 = hhc.f;
        if (!hhcVar3.equals(hhcVar2)) {
            if (hhcVar3.equals(hhcVar)) {
                int i = hhcVar.a + hhcVar2.a;
                int[] copyOf = Arrays.copyOf(hhcVar.b, i);
                System.arraycopy(hhcVar2.b, 0, copyOf, hhcVar.a, hhcVar2.a);
                Object[] copyOf2 = Arrays.copyOf(hhcVar.c, i);
                System.arraycopy(hhcVar2.c, 0, copyOf2, hhcVar.a, hhcVar2.a);
                hhcVar = new hhc(i, copyOf, copyOf2, true);
            } else {
                hhcVar.getClass();
                if (!hhcVar2.equals(hhcVar3)) {
                    if (hhcVar.e) {
                        int i2 = hhcVar.a + hhcVar2.a;
                        hhcVar.a(i2);
                        System.arraycopy(hhcVar2.b, 0, hhcVar.b, hhcVar.a, hhcVar2.a);
                        System.arraycopy(hhcVar2.c, 0, hhcVar.c, hhcVar.a, hhcVar2.a);
                        hhcVar.a = i2;
                    } else {
                        b8d.b();
                        return;
                    }
                }
            }
        }
        by4Var.unknownFields = hhcVar;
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

    public static void m(int i, List list, p35 p35Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) p35Var.a;
            if (!(list instanceof en0)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void n(int i, List list, p35 p35Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) p35Var.a;
            if (!(list instanceof rr3)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void o(int i, List list, p35 p35Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) p35Var.a;
            if (!(list instanceof jv5)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += om2.i(((Integer) list.get(i4)).intValue());
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void p(int i, List list, p35 p35Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) p35Var.a;
            if (!(list instanceof jv5)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void q(int i, List list, p35 p35Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) p35Var.a;
            if (!(list instanceof hm6)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void r(int i, List list, p35 p35Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) p35Var.a;
            if (!(list instanceof wn4)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void s(int i, List list, p35 p35Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) p35Var.a;
            if (!(list instanceof jv5)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += om2.i(((Integer) list.get(i4)).intValue());
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void t(int i, List list, p35 p35Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) p35Var.a;
            if (!(list instanceof hm6)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += om2.i(((Long) list.get(i4)).longValue());
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void u(int i, List list, p35 p35Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) p35Var.a;
            if (!(list instanceof jv5)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void v(int i, List list, p35 p35Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) p35Var.a;
            if (!(list instanceof hm6)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void w(int i, List list, p35 p35Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) p35Var.a;
            if (!(list instanceof jv5)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += om2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        om2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    om2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void x(int i, List list, p35 p35Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) p35Var.a;
            if (!(list instanceof hm6)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += om2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        om2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    om2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void y(int i, List list, p35 p35Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) p35Var.a;
            if (!(list instanceof jv5)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += om2.h(((Integer) list.get(i4)).intValue());
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static void z(int i, List list, p35 p35Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            om2 om2Var = (om2) p35Var.a;
            if (!(list instanceof hm6)) {
                int i2 = 0;
                if (z) {
                    om2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += om2.i(((Long) list.get(i4)).longValue());
                    }
                    om2Var.C(i3);
                    while (i2 < list.size()) {
                        om2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    om2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            ucc.d();
        }
    }

    public static Object j(Object obj, int i, sv5 sv5Var, Object obj2, ihc ihcVar) {
        return obj2;
    }
}
