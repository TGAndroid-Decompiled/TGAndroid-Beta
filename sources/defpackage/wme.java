package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class wme {
    public static final ihd a;

    static {
        qle qleVar = qle.c;
        a = new Object();
    }

    public static void a(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k7e k7eVar = (k7e) gxdVar.a;
            int i2 = 0;
            if (list instanceof pde) {
                pde pdeVar = (pde) list;
                if (z) {
                    k7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < pdeVar.c; i4++) {
                        int i5 = pdeVar.i(i4);
                        i3 += k7e.b((i5 << 1) ^ (i5 >> 31));
                    }
                    k7eVar.o(i3);
                    while (i2 < pdeVar.c) {
                        int i6 = pdeVar.i(i2);
                        k7eVar.o((i6 << 1) ^ (i6 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < pdeVar.c) {
                    int i7 = pdeVar.i(i2);
                    k7eVar.n(i, (i7 << 1) ^ (i7 >> 31));
                    i2++;
                }
            } else if (z) {
                k7eVar.m(i, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += k7e.b((intValue << 1) ^ (intValue >> 31));
                }
                k7eVar.o(i8);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    k7eVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    k7eVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k7e k7eVar = (k7e) gxdVar.a;
            if (!(list instanceof uhe)) {
                int i2 = 0;
                if (z) {
                    k7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += k7e.c((longValue << 1) ^ (longValue >> 63));
                    }
                    k7eVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        k7eVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    k7eVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void c(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k7e k7eVar = (k7e) gxdVar.a;
            int i2 = 0;
            if (list instanceof pde) {
                pde pdeVar = (pde) list;
                if (z) {
                    k7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < pdeVar.c; i4++) {
                        i3 += k7e.b(pdeVar.i(i4));
                    }
                    k7eVar.o(i3);
                    while (i2 < pdeVar.c) {
                        k7eVar.o(pdeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < pdeVar.c) {
                    k7eVar.n(i, pdeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                k7eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += k7e.b(((Integer) list.get(i6)).intValue());
                }
                k7eVar.o(i5);
                while (i2 < list.size()) {
                    k7eVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    k7eVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k7e k7eVar = (k7e) gxdVar.a;
            if (!(list instanceof uhe)) {
                int i2 = 0;
                if (z) {
                    k7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += k7e.c(((Long) list.get(i4)).longValue());
                    }
                    k7eVar.o(i3);
                    while (i2 < list.size()) {
                        k7eVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    k7eVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            qkc.c();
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
        if (list instanceof pde) {
            pde pdeVar = (pde) list;
            int i2 = 0;
            while (i < size) {
                i2 += k7e.c(pdeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += k7e.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (k7e.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (k7e.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof pde) {
            pde pdeVar = (pde) list;
            int i2 = 0;
            while (i < size) {
                i2 += k7e.c(pdeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += k7e.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof uhe) {
            uhe uheVar = (uhe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += k7e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof pde) {
            pde pdeVar = (pde) list;
            int i2 = 0;
            while (i < size) {
                int i3 = pdeVar.i(i);
                i2 += k7e.b((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += k7e.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof uhe) {
            uhe uheVar = (uhe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += k7e.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof pde) {
            pde pdeVar = (pde) list;
            int i2 = 0;
            while (i < size) {
                i2 += k7e.b(pdeVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += k7e.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof uhe) {
            uhe uheVar = (uhe) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += k7e.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        kde kdeVar = (kde) obj;
        ppe ppeVar = kdeVar.zzc;
        ppe ppeVar2 = ((kde) obj2).zzc;
        ppe ppeVar3 = ppe.f;
        if (!ppeVar3.equals(ppeVar2)) {
            if (ppeVar3.equals(ppeVar)) {
                int i = ppeVar.a + ppeVar2.a;
                int[] copyOf = Arrays.copyOf(ppeVar.b, i);
                System.arraycopy(ppeVar2.b, 0, copyOf, ppeVar.a, ppeVar2.a);
                Object[] copyOf2 = Arrays.copyOf(ppeVar.c, i);
                System.arraycopy(ppeVar2.c, 0, copyOf2, ppeVar.a, ppeVar2.a);
                ppeVar = new ppe(i, copyOf, copyOf2, true);
            } else {
                ppeVar.getClass();
                if (!ppeVar2.equals(ppeVar3)) {
                    if (ppeVar.e) {
                        int i2 = ppeVar.a + ppeVar2.a;
                        ppeVar.e(i2);
                        System.arraycopy(ppeVar2.b, 0, ppeVar.b, ppeVar.a, ppeVar2.a);
                        System.arraycopy(ppeVar2.c, 0, ppeVar.c, ppeVar.a, ppeVar2.a);
                        ppeVar.a = i2;
                    } else {
                        g7d.b();
                        return;
                    }
                }
            }
        }
        kdeVar.zzc = ppeVar;
    }

    public static void p(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k7e k7eVar = (k7e) gxdVar.a;
            int i2 = k7eVar.c;
            byte[] bArr = k7eVar.b;
            if (!(list instanceof b4e)) {
                int i3 = 0;
                if (z) {
                    k7eVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    k7eVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = k7eVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            k7eVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new nm2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    k7eVar.o(i << 3);
                    int i8 = k7eVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        k7eVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new nm2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            qkc.c();
        }
    }

    public static void q(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k7e k7eVar = (k7e) gxdVar.a;
            if (!(list instanceof h8e)) {
                int i2 = 0;
                if (z) {
                    k7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    k7eVar.o(i3);
                    while (i2 < list.size()) {
                        k7eVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    k7eVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void r(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k7e k7eVar = (k7e) gxdVar.a;
            int i2 = 0;
            if (list instanceof pde) {
                pde pdeVar = (pde) list;
                if (z) {
                    k7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < pdeVar.c; i4++) {
                        i3 += k7e.c(pdeVar.i(i4));
                    }
                    k7eVar.o(i3);
                    while (i2 < pdeVar.c) {
                        k7eVar.k(pdeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < pdeVar.c) {
                    k7eVar.j(i, pdeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                k7eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += k7e.c(((Integer) list.get(i6)).intValue());
                }
                k7eVar.o(i5);
                while (i2 < list.size()) {
                    k7eVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    k7eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k7e k7eVar = (k7e) gxdVar.a;
            int i2 = 0;
            if (list instanceof pde) {
                pde pdeVar = (pde) list;
                if (z) {
                    k7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < pdeVar.c; i4++) {
                        pdeVar.i(i4);
                        i3 += 4;
                    }
                    k7eVar.o(i3);
                    while (i2 < pdeVar.c) {
                        k7eVar.g(pdeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < pdeVar.c) {
                    k7eVar.f(i, pdeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                k7eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                k7eVar.o(i5);
                while (i2 < list.size()) {
                    k7eVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    k7eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k7e k7eVar = (k7e) gxdVar.a;
            if (!(list instanceof uhe)) {
                int i2 = 0;
                if (z) {
                    k7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    k7eVar.o(i3);
                    while (i2 < list.size()) {
                        k7eVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    k7eVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void u(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k7e k7eVar = (k7e) gxdVar.a;
            if (!(list instanceof sae)) {
                int i2 = 0;
                if (z) {
                    k7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    k7eVar.o(i3);
                    while (i2 < list.size()) {
                        k7eVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    k7eVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void v(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k7e k7eVar = (k7e) gxdVar.a;
            int i2 = 0;
            if (list instanceof pde) {
                pde pdeVar = (pde) list;
                if (z) {
                    k7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < pdeVar.c; i4++) {
                        i3 += k7e.c(pdeVar.i(i4));
                    }
                    k7eVar.o(i3);
                    while (i2 < pdeVar.c) {
                        k7eVar.k(pdeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < pdeVar.c) {
                    k7eVar.j(i, pdeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                k7eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += k7e.c(((Integer) list.get(i6)).intValue());
                }
                k7eVar.o(i5);
                while (i2 < list.size()) {
                    k7eVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    k7eVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k7e k7eVar = (k7e) gxdVar.a;
            if (!(list instanceof uhe)) {
                int i2 = 0;
                if (z) {
                    k7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += k7e.c(((Long) list.get(i4)).longValue());
                    }
                    k7eVar.o(i3);
                    while (i2 < list.size()) {
                        k7eVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    k7eVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }

    public static void x(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k7e k7eVar = (k7e) gxdVar.a;
            int i2 = 0;
            if (list instanceof pde) {
                pde pdeVar = (pde) list;
                if (z) {
                    k7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < pdeVar.c; i4++) {
                        pdeVar.i(i4);
                        i3 += 4;
                    }
                    k7eVar.o(i3);
                    while (i2 < pdeVar.c) {
                        k7eVar.g(pdeVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < pdeVar.c) {
                    k7eVar.f(i, pdeVar.i(i2));
                    i2++;
                }
            } else if (z) {
                k7eVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                k7eVar.o(i5);
                while (i2 < list.size()) {
                    k7eVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    k7eVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            k7e k7eVar = (k7e) gxdVar.a;
            if (!(list instanceof uhe)) {
                int i2 = 0;
                if (z) {
                    k7eVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    k7eVar.o(i3);
                    while (i2 < list.size()) {
                        k7eVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    k7eVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            qkc.c();
        }
    }
}
