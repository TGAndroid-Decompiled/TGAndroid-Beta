package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class xme {
    public static final jhd a;

    static {
        rle rleVar = rle.c;
        a = new Object();
    }

    public static void a(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            l7e l7eVar = (l7e) hxdVar.a;
            int i2 = 0;
            if (list instanceof qde) {
                qde qdeVar = (qde) list;
                if (z) {
                    l7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < qdeVar.c; i4++) {
                        int i5 = qdeVar.i(i4);
                        i3 += l7e.b((i5 << 1) ^ (i5 >> 31));
                    }
                    l7eVar.o(i3);
                    while (i2 < qdeVar.c) {
                        int i6 = qdeVar.i(i2);
                        l7eVar.o((i6 << 1) ^ (i6 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < qdeVar.c) {
                    int i7 = qdeVar.i(i2);
                    l7eVar.n(i, (i7 << 1) ^ (i7 >> 31));
                    i2++;
                }
            } else if (z) {
                l7eVar.m(i, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += l7e.b((intValue << 1) ^ (intValue >> 31));
                }
                l7eVar.o(i8);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    l7eVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    l7eVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            l7e l7eVar = (l7e) hxdVar.a;
            if (!(list instanceof vhe)) {
                int i2 = 0;
                if (z) {
                    l7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += l7e.c((longValue << 1) ^ (longValue >> 63));
                    }
                    l7eVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        l7eVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    l7eVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void c(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            l7e l7eVar = (l7e) hxdVar.a;
            int i2 = 0;
            if (list instanceof qde) {
                qde qdeVar = (qde) list;
                if (z) {
                    l7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < qdeVar.c; i4++) {
                        i3 += l7e.b(qdeVar.i(i4));
                    }
                    l7eVar.o(i3);
                    while (i2 < qdeVar.c) {
                        l7eVar.o(qdeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < qdeVar.c) {
                    l7eVar.n(i, qdeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                l7eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += l7e.b(((Integer) list.get(i6)).intValue());
                }
                l7eVar.o(i5);
                while (i2 < list.size()) {
                    l7eVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    l7eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            l7e l7eVar = (l7e) hxdVar.a;
            if (!(list instanceof vhe)) {
                int i2 = 0;
                if (z) {
                    l7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += l7e.c(((Long) list.get(i4)).longValue());
                    }
                    l7eVar.o(i3);
                    while (i2 < list.size()) {
                        l7eVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    l7eVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            rkc.c();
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
        if (list instanceof qde) {
            qde qdeVar = (qde) list;
            int i2 = 0;
            while (i < size) {
                i2 += l7e.c(qdeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += l7e.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l7e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l7e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof qde) {
            qde qdeVar = (qde) list;
            int i2 = 0;
            while (i < size) {
                i2 += l7e.c(qdeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += l7e.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vhe) {
            vhe vheVar = (vhe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += l7e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof qde) {
            qde qdeVar = (qde) list;
            int i2 = 0;
            while (i < size) {
                int i3 = qdeVar.i(i);
                i2 += l7e.b((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += l7e.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vhe) {
            vhe vheVar = (vhe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += l7e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof qde) {
            qde qdeVar = (qde) list;
            int i2 = 0;
            while (i < size) {
                i2 += l7e.b(qdeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += l7e.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof vhe) {
            vhe vheVar = (vhe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += l7e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        lde ldeVar = (lde) obj;
        qpe qpeVar = ldeVar.zzc;
        qpe qpeVar2 = ((lde) obj2).zzc;
        qpe qpeVar3 = qpe.f;
        if (!qpeVar3.equals(qpeVar2)) {
            if (qpeVar3.equals(qpeVar)) {
                int i = qpeVar.a + qpeVar2.a;
                int[] copyOf = Arrays.copyOf(qpeVar.b, i);
                System.arraycopy(qpeVar2.b, 0, copyOf, qpeVar.a, qpeVar2.a);
                Object[] copyOf2 = Arrays.copyOf(qpeVar.c, i);
                System.arraycopy(qpeVar2.c, 0, copyOf2, qpeVar.a, qpeVar2.a);
                qpeVar = new qpe(i, copyOf, copyOf2, true);
            } else {
                qpeVar.getClass();
                if (!qpeVar2.equals(qpeVar3)) {
                    if (qpeVar.e) {
                        int i2 = qpeVar.a + qpeVar2.a;
                        qpeVar.e(i2);
                        System.arraycopy(qpeVar2.b, 0, qpeVar.b, qpeVar.a, qpeVar2.a);
                        System.arraycopy(qpeVar2.c, 0, qpeVar.c, qpeVar.a, qpeVar2.a);
                        qpeVar.a = i2;
                    } else {
                        h7d.b();
                        return;
                    }
                }
            }
        }
        ldeVar.zzc = qpeVar;
    }

    public static void p(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            l7e l7eVar = (l7e) hxdVar.a;
            int i2 = l7eVar.c;
            byte[] bArr = l7eVar.b;
            if (!(list instanceof c4e)) {
                int i3 = 0;
                if (z) {
                    l7eVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    l7eVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = l7eVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            l7eVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new nm2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    l7eVar.o(i << 3);
                    int i8 = l7eVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        l7eVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new nm2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            rkc.c();
        }
    }

    public static void q(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            l7e l7eVar = (l7e) hxdVar.a;
            if (!(list instanceof i8e)) {
                int i2 = 0;
                if (z) {
                    l7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    l7eVar.o(i3);
                    while (i2 < list.size()) {
                        l7eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    l7eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void r(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            l7e l7eVar = (l7e) hxdVar.a;
            int i2 = 0;
            if (list instanceof qde) {
                qde qdeVar = (qde) list;
                if (z) {
                    l7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < qdeVar.c; i4++) {
                        i3 += l7e.c(qdeVar.i(i4));
                    }
                    l7eVar.o(i3);
                    while (i2 < qdeVar.c) {
                        l7eVar.k(qdeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < qdeVar.c) {
                    l7eVar.j(i, qdeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                l7eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += l7e.c(((Integer) list.get(i6)).intValue());
                }
                l7eVar.o(i5);
                while (i2 < list.size()) {
                    l7eVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    l7eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            l7e l7eVar = (l7e) hxdVar.a;
            int i2 = 0;
            if (list instanceof qde) {
                qde qdeVar = (qde) list;
                if (z) {
                    l7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < qdeVar.c; i4++) {
                        qdeVar.i(i4);
                        i3 += 4;
                    }
                    l7eVar.o(i3);
                    while (i2 < qdeVar.c) {
                        l7eVar.g(qdeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < qdeVar.c) {
                    l7eVar.f(i, qdeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                l7eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                l7eVar.o(i5);
                while (i2 < list.size()) {
                    l7eVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    l7eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            l7e l7eVar = (l7e) hxdVar.a;
            if (!(list instanceof vhe)) {
                int i2 = 0;
                if (z) {
                    l7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    l7eVar.o(i3);
                    while (i2 < list.size()) {
                        l7eVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    l7eVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void u(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            l7e l7eVar = (l7e) hxdVar.a;
            if (!(list instanceof tae)) {
                int i2 = 0;
                if (z) {
                    l7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    l7eVar.o(i3);
                    while (i2 < list.size()) {
                        l7eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    l7eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void v(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            l7e l7eVar = (l7e) hxdVar.a;
            int i2 = 0;
            if (list instanceof qde) {
                qde qdeVar = (qde) list;
                if (z) {
                    l7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < qdeVar.c; i4++) {
                        i3 += l7e.c(qdeVar.i(i4));
                    }
                    l7eVar.o(i3);
                    while (i2 < qdeVar.c) {
                        l7eVar.k(qdeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < qdeVar.c) {
                    l7eVar.j(i, qdeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                l7eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += l7e.c(((Integer) list.get(i6)).intValue());
                }
                l7eVar.o(i5);
                while (i2 < list.size()) {
                    l7eVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    l7eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            l7e l7eVar = (l7e) hxdVar.a;
            if (!(list instanceof vhe)) {
                int i2 = 0;
                if (z) {
                    l7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += l7e.c(((Long) list.get(i4)).longValue());
                    }
                    l7eVar.o(i3);
                    while (i2 < list.size()) {
                        l7eVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    l7eVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }

    public static void x(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            l7e l7eVar = (l7e) hxdVar.a;
            int i2 = 0;
            if (list instanceof qde) {
                qde qdeVar = (qde) list;
                if (z) {
                    l7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < qdeVar.c; i4++) {
                        qdeVar.i(i4);
                        i3 += 4;
                    }
                    l7eVar.o(i3);
                    while (i2 < qdeVar.c) {
                        l7eVar.g(qdeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < qdeVar.c) {
                    l7eVar.f(i, qdeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                l7eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                l7eVar.o(i5);
                while (i2 < list.size()) {
                    l7eVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    l7eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            l7e l7eVar = (l7e) hxdVar.a;
            if (!(list instanceof vhe)) {
                int i2 = 0;
                if (z) {
                    l7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    l7eVar.o(i3);
                    while (i2 < list.size()) {
                        l7eVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    l7eVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            rkc.c();
        }
    }
}
