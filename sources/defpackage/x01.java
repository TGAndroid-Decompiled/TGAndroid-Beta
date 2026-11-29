package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
public final class x01 {
    public static final long[] Q = {300000, 1000000, 3300000};
    public final boolean F;
    public HashMap I;
    public r01 L;
    public boolean M;
    public int N;
    public l01 O;
    public final m01 a;
    public int b;
    public long e;
    public boolean h;
    public int i;
    public long j;
    public long k;
    public l01 l;
    public l01 m;
    public l01 n;
    public long o;
    public boolean q;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public long w;
    public byte c = 0;
    public final TreeMap d = new TreeMap();
    public long f = -1;
    public long g = -1;
    public long p = -1;
    public float r = 1.0f;
    public int x = -1;
    public boolean y = false;
    public final p64[] z = new p64[2];
    public final boolean[] A = new boolean[2];
    public final long[][] B = (long[][]) Array.newInstance(Long.TYPE, 3, 10);
    public final int[] C = new int[3];
    public final int[] D = new int[3];
    public byte E = 2;
    public final ArrayDeque G = new ArrayDeque();
    public final ArrayList H = new ArrayList();
    public final HashMap J = new HashMap();
    public final HashMap K = new HashMap();
    public final ArrayList P = new ArrayList();

    public x01(m01 m01Var, boolean z) {
        this.a = m01Var;
        this.F = z;
    }

    public static void d(l01 l01Var) {
        if (l01Var != null) {
            l01Var.cancel();
        }
    }

    public static long m(long j) {
        long j2 = j / 1000;
        if (j - (1000 * j2) != 0 && (((j ^ 1000) >> 63) | 1) < 0) {
            j2--;
        }
        return j2 * 1000;
    }

    public final void A(long j, long j2, boolean z) {
        if (z && this.v == 0) {
            double d = j2 - j;
            k().d.b(Math.exp((-Math.pow(d / 1000.0d, 2.0d)) / 2.0d) * 1.4142135623730951d, Math.max(d, 5.0d));
        }
    }

    public final void B() {
        d(this.n);
        this.n = this.a.j(new g01(this, (byte) 4), 100L);
    }

    public final void C() {
        if (this.c == 4) {
            return;
        }
        this.a.c("stop");
        this.c = (byte) 4;
        this.b++;
        e(true);
        d(this.l);
        d(this.m);
        d(this.n);
        d(this.O);
        this.O = null;
        this.n = null;
        this.m = null;
        this.l = null;
        this.G.clear();
        this.L = null;
        int i = 0;
        this.M = false;
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            f((s01) obj);
        }
        arrayList.clear();
    }

    public final long D() {
        int i;
        ArrayDeque arrayDeque = this.G;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        if (this.L == null) {
            i = this.N;
        } else {
            i = 0;
        }
        return (arrayDeque.size() * 1000) - i;
    }

    public final void E() {
        long j;
        long j2;
        int i = (this.k > 0L ? 1 : (this.k == 0L ? 0 : -1));
        m01 m01Var = this.a;
        if (i > 0 && this.p >= 0) {
            j = ((m01Var.h() - this.k) + this.j) - this.p;
        } else {
            j = -1;
        }
        float f = 1.0f;
        if (!this.F && this.c == 2 && this.q && !this.h && this.g < 0 && j >= 0 && this.f - this.p > 1000) {
            long min = j - (Math.min(this.i * 1000, 1000L) + 3000);
            if (this.r > 1.0f) {
                j2 = 100;
            } else {
                j2 = 500;
            }
            if (min > j2) {
                if (m01Var.h() - this.k > 10000) {
                    if (!this.s) {
                        this.s = true;
                        m01Var.e(new d01(this, this.b, (byte) 0));
                    }
                    f = this.r;
                } else {
                    f = 1.05f;
                }
            }
        }
        if (f != this.r) {
            this.r = f;
            m01Var.c("playback rate " + f + ", latency " + j + " ms, target " + (Math.min(this.i * 1000, 1000L) + 3000) + " ms");
            m01Var.a(f);
        }
    }

    public final int a(p64 p64Var, long j, long j2, int i, int i2, long j3) {
        double max;
        double b = p64Var.b();
        if (j - Math.max(j2, this.w) > Math.max(b, 500.0d)) {
            double c = c();
            double a = p64Var.a();
            double d = b / 1000.0d;
            double s = ((s(i) * 1.0d) / a) + d;
            if (s > c) {
                int i3 = i - 1;
                double d2 = Double.POSITIVE_INFINITY;
                int i4 = i;
                while (true) {
                    if (i3 >= i2) {
                        double d3 = d;
                        d2 = ((s(i3) * 1.0d) / a) + d3;
                        if (d2 < Math.min(c, d3 + 1.0d)) {
                            break;
                        }
                        i4 = i3;
                        i3--;
                        d = d3;
                    } else {
                        i3 = i4;
                        break;
                    }
                }
                if (i3 != i && d2 < s && d2 <= 10.0d) {
                    double s2 = s(i3);
                    if (p64Var.a() * 0.7d > s2) {
                        this.z[this.y ? 1 : 0] = new p64(s2);
                        this.A[this.y ? 1 : 0] = true;
                    }
                    this.a.c("abandon " + j3 + " q" + i + " -> q" + i3 + ", loading " + ((long) max) + " ms, buffer " + String.format("%.2f", Double.valueOf(c)) + " s");
                    return i3;
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    public final long b() {
        long max;
        long j = this.g;
        if (j >= 0) {
            max = m(j);
        } else {
            max = Math.max(this.f, 0L);
        }
        while (true) {
            n01 n01Var = (n01) this.d.get(Long.valueOf(max));
            if (n01Var == null || !n01Var.a()) {
                break;
            }
            max += 1000;
        }
        if (this.g < 0 && this.f < 0) {
            return 0L;
        }
        return max;
    }

    public final double c() {
        long max;
        if (this.g < 0) {
            long j = this.f;
            if (j >= 0) {
                if (this.F) {
                    max = t();
                } else {
                    long j2 = this.p;
                    if (j2 >= 0) {
                        j = j2;
                    }
                    max = Math.max(0L, b() - j);
                }
                return max / 1000.0d;
            }
            return 0.0d;
        }
        return 0.0d;
    }

    public final void e(boolean z) {
        Iterator it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            n01 n01Var = (n01) ((Map.Entry) it.next()).getValue();
            l01 l01Var = n01Var.c;
            if (l01Var != null) {
                l01Var.cancel();
                n01Var.c = null;
                n01Var.e++;
                this.v--;
            }
            d(n01Var.d);
            n01Var.d = null;
            for (v01 v01Var : n01Var.k.values()) {
                g(v01Var);
            }
            if (z || !n01Var.a()) {
                it.remove();
            }
        }
        this.e = b();
    }

    public final void f(s01 s01Var) {
        l01 l01Var = s01Var.e;
        if (l01Var != null) {
            l01Var.cancel();
            s01Var.e = null;
            this.v--;
        }
        s01Var.g++;
        d(s01Var.f);
        s01Var.f = null;
    }

    public final void g(v01 v01Var) {
        l01 l01Var = v01Var.d;
        if (l01Var != null) {
            l01Var.cancel();
            v01Var.d = null;
            this.v--;
        }
        v01Var.f++;
        d(v01Var.e);
        v01Var.e = null;
    }

    public final int[] h() {
        long j;
        int i;
        int i2;
        double d;
        int[] iArr;
        int i3;
        int i4;
        double d2;
        int intValue;
        long j2;
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            iArr2[i6] = ((u01) arrayList.get(i6)).b;
        }
        p64 p64Var = this.z[this.y ? 1 : 0];
        if (o(p64Var) && size != 0) {
            Integer[] numArr = new Integer[size];
            for (int i7 = 0; i7 < size; i7++) {
                numArr[i7] = Integer.valueOf(i7);
            }
            Arrays.sort(numArr, new j01(this, (byte) 0));
            double a = p64Var.a();
            double b = p64Var.b() / 1000.0d;
            if (this.g < 0 && this.f >= 0) {
                j = t();
            } else {
                j = 0;
            }
            double d3 = j / 1000.0d;
            int i8 = 0;
            while (true) {
                HashMap hashMap = this.J;
                if (i8 < 2) {
                    if (i8 == 0) {
                        d = d3;
                    } else {
                        d = d3 + 1.0d;
                    }
                    int[] iArr3 = (int[]) iArr2.clone();
                    while (true) {
                        iArr = iArr2;
                        int i9 = i5;
                        i3 = i9;
                        i4 = i8;
                        long j3 = 100000;
                        while (i9 < iArr3.length) {
                            long s = s(iArr3[i9]) + j3;
                            Integer num = (Integer) hashMap.get(((u01) arrayList.get(i9)).a);
                            if (num != null) {
                                j2 = s;
                                if (iArr3[i9] > num.intValue()) {
                                    i3 = 1;
                                }
                            } else {
                                j2 = s;
                            }
                            i9++;
                            j3 = j2;
                        }
                        if (i3 != 0) {
                            d2 = 0.7d;
                        } else {
                            d2 = 0.95d;
                        }
                        double d4 = j3;
                        if (d4 <= d2 * a && ((d4 * 1.0d) / a) + b <= d) {
                            return iArr3;
                        }
                        for (int i10 = i3; i10 < size; i10++) {
                            intValue = numArr[i10].intValue();
                            int i11 = iArr3[intValue];
                            ((u01) arrayList.get(intValue)).getClass();
                            if (i11 > 0) {
                                break;
                            }
                        }
                        iArr3[intValue] = iArr3[intValue] - 1;
                        i5 = i3;
                        i8 = i4;
                        iArr2 = iArr;
                    }
                } else {
                    int[] iArr4 = iArr2;
                    int i12 = i5;
                    int[] iArr5 = new int[size];
                    long j4 = 0;
                    long j5 = 0;
                    while (i5 < size) {
                        u01 u01Var = (u01) arrayList.get(i5);
                        u01Var.getClass();
                        iArr5[i5] = i12;
                        int i13 = i12;
                        j4 += s(i13);
                        Integer num2 = (Integer) hashMap.get(u01Var.a);
                        if (num2 != null) {
                            i2 = num2.intValue();
                        } else {
                            i2 = u01Var.b;
                        }
                        j5 = s(i2) + j5;
                        i5++;
                        i12 = i13;
                    }
                    int i14 = i12;
                    if (j4 < j5) {
                        return iArr5;
                    }
                    for (int i15 = i14; i15 < size; i15++) {
                        Integer num3 = (Integer) hashMap.get(((u01) arrayList.get(i15)).a);
                        if (num3 != null) {
                            i = num3.intValue();
                        } else {
                            i = ((u01) arrayList.get(i15)).b;
                        }
                        iArr4[i15] = i;
                    }
                    return iArr4;
                }
                i8 = i4 + 1;
                i5 = i3;
                iArr2 = iArr;
            }
        } else {
            return iArr2;
        }
    }

    public final void i(n01 n01Var, long j) {
        boolean a = n01Var.a();
        LinkedHashMap linkedHashMap = n01Var.k;
        if (!a) {
            return;
        }
        if (linkedHashMap.isEmpty() && n01Var.j == 0) {
            this.w = j;
            j();
            w();
            return;
        }
        p64 k = k();
        long j2 = n01Var.f;
        boolean z = n01Var.g;
        for (v01 v01Var : linkedHashMap.values()) {
            long j3 = v01Var.g;
            if (j3 < j2) {
                z = v01Var.h;
                j2 = j3;
            }
        }
        double max = j - Math.max(j2, this.w);
        if (z) {
            max -= k.b();
        }
        k.c(max, n01Var.l);
        this.w = j;
        j();
        w();
    }

    public final void j() {
        int i;
        boolean z = this.F;
        m01 m01Var = this.a;
        if (z) {
            long j = this.g;
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            TreeMap treeMap = this.d;
            if (i2 >= 0) {
                long m = m(j);
                n01 n01Var = (n01) treeMap.get(Long.valueOf(m));
                if (n01Var != null && n01Var.a()) {
                    this.N = (int) (this.g - m);
                    this.f = m;
                    this.g = -1L;
                } else {
                    return;
                }
            }
            if (this.f >= 0) {
                while (true) {
                    n01 n01Var2 = (n01) treeMap.get(Long.valueOf(this.f));
                    if (n01Var2 == null) {
                        break;
                    }
                    LinkedHashMap linkedHashMap = n01Var2.k;
                    if (!n01Var2.a()) {
                        break;
                    }
                    treeMap.remove(Long.valueOf(this.f));
                    this.f += 1000;
                    if (linkedHashMap.isEmpty()) {
                        i = n01Var2.j;
                    } else {
                        i = 1000;
                    }
                    t01 t01Var = new t01(n01Var2.a, 0, n01Var2.h, n01Var2.i, i);
                    for (v01 v01Var : linkedHashMap.values()) {
                        String str = v01Var.a;
                        t01Var.f.add(new w01(str, v01Var.b, v01Var.c, v01Var.i, v01Var.j));
                        Integer num = (Integer) this.K.put(str, Integer.valueOf(v01Var.c));
                        if (num == null || num.intValue() != v01Var.c) {
                            m01Var.c("video " + str + " quality " + num + " -> " + v01Var.c + " at " + n01Var2.a);
                        }
                    }
                    m01Var.b(t01Var);
                    this.G.addLast(t01Var);
                }
                u();
            }
        } else if (this.g >= 0) {
            long b = b();
            long j2 = this.g;
            if (b - j2 >= 2000) {
                this.g = -1L;
                this.h = false;
                m01Var.c("player starts at " + j2);
                this.u = true;
                m01Var.d(j2);
                this.f = m(j2);
                n();
            }
        } else {
            long j3 = this.f;
            if (j3 >= 0) {
                if (this.h) {
                    long j4 = this.p;
                    if (j4 >= 0) {
                        j3 = j4;
                    }
                    if (b() - j3 < 2000) {
                        return;
                    }
                    m01Var.c("resume buffer loaded ahead of " + j3);
                    this.h = false;
                    this.u = true;
                }
                n();
            }
        }
    }

    public final p64 k() {
        boolean z = this.y;
        p64[] p64VarArr = this.z;
        p64 p64Var = p64VarArr[z ? 1 : 0];
        if (p64Var == null) {
            p64 p64Var2 = new p64(500000.0d);
            p64VarArr[z ? 1 : 0] = p64Var2;
            return p64Var2;
        }
        return p64Var;
    }

    public final u01 l(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u01 u01Var = (u01) obj;
            if (u01Var.a.equals(str)) {
                return u01Var;
            }
        }
        return null;
    }

    public final void n() {
        while (true) {
            Long valueOf = Long.valueOf(this.f);
            TreeMap treeMap = this.d;
            n01 n01Var = (n01) treeMap.get(valueOf);
            if (n01Var != null && n01Var.h != null) {
                treeMap.remove(Long.valueOf(this.f));
                this.f += 1000;
                this.a.b(new t01(n01Var.a, n01Var.b, n01Var.h, n01Var.i, n01Var.j));
            } else {
                return;
            }
        }
    }

    public final boolean o(p64 p64Var) {
        if (p64Var != null) {
            if (p64Var.c.c >= 0.001d || this.A[this.y ? 1 : 0]) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void p(n01 n01Var) {
        boolean z;
        q01 q01Var;
        n01Var.d = null;
        m01 m01Var = this.a;
        n01Var.f = m01Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        n01Var.g = z;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = n01Var.e + 1;
        n01Var.e = i3;
        long j = n01Var.a;
        if (this.F) {
            q01Var = new q01(j, 0, 0);
        } else {
            q01Var = new q01(j, 1, n01Var.b);
        }
        n01Var.c = new rn0((byte) 12);
        wh i4 = m01Var.i(q01Var, new e01(this, i2, n01Var, i3, (byte) 0));
        if (n01Var.e == i3 && n01Var.c != null) {
            n01Var.c = i4;
        }
    }

    public final void q(s01 s01Var) {
        boolean z;
        s01Var.f = null;
        m01 m01Var = this.a;
        s01Var.h = m01Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        s01Var.i = z;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = s01Var.g + 1;
        s01Var.g = i3;
        s01Var.e = new rn0((byte) 12);
        wh i4 = m01Var.i(new q01(s01Var.a.a, s01Var.c, s01Var.d), new e01(this, i2, s01Var, i3, (byte) 1));
        if (s01Var.g == i3 && s01Var.e != null) {
            s01Var.e = i4;
        }
    }

    public final void r(final n01 n01Var, final v01 v01Var) {
        boolean z;
        v01Var.e = null;
        m01 m01Var = this.a;
        v01Var.g = m01Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        v01Var.h = z;
        this.v = i + 1;
        final int i2 = this.b;
        final int i3 = v01Var.f + 1;
        v01Var.f = i3;
        v01Var.d = new rn0((byte) 12);
        wh i4 = m01Var.i(new q01(n01Var.a, v01Var.b, v01Var.c), new p01() {
            @Override
            public final void b(o01 o01Var) {
                x01 x01Var = x01.this;
                x01Var.a.j(new i01(x01Var, i2, v01Var, i3, n01Var, o01Var), 0L);
            }
        });
        if (v01Var.f == i3 && v01Var.d != null) {
            v01Var.d = i4;
        }
    }

    public final long s(int i) {
        int i2 = this.C[i];
        if (i2 == 0) {
            return Q[i];
        }
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j += this.B[i][i3];
        }
        return j / i2;
    }

    public final long t() {
        long D = D();
        r01 r01Var = this.L;
        if (r01Var != null && this.M) {
            return Math.max(0L, (Math.max(1000 - r01Var.c, 0L) + r01Var.b) - this.a.h()) + D;
        }
        return D;
    }

    public final void u() {
        long j;
        r01 r01Var;
        r01 r01Var2;
        long j2;
        int i;
        if (this.c != 4) {
            d(this.O);
            this.O = null;
            m01 m01Var = this.a;
            long h = m01Var.h();
            boolean z = this.M;
            ArrayDeque arrayDeque = this.G;
            if (!z) {
                if (this.L == null) {
                    j2 = 1000;
                } else {
                    j2 = 2000;
                }
                if (!arrayDeque.isEmpty() && D() >= j2) {
                    if (this.L == null) {
                        i = this.N;
                    } else {
                        i = 0;
                    }
                    t01 t01Var = (t01) arrayDeque.pollFirst();
                    this.L = new r01(t01Var, h, i);
                    m01Var.g(t01Var.a, i, h);
                    j = h;
                    this.M = true;
                    if (!this.t) {
                        this.t = true;
                        B();
                    }
                } else {
                    return;
                }
            } else {
                j = h;
            }
            long j3 = this.L.b;
            if (j3 > j) {
                this.O = m01Var.j(new g01(this, (byte) 1), j3 - j);
                return;
            }
            long max = Math.max(1000 - r01Var.c, 0L) + j3;
            if (!arrayDeque.isEmpty()) {
                long min = Math.min(this.L.b + Math.max(r01Var2.d - r01Var2.c, 0), max);
                if (min < max && (arrayDeque.size() - 1) * 1000 < 1000) {
                    min = max;
                }
                long max2 = Math.max(min, j);
                if (max2 <= max) {
                    t01 t01Var2 = (t01) arrayDeque.pollFirst();
                    this.L = new r01(t01Var2, max2, 0);
                    m01Var.g(t01Var2.a, 0, max2);
                    this.O = m01Var.j(new g01(this, (byte) 2), max2 - j);
                    return;
                }
            }
            if (j >= max) {
                this.M = false;
                this.i++;
                m01Var.c("stall after " + this.L.a + ", buffered to " + this.f);
                u();
                return;
            }
            this.O = m01Var.j(new g01(this, (byte) 3), max - j);
        }
    }

    public final void v(n01 n01Var, HashMap hashMap) {
        if (hashMap != null) {
            ArrayList arrayList = this.H;
            if (!arrayList.isEmpty()) {
                int[] h = h();
                for (int i = 0; i < arrayList.size(); i++) {
                    String str = ((u01) arrayList.get(i)).a;
                    Integer num = (Integer) hashMap.get(str);
                    LinkedHashMap linkedHashMap = n01Var.k;
                    v01 v01Var = (v01) linkedHashMap.get(str);
                    if (num == null) {
                        if (v01Var != null) {
                            g(v01Var);
                            linkedHashMap.remove(str);
                        }
                    } else if (v01Var == null) {
                        v01 v01Var2 = new v01(str, num.intValue(), h[i]);
                        linkedHashMap.put(str, v01Var2);
                        r(n01Var, v01Var2);
                    } else if (v01Var.b != num.intValue()) {
                        g(v01Var);
                        v01Var.b = num.intValue();
                        v01Var.i = null;
                        r(n01Var, v01Var);
                    }
                }
            }
        }
    }

    public final void w() {
        m01 m01Var;
        long j;
        long j2;
        long j3;
        int i;
        double d;
        double d2;
        int i2;
        int i3 = 2;
        if (this.c == 2) {
            d(this.l);
            this.l = null;
            while (true) {
                TreeMap treeMap = this.d;
                int i4 = 0;
                for (n01 n01Var : treeMap.values()) {
                    if (!n01Var.a()) {
                        i4++;
                    }
                }
                if (i4 < i3) {
                    m01 m01Var2 = this.a;
                    boolean z = this.F;
                    if (z && this.g < 0 && this.f >= 0) {
                        j3 = (this.e - this.f) + t();
                        m01Var = m01Var2;
                        j = 1000;
                    } else {
                        long j4 = this.e;
                        if (z) {
                            j2 = this.g;
                            if (j2 >= 0) {
                                m01Var = m01Var2;
                                j = 1000;
                            } else {
                                long h = m01Var2.h();
                                r01 r01Var = this.L;
                                if (r01Var != null && this.M) {
                                    j = 1000;
                                    long j5 = r01Var.b;
                                    if (j5 <= h) {
                                        long j6 = r01Var.a;
                                        m01Var = m01Var2;
                                        long j7 = r01Var.c;
                                        j2 = Math.min(h - j5, 1000 - j7) + j6 + j7;
                                    } else {
                                        m01Var = m01Var2;
                                    }
                                } else {
                                    m01Var = m01Var2;
                                    j = 1000;
                                }
                                ArrayDeque arrayDeque = this.G;
                                if (!arrayDeque.isEmpty()) {
                                    j2 = ((t01) arrayDeque.peekFirst()).a;
                                } else {
                                    j2 = Math.max(this.f, 0L);
                                }
                            }
                        } else {
                            m01Var = m01Var2;
                            j = 1000;
                            j2 = this.g;
                            if (j2 < 0) {
                                j2 = this.p;
                                if (j2 < 0) {
                                    j2 = Math.max(this.f, 0L);
                                }
                            }
                        }
                        j3 = j4 - j2;
                    }
                    if (j3 < 30000) {
                        long h2 = (m01Var.h() - this.k) + this.j;
                        long j8 = this.e;
                        long j9 = j8 + j;
                        if (j9 > h2) {
                            this.l = m01Var.j(new g01(this, (byte) 5), j9 - h2);
                            return;
                        }
                        m01 m01Var3 = m01Var;
                        n01 n01Var2 = new n01(j8);
                        treeMap.put(Long.valueOf(n01Var2.a), n01Var2);
                        this.e += j;
                        if (z) {
                            i2 = 0;
                        } else {
                            p64 p64Var = this.z[this.y ? 1 : 0];
                            if (!o(p64Var)) {
                                i = this.E;
                            } else {
                                double a = p64Var.a();
                                double b = p64Var.b() / 1000.0d;
                                double c = c();
                                int i5 = 0;
                                while (true) {
                                    i = 1;
                                    if (i5 < 2) {
                                        double d3 = 1.0d;
                                        if (i5 == 0) {
                                            d = c;
                                        } else {
                                            d = c + 1.0d;
                                        }
                                        int i6 = this.E;
                                        while (i6 >= 1) {
                                            double d4 = d3;
                                            long s = s(i6);
                                            int i7 = this.x;
                                            if (i7 >= 0 && i6 > i7) {
                                                d2 = 0.7d;
                                            } else {
                                                d2 = 0.95d;
                                            }
                                            double d5 = s;
                                            if (d5 <= d2 * a && ((d5 * d4) / a) + b <= d) {
                                                i = i6;
                                                break;
                                            } else {
                                                i6--;
                                                d3 = d4;
                                            }
                                        }
                                        i5++;
                                    } else {
                                        int i8 = this.x;
                                        int i9 = this.E;
                                        if (i8 >= 0) {
                                            i9 = Math.min(i8, i9);
                                        }
                                        if (s(1) >= s(i9)) {
                                            i = i9;
                                        }
                                    }
                                }
                            }
                            i2 = i;
                        }
                        n01Var2.b = i2;
                        m01Var3.h();
                        p(n01Var2);
                        if (z) {
                            v(n01Var2, this.I);
                        }
                        i3 = 2;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void x(int i, int i2) {
        long[] jArr = this.B[i];
        int[] iArr = this.D;
        int i3 = iArr[i];
        jArr[i3] = ((i2 << 3) * 1000) / 1000;
        iArr[i] = (i3 + 1) % 10;
        int[] iArr2 = this.C;
        iArr2[i] = Math.min(iArr2[i] + 1, 10);
    }

    public final void y() {
        this.c = (byte) 1;
        this.a.e(new d01(this, this.b, (byte) 1));
    }

    public final void z(long j) {
        e(false);
        d(this.l);
        this.l = null;
        if (j <= 0) {
            y();
            return;
        }
        this.j = j;
        m01 m01Var = this.a;
        this.k = m01Var.h();
        long min = Math.min(Math.max(j - 30000, j - (Math.min(this.i * 1000, 1000L) + 3000)), j - 1000);
        if (this.f < 0) {
            this.g = min;
            this.e = m(min);
        } else {
            long m = m(min);
            long b = b();
            if (m > b) {
                e(true);
                ArrayList arrayList = this.P;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    f((s01) obj);
                }
                arrayList.clear();
                this.h = false;
                this.f = m;
                this.e = m;
            } else {
                this.e = b;
            }
        }
        StringBuilder o = um8.o(j, "listener resync at server time ", ", fetching from ");
        o.append(this.e);
        m01Var.c(o.toString());
        w();
    }
}
