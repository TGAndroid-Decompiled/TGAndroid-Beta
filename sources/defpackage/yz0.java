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
public final class yz0 {
    public static final long[] Q = {300000, 1000000, 3300000};
    public final boolean F;
    public HashMap I;
    public sz0 L;
    public boolean M;
    public int N;
    public mz0 O;
    public final nz0 a;
    public int b;
    public long e;
    public boolean h;
    public int i;
    public long j;
    public long k;
    public mz0 l;
    public mz0 m;
    public mz0 n;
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
    public final w54[] z = new w54[2];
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

    public yz0(nz0 nz0Var, boolean z) {
        this.a = nz0Var;
        this.F = z;
    }

    public static void d(mz0 mz0Var) {
        if (mz0Var != null) {
            mz0Var.cancel();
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
        this.n = this.a.j(new hz0(this, (byte) 4), 100L);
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
            f((tz0) obj);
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
        nz0 nz0Var = this.a;
        if (i > 0 && this.p >= 0) {
            j = ((nz0Var.h() - this.k) + this.j) - this.p;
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
                if (nz0Var.h() - this.k > 10000) {
                    if (!this.s) {
                        this.s = true;
                        nz0Var.e(new ez0(this, this.b, (byte) 0));
                    }
                    f = this.r;
                } else {
                    f = 1.05f;
                }
            }
        }
        if (f != this.r) {
            this.r = f;
            nz0Var.c("playback rate " + f + ", latency " + j + " ms, target " + (Math.min(this.i * 1000, 1000L) + 3000) + " ms");
            nz0Var.a(f);
        }
    }

    public final int a(w54 w54Var, long j, long j2, int i, int i2, long j3) {
        double max;
        double b = w54Var.b();
        if (j - Math.max(j2, this.w) > Math.max(b, 500.0d)) {
            double c = c();
            double a = w54Var.a();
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
                    if (w54Var.a() * 0.7d > s2) {
                        this.z[this.y ? 1 : 0] = new w54(s2);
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
            oz0 oz0Var = (oz0) this.d.get(Long.valueOf(max));
            if (oz0Var == null || !oz0Var.a()) {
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
            oz0 oz0Var = (oz0) ((Map.Entry) it.next()).getValue();
            mz0 mz0Var = oz0Var.c;
            if (mz0Var != null) {
                mz0Var.cancel();
                oz0Var.c = null;
                oz0Var.e++;
                this.v--;
            }
            d(oz0Var.d);
            oz0Var.d = null;
            for (wz0 wz0Var : oz0Var.k.values()) {
                g(wz0Var);
            }
            if (z || !oz0Var.a()) {
                it.remove();
            }
        }
        this.e = b();
    }

    public final void f(tz0 tz0Var) {
        mz0 mz0Var = tz0Var.e;
        if (mz0Var != null) {
            mz0Var.cancel();
            tz0Var.e = null;
            this.v--;
        }
        tz0Var.g++;
        d(tz0Var.f);
        tz0Var.f = null;
    }

    public final void g(wz0 wz0Var) {
        mz0 mz0Var = wz0Var.d;
        if (mz0Var != null) {
            mz0Var.cancel();
            wz0Var.d = null;
            this.v--;
        }
        wz0Var.f++;
        d(wz0Var.e);
        wz0Var.e = null;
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
            iArr2[i6] = ((vz0) arrayList.get(i6)).b;
        }
        w54 w54Var = this.z[this.y ? 1 : 0];
        if (o(w54Var) && size != 0) {
            Integer[] numArr = new Integer[size];
            for (int i7 = 0; i7 < size; i7++) {
                numArr[i7] = Integer.valueOf(i7);
            }
            Arrays.sort(numArr, new kz0(this, (byte) 0));
            double a = w54Var.a();
            double b = w54Var.b() / 1000.0d;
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
                            Integer num = (Integer) hashMap.get(((vz0) arrayList.get(i9)).a);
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
                            ((vz0) arrayList.get(intValue)).getClass();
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
                        vz0 vz0Var = (vz0) arrayList.get(i5);
                        vz0Var.getClass();
                        iArr5[i5] = i12;
                        int i13 = i12;
                        j4 += s(i13);
                        Integer num2 = (Integer) hashMap.get(vz0Var.a);
                        if (num2 != null) {
                            i2 = num2.intValue();
                        } else {
                            i2 = vz0Var.b;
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
                        Integer num3 = (Integer) hashMap.get(((vz0) arrayList.get(i15)).a);
                        if (num3 != null) {
                            i = num3.intValue();
                        } else {
                            i = ((vz0) arrayList.get(i15)).b;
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

    public final void i(oz0 oz0Var, long j) {
        boolean a = oz0Var.a();
        LinkedHashMap linkedHashMap = oz0Var.k;
        if (!a) {
            return;
        }
        if (linkedHashMap.isEmpty() && oz0Var.j == 0) {
            this.w = j;
            j();
            w();
            return;
        }
        w54 k = k();
        long j2 = oz0Var.f;
        boolean z = oz0Var.g;
        for (wz0 wz0Var : linkedHashMap.values()) {
            long j3 = wz0Var.g;
            if (j3 < j2) {
                z = wz0Var.h;
                j2 = j3;
            }
        }
        double max = j - Math.max(j2, this.w);
        if (z) {
            max -= k.b();
        }
        k.c(max, oz0Var.l);
        this.w = j;
        j();
        w();
    }

    public final void j() {
        int i;
        boolean z = this.F;
        nz0 nz0Var = this.a;
        if (z) {
            long j = this.g;
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            TreeMap treeMap = this.d;
            if (i2 >= 0) {
                long m = m(j);
                oz0 oz0Var = (oz0) treeMap.get(Long.valueOf(m));
                if (oz0Var != null && oz0Var.a()) {
                    this.N = (int) (this.g - m);
                    this.f = m;
                    this.g = -1L;
                } else {
                    return;
                }
            }
            if (this.f >= 0) {
                while (true) {
                    oz0 oz0Var2 = (oz0) treeMap.get(Long.valueOf(this.f));
                    if (oz0Var2 == null) {
                        break;
                    }
                    LinkedHashMap linkedHashMap = oz0Var2.k;
                    if (!oz0Var2.a()) {
                        break;
                    }
                    treeMap.remove(Long.valueOf(this.f));
                    this.f += 1000;
                    if (linkedHashMap.isEmpty()) {
                        i = oz0Var2.j;
                    } else {
                        i = 1000;
                    }
                    uz0 uz0Var = new uz0(oz0Var2.a, 0, oz0Var2.h, oz0Var2.i, i);
                    for (wz0 wz0Var : linkedHashMap.values()) {
                        String str = wz0Var.a;
                        uz0Var.f.add(new xz0(str, wz0Var.b, wz0Var.c, wz0Var.i, wz0Var.j));
                        Integer num = (Integer) this.K.put(str, Integer.valueOf(wz0Var.c));
                        if (num == null || num.intValue() != wz0Var.c) {
                            nz0Var.c("video " + str + " quality " + num + " -> " + wz0Var.c + " at " + oz0Var2.a);
                        }
                    }
                    nz0Var.b(uz0Var);
                    this.G.addLast(uz0Var);
                }
                u();
            }
        } else if (this.g >= 0) {
            long b = b();
            long j2 = this.g;
            if (b - j2 >= 2000) {
                this.g = -1L;
                this.h = false;
                nz0Var.c("player starts at " + j2);
                this.u = true;
                nz0Var.d(j2);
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
                    nz0Var.c("resume buffer loaded ahead of " + j3);
                    this.h = false;
                    this.u = true;
                }
                n();
            }
        }
    }

    public final w54 k() {
        boolean z = this.y;
        w54[] w54VarArr = this.z;
        w54 w54Var = w54VarArr[z ? 1 : 0];
        if (w54Var == null) {
            w54 w54Var2 = new w54(500000.0d);
            w54VarArr[z ? 1 : 0] = w54Var2;
            return w54Var2;
        }
        return w54Var;
    }

    public final vz0 l(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vz0 vz0Var = (vz0) obj;
            if (vz0Var.a.equals(str)) {
                return vz0Var;
            }
        }
        return null;
    }

    public final void n() {
        while (true) {
            Long valueOf = Long.valueOf(this.f);
            TreeMap treeMap = this.d;
            oz0 oz0Var = (oz0) treeMap.get(valueOf);
            if (oz0Var != null && oz0Var.h != null) {
                treeMap.remove(Long.valueOf(this.f));
                this.f += 1000;
                this.a.b(new uz0(oz0Var.a, oz0Var.b, oz0Var.h, oz0Var.i, oz0Var.j));
            } else {
                return;
            }
        }
    }

    public final boolean o(w54 w54Var) {
        if (w54Var != null) {
            if (w54Var.c.c >= 0.001d || this.A[this.y ? 1 : 0]) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void p(oz0 oz0Var) {
        boolean z;
        rz0 rz0Var;
        oz0Var.d = null;
        nz0 nz0Var = this.a;
        oz0Var.f = nz0Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        oz0Var.g = z;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = oz0Var.e + 1;
        oz0Var.e = i3;
        long j = oz0Var.a;
        if (this.F) {
            rz0Var = new rz0(j, 0, 0);
        } else {
            rz0Var = new rz0(j, 1, oz0Var.b);
        }
        oz0Var.c = new rm0((byte) 12);
        wg i4 = nz0Var.i(rz0Var, new fz0(this, i2, oz0Var, i3, (byte) 0));
        if (oz0Var.e == i3 && oz0Var.c != null) {
            oz0Var.c = i4;
        }
    }

    public final void q(tz0 tz0Var) {
        boolean z;
        tz0Var.f = null;
        nz0 nz0Var = this.a;
        tz0Var.h = nz0Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        tz0Var.i = z;
        this.v = i + 1;
        int i2 = this.b;
        int i3 = tz0Var.g + 1;
        tz0Var.g = i3;
        tz0Var.e = new rm0((byte) 12);
        wg i4 = nz0Var.i(new rz0(tz0Var.a.a, tz0Var.c, tz0Var.d), new fz0(this, i2, tz0Var, i3, (byte) 1));
        if (tz0Var.g == i3 && tz0Var.e != null) {
            tz0Var.e = i4;
        }
    }

    public final void r(final oz0 oz0Var, final wz0 wz0Var) {
        boolean z;
        wz0Var.e = null;
        nz0 nz0Var = this.a;
        wz0Var.g = nz0Var.h();
        int i = this.v;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        wz0Var.h = z;
        this.v = i + 1;
        final int i2 = this.b;
        final int i3 = wz0Var.f + 1;
        wz0Var.f = i3;
        wz0Var.d = new rm0((byte) 12);
        wg i4 = nz0Var.i(new rz0(oz0Var.a, wz0Var.b, wz0Var.c), new qz0() {
            @Override
            public final void b(pz0 pz0Var) {
                yz0 yz0Var = yz0.this;
                yz0Var.a.j(new jz0(yz0Var, i2, wz0Var, i3, oz0Var, pz0Var), 0L);
            }
        });
        if (wz0Var.f == i3 && wz0Var.d != null) {
            wz0Var.d = i4;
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
        sz0 sz0Var = this.L;
        if (sz0Var != null && this.M) {
            return Math.max(0L, (Math.max(1000 - sz0Var.c, 0L) + sz0Var.b) - this.a.h()) + D;
        }
        return D;
    }

    public final void u() {
        long j;
        sz0 sz0Var;
        sz0 sz0Var2;
        long j2;
        int i;
        if (this.c != 4) {
            d(this.O);
            this.O = null;
            nz0 nz0Var = this.a;
            long h = nz0Var.h();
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
                    uz0 uz0Var = (uz0) arrayDeque.pollFirst();
                    this.L = new sz0(uz0Var, h, i);
                    nz0Var.g(uz0Var.a, i, h);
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
                this.O = nz0Var.j(new hz0(this, (byte) 1), j3 - j);
                return;
            }
            long max = Math.max(1000 - sz0Var.c, 0L) + j3;
            if (!arrayDeque.isEmpty()) {
                long min = Math.min(this.L.b + Math.max(sz0Var2.d - sz0Var2.c, 0), max);
                if (min < max && (arrayDeque.size() - 1) * 1000 < 1000) {
                    min = max;
                }
                long max2 = Math.max(min, j);
                if (max2 <= max) {
                    uz0 uz0Var2 = (uz0) arrayDeque.pollFirst();
                    this.L = new sz0(uz0Var2, max2, 0);
                    nz0Var.g(uz0Var2.a, 0, max2);
                    this.O = nz0Var.j(new hz0(this, (byte) 2), max2 - j);
                    return;
                }
            }
            if (j >= max) {
                this.M = false;
                this.i++;
                nz0Var.c("stall after " + this.L.a + ", buffered to " + this.f);
                u();
                return;
            }
            this.O = nz0Var.j(new hz0(this, (byte) 3), max - j);
        }
    }

    public final void v(oz0 oz0Var, HashMap hashMap) {
        if (hashMap != null) {
            ArrayList arrayList = this.H;
            if (!arrayList.isEmpty()) {
                int[] h = h();
                for (int i = 0; i < arrayList.size(); i++) {
                    String str = ((vz0) arrayList.get(i)).a;
                    Integer num = (Integer) hashMap.get(str);
                    LinkedHashMap linkedHashMap = oz0Var.k;
                    wz0 wz0Var = (wz0) linkedHashMap.get(str);
                    if (num == null) {
                        if (wz0Var != null) {
                            g(wz0Var);
                            linkedHashMap.remove(str);
                        }
                    } else if (wz0Var == null) {
                        wz0 wz0Var2 = new wz0(str, num.intValue(), h[i]);
                        linkedHashMap.put(str, wz0Var2);
                        r(oz0Var, wz0Var2);
                    } else if (wz0Var.b != num.intValue()) {
                        g(wz0Var);
                        wz0Var.b = num.intValue();
                        wz0Var.i = null;
                        r(oz0Var, wz0Var);
                    }
                }
            }
        }
    }

    public final void w() {
        nz0 nz0Var;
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
                for (oz0 oz0Var : treeMap.values()) {
                    if (!oz0Var.a()) {
                        i4++;
                    }
                }
                if (i4 < i3) {
                    nz0 nz0Var2 = this.a;
                    boolean z = this.F;
                    if (z && this.g < 0 && this.f >= 0) {
                        j3 = (this.e - this.f) + t();
                        nz0Var = nz0Var2;
                        j = 1000;
                    } else {
                        long j4 = this.e;
                        if (z) {
                            j2 = this.g;
                            if (j2 >= 0) {
                                nz0Var = nz0Var2;
                                j = 1000;
                            } else {
                                long h = nz0Var2.h();
                                sz0 sz0Var = this.L;
                                if (sz0Var != null && this.M) {
                                    j = 1000;
                                    long j5 = sz0Var.b;
                                    if (j5 <= h) {
                                        long j6 = sz0Var.a;
                                        nz0Var = nz0Var2;
                                        long j7 = sz0Var.c;
                                        j2 = Math.min(h - j5, 1000 - j7) + j6 + j7;
                                    } else {
                                        nz0Var = nz0Var2;
                                    }
                                } else {
                                    nz0Var = nz0Var2;
                                    j = 1000;
                                }
                                ArrayDeque arrayDeque = this.G;
                                if (!arrayDeque.isEmpty()) {
                                    j2 = ((uz0) arrayDeque.peekFirst()).a;
                                } else {
                                    j2 = Math.max(this.f, 0L);
                                }
                            }
                        } else {
                            nz0Var = nz0Var2;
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
                        long h2 = (nz0Var.h() - this.k) + this.j;
                        long j8 = this.e;
                        long j9 = j8 + j;
                        if (j9 > h2) {
                            this.l = nz0Var.j(new hz0(this, (byte) 5), j9 - h2);
                            return;
                        }
                        nz0 nz0Var3 = nz0Var;
                        oz0 oz0Var2 = new oz0(j8);
                        treeMap.put(Long.valueOf(oz0Var2.a), oz0Var2);
                        this.e += j;
                        if (z) {
                            i2 = 0;
                        } else {
                            w54 w54Var = this.z[this.y ? 1 : 0];
                            if (!o(w54Var)) {
                                i = this.E;
                            } else {
                                double a = w54Var.a();
                                double b = w54Var.b() / 1000.0d;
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
                        oz0Var2.b = i2;
                        nz0Var3.h();
                        p(oz0Var2);
                        if (z) {
                            v(oz0Var2, this.I);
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
        this.a.e(new ez0(this, this.b, (byte) 1));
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
        nz0 nz0Var = this.a;
        this.k = nz0Var.h();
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
                    f((tz0) obj);
                }
                arrayList.clear();
                this.h = false;
                this.f = m;
                this.e = m;
            } else {
                this.e = b;
            }
        }
        StringBuilder o = tn8.o(j, "listener resync at server time ", ", fetching from ");
        o.append(this.e);
        nz0Var.c(o.toString());
        w();
    }
}
