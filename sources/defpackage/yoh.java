package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class yoh {
    public static final ntf a;

    static {
        tnh tnhVar = tnh.c;
        a = new Object();
    }

    public static void a(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            o9h o9hVar = (o9h) w6bVar.b;
            int i2 = 0;
            if (list instanceof tfh) {
                tfh tfhVar = (tfh) list;
                if (z) {
                    o9hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < tfhVar.c; i4++) {
                        int g = tfhVar.g(i4);
                        i3 += o9h.b((g << 1) ^ (g >> 31));
                    }
                    o9hVar.o(i3);
                    while (i2 < tfhVar.c) {
                        int g2 = tfhVar.g(i2);
                        o9hVar.o((g2 << 1) ^ (g2 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < tfhVar.c) {
                    int g3 = tfhVar.g(i2);
                    o9hVar.n(i, (g3 << 1) ^ (g3 >> 31));
                    i2++;
                }
            } else if (z) {
                o9hVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    int intValue = ((Integer) list.get(i6)).intValue();
                    i5 += o9h.b((intValue << 1) ^ (intValue >> 31));
                }
                o9hVar.o(i5);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    o9hVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    o9hVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            o9h o9hVar = (o9h) w6bVar.b;
            if (!(list instanceof xjh)) {
                int i2 = 0;
                if (z) {
                    o9hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += o9h.c((longValue << 1) ^ (longValue >> 63));
                    }
                    o9hVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        o9hVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    o9hVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void c(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            o9h o9hVar = (o9h) w6bVar.b;
            int i2 = 0;
            if (list instanceof tfh) {
                tfh tfhVar = (tfh) list;
                if (z) {
                    o9hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < tfhVar.c; i4++) {
                        i3 += o9h.b(tfhVar.g(i4));
                    }
                    o9hVar.o(i3);
                    while (i2 < tfhVar.c) {
                        o9hVar.o(tfhVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < tfhVar.c) {
                    o9hVar.n(i, tfhVar.g(i2));
                    i2++;
                }
            } else if (z) {
                o9hVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += o9h.b(((Integer) list.get(i6)).intValue());
                }
                o9hVar.o(i5);
                while (i2 < list.size()) {
                    o9hVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    o9hVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            o9h o9hVar = (o9h) w6bVar.b;
            if (!(list instanceof xjh)) {
                int i2 = 0;
                if (z) {
                    o9hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += o9h.c(((Long) list.get(i4)).longValue());
                    }
                    o9hVar.o(i3);
                    while (i2 < list.size()) {
                        o9hVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    o9hVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            v8f.e();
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
        if (list instanceof tfh) {
            tfh tfhVar = (tfh) list;
            int i2 = 0;
            while (i < size) {
                i2 += o9h.c(tfhVar.g(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += o9h.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (o9h.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (o9h.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof tfh) {
            tfh tfhVar = (tfh) list;
            int i2 = 0;
            while (i < size) {
                i2 += o9h.c(tfhVar.g(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += o9h.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof xjh) {
            xjh xjhVar = (xjh) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += o9h.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof tfh) {
            tfh tfhVar = (tfh) list;
            int i2 = 0;
            while (i < size) {
                int g = tfhVar.g(i);
                i2 += o9h.b((g << 1) ^ (g >> 31));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i3 += o9h.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i3;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof xjh) {
            xjh xjhVar = (xjh) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += o9h.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof tfh) {
            tfh tfhVar = (tfh) list;
            int i2 = 0;
            while (i < size) {
                i2 += o9h.b(tfhVar.g(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += o9h.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof xjh) {
            xjh xjhVar = (xjh) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += o9h.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        ofh ofhVar = (ofh) obj;
        rrh rrhVar = ofhVar.zzc;
        rrh rrhVar2 = ((ofh) obj2).zzc;
        rrh rrhVar3 = rrh.f;
        if (!rrhVar3.equals(rrhVar2)) {
            if (rrhVar3.equals(rrhVar)) {
                int i = rrhVar.a + rrhVar2.a;
                int[] copyOf = Arrays.copyOf(rrhVar.b, i);
                System.arraycopy(rrhVar2.b, 0, copyOf, rrhVar.a, rrhVar2.a);
                Object[] copyOf2 = Arrays.copyOf(rrhVar.c, i);
                System.arraycopy(rrhVar2.c, 0, copyOf2, rrhVar.a, rrhVar2.a);
                rrhVar = new rrh(i, copyOf, copyOf2, true);
            } else {
                rrhVar.getClass();
                if (!rrhVar2.equals(rrhVar3)) {
                    if (rrhVar.e) {
                        int i2 = rrhVar.a + rrhVar2.a;
                        rrhVar.e(i2);
                        System.arraycopy(rrhVar2.b, 0, rrhVar.b, rrhVar.a, rrhVar2.a);
                        System.arraycopy(rrhVar2.c, 0, rrhVar.c, rrhVar.a, rrhVar2.a);
                        rrhVar.a = i2;
                    } else {
                        scg.a();
                        return;
                    }
                }
            }
        }
        ofhVar.zzc = rrhVar;
    }

    public static void p(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            o9h o9hVar = (o9h) w6bVar.b;
            int i2 = o9hVar.c;
            byte[] bArr = o9hVar.b;
            if (!(list instanceof g6h)) {
                int i3 = 0;
                if (z) {
                    o9hVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    o9hVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = o9hVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            o9hVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new el2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    o9hVar.o(i << 3);
                    int i8 = o9hVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        o9hVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new el2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            v8f.e();
        }
    }

    public static void q(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            o9h o9hVar = (o9h) w6bVar.b;
            if (!(list instanceof lah)) {
                int i2 = 0;
                if (z) {
                    o9hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    o9hVar.o(i3);
                    while (i2 < list.size()) {
                        o9hVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    o9hVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void r(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            o9h o9hVar = (o9h) w6bVar.b;
            int i2 = 0;
            if (list instanceof tfh) {
                tfh tfhVar = (tfh) list;
                if (z) {
                    o9hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < tfhVar.c; i4++) {
                        i3 += o9h.c(tfhVar.g(i4));
                    }
                    o9hVar.o(i3);
                    while (i2 < tfhVar.c) {
                        o9hVar.k(tfhVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < tfhVar.c) {
                    o9hVar.j(i, tfhVar.g(i2));
                    i2++;
                }
            } else if (z) {
                o9hVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += o9h.c(((Integer) list.get(i6)).intValue());
                }
                o9hVar.o(i5);
                while (i2 < list.size()) {
                    o9hVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    o9hVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            o9h o9hVar = (o9h) w6bVar.b;
            int i2 = 0;
            if (list instanceof tfh) {
                tfh tfhVar = (tfh) list;
                if (z) {
                    o9hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < tfhVar.c; i4++) {
                        tfhVar.g(i4);
                        i3 += 4;
                    }
                    o9hVar.o(i3);
                    while (i2 < tfhVar.c) {
                        o9hVar.g(tfhVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < tfhVar.c) {
                    o9hVar.f(i, tfhVar.g(i2));
                    i2++;
                }
            } else if (z) {
                o9hVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                o9hVar.o(i5);
                while (i2 < list.size()) {
                    o9hVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    o9hVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            o9h o9hVar = (o9h) w6bVar.b;
            if (!(list instanceof xjh)) {
                int i2 = 0;
                if (z) {
                    o9hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    o9hVar.o(i3);
                    while (i2 < list.size()) {
                        o9hVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    o9hVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void u(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            o9h o9hVar = (o9h) w6bVar.b;
            if (!(list instanceof wch)) {
                int i2 = 0;
                if (z) {
                    o9hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    o9hVar.o(i3);
                    while (i2 < list.size()) {
                        o9hVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    o9hVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void v(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            o9h o9hVar = (o9h) w6bVar.b;
            int i2 = 0;
            if (list instanceof tfh) {
                tfh tfhVar = (tfh) list;
                if (z) {
                    o9hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < tfhVar.c; i4++) {
                        i3 += o9h.c(tfhVar.g(i4));
                    }
                    o9hVar.o(i3);
                    while (i2 < tfhVar.c) {
                        o9hVar.k(tfhVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < tfhVar.c) {
                    o9hVar.j(i, tfhVar.g(i2));
                    i2++;
                }
            } else if (z) {
                o9hVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += o9h.c(((Integer) list.get(i6)).intValue());
                }
                o9hVar.o(i5);
                while (i2 < list.size()) {
                    o9hVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    o9hVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            o9h o9hVar = (o9h) w6bVar.b;
            if (!(list instanceof xjh)) {
                int i2 = 0;
                if (z) {
                    o9hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += o9h.c(((Long) list.get(i4)).longValue());
                    }
                    o9hVar.o(i3);
                    while (i2 < list.size()) {
                        o9hVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    o9hVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }

    public static void x(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            o9h o9hVar = (o9h) w6bVar.b;
            int i2 = 0;
            if (list instanceof tfh) {
                tfh tfhVar = (tfh) list;
                if (z) {
                    o9hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < tfhVar.c; i4++) {
                        tfhVar.g(i4);
                        i3 += 4;
                    }
                    o9hVar.o(i3);
                    while (i2 < tfhVar.c) {
                        o9hVar.g(tfhVar.g(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < tfhVar.c) {
                    o9hVar.f(i, tfhVar.g(i2));
                    i2++;
                }
            } else if (z) {
                o9hVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                o9hVar.o(i5);
                while (i2 < list.size()) {
                    o9hVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    o9hVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, w6b w6bVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            o9h o9hVar = (o9h) w6bVar.b;
            if (!(list instanceof xjh)) {
                int i2 = 0;
                if (z) {
                    o9hVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    o9hVar.o(i3);
                    while (i2 < list.size()) {
                        o9hVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    o9hVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            v8f.e();
        }
    }
}
