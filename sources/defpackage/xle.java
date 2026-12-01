package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class xle {
    public static final jgd a;

    static {
        rke rkeVar = rke.c;
        a = new Object();
    }

    public static void a(int i, List list, ac9 ac9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            l6e l6eVar = (l6e) ac9Var.b;
            int i2 = 0;
            if (list instanceof qce) {
                qce qceVar = (qce) list;
                if (z) {
                    l6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < qceVar.c; i4++) {
                        int i5 = qceVar.i(i4);
                        i3 += l6e.b((i5 << 1) ^ (i5 >> 31));
                    }
                    l6eVar.o(i3);
                    while (i2 < qceVar.c) {
                        int i6 = qceVar.i(i2);
                        l6eVar.o((i6 << 1) ^ (i6 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < qceVar.c) {
                    int i7 = qceVar.i(i2);
                    l6eVar.n(i, (i7 << 1) ^ (i7 >> 31));
                    i2++;
                }
            } else if (z) {
                l6eVar.m(i, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += l6e.b((intValue << 1) ^ (intValue >> 31));
                }
                l6eVar.o(i8);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    l6eVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    l6eVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, ac9 ac9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            l6e l6eVar = (l6e) ac9Var.b;
            if (!(list instanceof vge)) {
                int i2 = 0;
                if (z) {
                    l6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += l6e.c((longValue << 1) ^ (longValue >> 63));
                    }
                    l6eVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        l6eVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    l6eVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            kic.d();
        }
    }

    public static void c(int i, List list, ac9 ac9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            l6e l6eVar = (l6e) ac9Var.b;
            int i2 = 0;
            if (list instanceof qce) {
                qce qceVar = (qce) list;
                if (z) {
                    l6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < qceVar.c; i4++) {
                        i3 += l6e.b(qceVar.i(i4));
                    }
                    l6eVar.o(i3);
                    while (i2 < qceVar.c) {
                        l6eVar.o(qceVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < qceVar.c) {
                    l6eVar.n(i, qceVar.i(i2));
                    i2++;
                }
            } else if (z) {
                l6eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += l6e.b(((Integer) list.get(i6)).intValue());
                }
                l6eVar.o(i5);
                while (i2 < list.size()) {
                    l6eVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    l6eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, ac9 ac9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            l6e l6eVar = (l6e) ac9Var.b;
            if (!(list instanceof vge)) {
                int i2 = 0;
                if (z) {
                    l6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += l6e.c(((Long) list.get(i4)).longValue());
                    }
                    l6eVar.o(i3);
                    while (i2 < list.size()) {
                        l6eVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    l6eVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            kic.d();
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
        if (list instanceof qce) {
            qce qceVar = (qce) list;
            int i2 = 0;
            while (i < size) {
                i2 += l6e.c(qceVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += l6e.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l6e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l6e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof qce) {
            qce qceVar = (qce) list;
            int i2 = 0;
            while (i < size) {
                i2 += l6e.c(qceVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += l6e.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vge) {
            vge vgeVar = (vge) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += l6e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof qce) {
            qce qceVar = (qce) list;
            int i2 = 0;
            while (i < size) {
                int i3 = qceVar.i(i);
                i2 += l6e.b((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += l6e.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vge) {
            vge vgeVar = (vge) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += l6e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof qce) {
            qce qceVar = (qce) list;
            int i2 = 0;
            while (i < size) {
                i2 += l6e.b(qceVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += l6e.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vge) {
            vge vgeVar = (vge) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += l6e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        lce lceVar = (lce) obj;
        qoe qoeVar = lceVar.zzc;
        qoe qoeVar2 = ((lce) obj2).zzc;
        qoe qoeVar3 = qoe.f;
        if (!qoeVar3.equals(qoeVar2)) {
            if (qoeVar3.equals(qoeVar)) {
                int i = qoeVar.a + qoeVar2.a;
                int[] copyOf = Arrays.copyOf(qoeVar.b, i);
                System.arraycopy(qoeVar2.b, 0, copyOf, qoeVar.a, qoeVar2.a);
                Object[] copyOf2 = Arrays.copyOf(qoeVar.c, i);
                System.arraycopy(qoeVar2.c, 0, copyOf2, qoeVar.a, qoeVar2.a);
                qoeVar = new qoe(i, copyOf, copyOf2, true);
            } else {
                qoeVar.getClass();
                if (!qoeVar2.equals(qoeVar3)) {
                    if (qoeVar.e) {
                        int i2 = qoeVar.a + qoeVar2.a;
                        qoeVar.e(i2);
                        System.arraycopy(qoeVar2.b, 0, qoeVar.b, qoeVar.a, qoeVar2.a);
                        System.arraycopy(qoeVar2.c, 0, qoeVar.c, qoeVar.a, qoeVar2.a);
                        qoeVar.a = i2;
                    } else {
                        s5d.b();
                        return;
                    }
                }
            }
        }
        lceVar.zzc = qoeVar;
    }

    public static void p(int i, List list, ac9 ac9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            l6e l6eVar = (l6e) ac9Var.b;
            int i2 = l6eVar.c;
            byte[] bArr = l6eVar.b;
            if (!(list instanceof b3e)) {
                int i3 = 0;
                if (z) {
                    l6eVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    l6eVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = l6eVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            l6eVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new zl2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    l6eVar.o(i << 3);
                    int i8 = l6eVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        l6eVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new zl2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            kic.d();
        }
    }

    public static void q(int i, List list, ac9 ac9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            l6e l6eVar = (l6e) ac9Var.b;
            if (!(list instanceof i7e)) {
                int i2 = 0;
                if (z) {
                    l6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    l6eVar.o(i3);
                    while (i2 < list.size()) {
                        l6eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    l6eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            kic.d();
        }
    }

    public static void r(int i, List list, ac9 ac9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            l6e l6eVar = (l6e) ac9Var.b;
            int i2 = 0;
            if (list instanceof qce) {
                qce qceVar = (qce) list;
                if (z) {
                    l6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < qceVar.c; i4++) {
                        i3 += l6e.c(qceVar.i(i4));
                    }
                    l6eVar.o(i3);
                    while (i2 < qceVar.c) {
                        l6eVar.k(qceVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < qceVar.c) {
                    l6eVar.j(i, qceVar.i(i2));
                    i2++;
                }
            } else if (z) {
                l6eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += l6e.c(((Integer) list.get(i6)).intValue());
                }
                l6eVar.o(i5);
                while (i2 < list.size()) {
                    l6eVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    l6eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, ac9 ac9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            l6e l6eVar = (l6e) ac9Var.b;
            int i2 = 0;
            if (list instanceof qce) {
                qce qceVar = (qce) list;
                if (z) {
                    l6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < qceVar.c; i4++) {
                        qceVar.i(i4);
                        i3 += 4;
                    }
                    l6eVar.o(i3);
                    while (i2 < qceVar.c) {
                        l6eVar.g(qceVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < qceVar.c) {
                    l6eVar.f(i, qceVar.i(i2));
                    i2++;
                }
            } else if (z) {
                l6eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                l6eVar.o(i5);
                while (i2 < list.size()) {
                    l6eVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    l6eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, ac9 ac9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            l6e l6eVar = (l6e) ac9Var.b;
            if (!(list instanceof vge)) {
                int i2 = 0;
                if (z) {
                    l6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    l6eVar.o(i3);
                    while (i2 < list.size()) {
                        l6eVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    l6eVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            kic.d();
        }
    }

    public static void u(int i, List list, ac9 ac9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            l6e l6eVar = (l6e) ac9Var.b;
            if (!(list instanceof t9e)) {
                int i2 = 0;
                if (z) {
                    l6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    l6eVar.o(i3);
                    while (i2 < list.size()) {
                        l6eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    l6eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            kic.d();
        }
    }

    public static void v(int i, List list, ac9 ac9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            l6e l6eVar = (l6e) ac9Var.b;
            int i2 = 0;
            if (list instanceof qce) {
                qce qceVar = (qce) list;
                if (z) {
                    l6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < qceVar.c; i4++) {
                        i3 += l6e.c(qceVar.i(i4));
                    }
                    l6eVar.o(i3);
                    while (i2 < qceVar.c) {
                        l6eVar.k(qceVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < qceVar.c) {
                    l6eVar.j(i, qceVar.i(i2));
                    i2++;
                }
            } else if (z) {
                l6eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += l6e.c(((Integer) list.get(i6)).intValue());
                }
                l6eVar.o(i5);
                while (i2 < list.size()) {
                    l6eVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    l6eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, ac9 ac9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            l6e l6eVar = (l6e) ac9Var.b;
            if (!(list instanceof vge)) {
                int i2 = 0;
                if (z) {
                    l6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += l6e.c(((Long) list.get(i4)).longValue());
                    }
                    l6eVar.o(i3);
                    while (i2 < list.size()) {
                        l6eVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    l6eVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            kic.d();
        }
    }

    public static void x(int i, List list, ac9 ac9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            l6e l6eVar = (l6e) ac9Var.b;
            int i2 = 0;
            if (list instanceof qce) {
                qce qceVar = (qce) list;
                if (z) {
                    l6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < qceVar.c; i4++) {
                        qceVar.i(i4);
                        i3 += 4;
                    }
                    l6eVar.o(i3);
                    while (i2 < qceVar.c) {
                        l6eVar.g(qceVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < qceVar.c) {
                    l6eVar.f(i, qceVar.i(i2));
                    i2++;
                }
            } else if (z) {
                l6eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                l6eVar.o(i5);
                while (i2 < list.size()) {
                    l6eVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    l6eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, ac9 ac9Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            l6e l6eVar = (l6e) ac9Var.b;
            if (!(list instanceof vge)) {
                int i2 = 0;
                if (z) {
                    l6eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    l6eVar.o(i3);
                    while (i2 < list.size()) {
                        l6eVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    l6eVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            kic.d();
        }
    }
}
