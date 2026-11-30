package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class zx9 {
    public static final Class a;
    public static final rdc b;
    public static final rdc c;

    static {
        Class<?> cls;
        Class<?> cls2;
        d09 d09Var = d09.c;
        rdc rdcVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            d09 d09Var2 = d09.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                rdcVar = (rdc) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = rdcVar;
        c = new Object();
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof it5) {
            it5 it5Var = (it5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += hl2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (hl2.g(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (hl2.g(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof it5) {
            it5 it5Var = (it5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += hl2.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ek6) {
            ek6 ek6Var = (ek6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += hl2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof it5) {
                ls2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += hl2.h((intValue << 1) ^ (intValue >> 31));
                }
                return i;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (list instanceof ek6) {
                ls2.t(list);
                if (size > 0) {
                    throw null;
                }
            } else {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += hl2.i((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof it5) {
            it5 it5Var = (it5) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += hl2.h(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ek6) {
            ek6 ek6Var = (ek6) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += hl2.i(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(rdc rdcVar, Object obj, Object obj2) {
        rdcVar.getClass();
        bw4 bw4Var = (bw4) obj;
        qdc qdcVar = bw4Var.unknownFields;
        qdc qdcVar2 = ((bw4) obj2).unknownFields;
        qdc qdcVar3 = qdc.f;
        if (!qdcVar3.equals(qdcVar2)) {
            if (qdcVar3.equals(qdcVar)) {
                int i = qdcVar.a + qdcVar2.a;
                int[] copyOf = Arrays.copyOf(qdcVar.b, i);
                System.arraycopy(qdcVar2.b, 0, copyOf, qdcVar.a, qdcVar2.a);
                Object[] copyOf2 = Arrays.copyOf(qdcVar.c, i);
                System.arraycopy(qdcVar2.c, 0, copyOf2, qdcVar.a, qdcVar2.a);
                qdcVar = new qdc(i, copyOf, copyOf2, true);
            } else {
                qdcVar.getClass();
                if (!qdcVar2.equals(qdcVar3)) {
                    if (qdcVar.e) {
                        int i2 = qdcVar.a + qdcVar2.a;
                        qdcVar.a(i2);
                        System.arraycopy(qdcVar2.b, 0, qdcVar.b, qdcVar.a, qdcVar2.a);
                        System.arraycopy(qdcVar2.c, 0, qdcVar.c, qdcVar.a, qdcVar2.a);
                        qdcVar.a = i2;
                    } else {
                        p4d.b();
                        return;
                    }
                }
            }
        }
        bw4Var.unknownFields = qdcVar;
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

    public static void m(int i, List list, pdd pddVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            hl2 hl2Var = (hl2) pddVar.b;
            if (!(list instanceof gm0)) {
                int i2 = 0;
                if (z) {
                    hl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Boolean) list.get(i4)).getClass();
                        i3++;
                    }
                    hl2Var.C(i3);
                    while (i2 < list.size()) {
                        hl2Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    hl2Var.n(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void n(int i, List list, pdd pddVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            hl2 hl2Var = (hl2) pddVar.b;
            if (!(list instanceof bq3)) {
                int i2 = 0;
                if (z) {
                    hl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    hl2Var.C(i3);
                    while (i2 < list.size()) {
                        hl2Var.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    hl2Var.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void o(int i, List list, pdd pddVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            hl2 hl2Var = (hl2) pddVar.b;
            if (!(list instanceof it5)) {
                int i2 = 0;
                if (z) {
                    hl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += hl2.i(((Integer) list.get(i4)).intValue());
                    }
                    hl2Var.C(i3);
                    while (i2 < list.size()) {
                        hl2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    hl2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void p(int i, List list, pdd pddVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            hl2 hl2Var = (hl2) pddVar.b;
            if (!(list instanceof it5)) {
                int i2 = 0;
                if (z) {
                    hl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    hl2Var.C(i3);
                    while (i2 < list.size()) {
                        hl2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    hl2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void q(int i, List list, pdd pddVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            hl2 hl2Var = (hl2) pddVar.b;
            if (!(list instanceof ek6)) {
                int i2 = 0;
                if (z) {
                    hl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    hl2Var.C(i3);
                    while (i2 < list.size()) {
                        hl2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    hl2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void r(int i, List list, pdd pddVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            hl2 hl2Var = (hl2) pddVar.b;
            if (!(list instanceof vl4)) {
                int i2 = 0;
                if (z) {
                    hl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    hl2Var.C(i3);
                    while (i2 < list.size()) {
                        hl2Var.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    hl2Var.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void s(int i, List list, pdd pddVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            hl2 hl2Var = (hl2) pddVar.b;
            if (!(list instanceof it5)) {
                int i2 = 0;
                if (z) {
                    hl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += hl2.i(((Integer) list.get(i4)).intValue());
                    }
                    hl2Var.C(i3);
                    while (i2 < list.size()) {
                        hl2Var.v(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    hl2Var.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void t(int i, List list, pdd pddVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            hl2 hl2Var = (hl2) pddVar.b;
            if (!(list instanceof ek6)) {
                int i2 = 0;
                if (z) {
                    hl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += hl2.i(((Long) list.get(i4)).longValue());
                    }
                    hl2Var.C(i3);
                    while (i2 < list.size()) {
                        hl2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    hl2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void u(int i, List list, pdd pddVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            hl2 hl2Var = (hl2) pddVar.b;
            if (!(list instanceof it5)) {
                int i2 = 0;
                if (z) {
                    hl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Integer) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    hl2Var.C(i3);
                    while (i2 < list.size()) {
                        hl2Var.r(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    hl2Var.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void v(int i, List list, pdd pddVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            hl2 hl2Var = (hl2) pddVar.b;
            if (!(list instanceof ek6)) {
                int i2 = 0;
                if (z) {
                    hl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    hl2Var.C(i3);
                    while (i2 < list.size()) {
                        hl2Var.t(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    hl2Var.s(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void w(int i, List list, pdd pddVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            hl2 hl2Var = (hl2) pddVar.b;
            if (!(list instanceof it5)) {
                int i2 = 0;
                if (z) {
                    hl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        int intValue = ((Integer) list.get(i4)).intValue();
                        i3 += hl2.h((intValue << 1) ^ (intValue >> 31));
                    }
                    hl2Var.C(i3);
                    while (i2 < list.size()) {
                        int intValue2 = ((Integer) list.get(i2)).intValue();
                        hl2Var.C((intValue2 << 1) ^ (intValue2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    hl2Var.B(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void x(int i, List list, pdd pddVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            hl2 hl2Var = (hl2) pddVar.b;
            if (!(list instanceof ek6)) {
                int i2 = 0;
                if (z) {
                    hl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += hl2.i((longValue << 1) ^ (longValue >> 63));
                    }
                    hl2Var.C(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        hl2Var.E((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    hl2Var.D(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void y(int i, List list, pdd pddVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            hl2 hl2Var = (hl2) pddVar.b;
            if (!(list instanceof it5)) {
                int i2 = 0;
                if (z) {
                    hl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += hl2.h(((Integer) list.get(i4)).intValue());
                    }
                    hl2Var.C(i3);
                    while (i2 < list.size()) {
                        hl2Var.C(((Integer) list.get(i2)).intValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    hl2Var.B(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static void z(int i, List list, pdd pddVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            hl2 hl2Var = (hl2) pddVar.b;
            if (!(list instanceof ek6)) {
                int i2 = 0;
                if (z) {
                    hl2Var.A(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += hl2.i(((Long) list.get(i4)).longValue());
                    }
                    hl2Var.C(i3);
                    while (i2 < list.size()) {
                        hl2Var.E(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    hl2Var.D(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            fhc.d();
        }
    }

    public static Object j(Object obj, int i, rt5 rt5Var, Object obj2, rdc rdcVar) {
        return obj2;
    }
}
