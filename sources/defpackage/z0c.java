package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class z0c {
    public final boolean a;
    public e29 d;
    public e29 f;
    public e29 h;
    public int[] j;
    public int[] l;
    public x0c[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final j1c x;
    public int b = Integer.MIN_VALUE;
    public int c = Integer.MIN_VALUE;
    public boolean e = false;
    public boolean g = false;
    public boolean i = false;
    public boolean k = false;
    public boolean m = false;
    public boolean o = false;
    public boolean q = false;
    public boolean s = false;
    public boolean u = true;
    public final f1c v = new f1c(0);
    public final f1c w = new f1c(-100000);

    public z0c(j1c j1cVar, boolean z) {
        this.x = j1cVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, d1c d1cVar, f1c f1cVar, boolean z) {
        if (d1cVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((x0c) obj).a.equals(d1cVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new x0c(d1cVar, f1cVar));
        }
    }

    public static boolean m(int[] iArr, x0c x0cVar) {
        if (x0cVar.c) {
            d1c d1cVar = x0cVar.a;
            int i = d1cVar.a;
            int i2 = d1cVar.b;
            int i3 = iArr[i] + x0cVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(e29 e29Var, boolean z) {
        for (f1c f1cVar : (f1c[]) ((Object[]) e29Var.d)) {
            f1cVar.a = Integer.MIN_VALUE;
        }
        a1c[] a1cVarArr = (a1c[]) ((Object[]) f().d);
        for (int i = 0; i < a1cVarArr.length; i++) {
            int d = a1cVarArr[i].d(z);
            f1c f1cVar2 = (f1c) ((Object[]) e29Var.d)[((int[]) e29Var.b)[i]];
            int i2 = f1cVar2.a;
            if (!z) {
                d = -d;
            }
            f1cVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        g1c g1cVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        j1c j1cVar = this.x;
        int childCount = j1cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            c1c e = j1cVar.e(i2);
            e1c e1cVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                g1cVar = e1cVar.b;
            } else {
                g1cVar = e1cVar.a;
            }
            d1c d1cVar = g1cVar.b;
            if (z) {
                i = d1cVar.a;
            } else {
                i = d1cVar.b;
            }
            iArr[i] = Math.max(iArr[i], j1cVar.g(e, z2, z));
        }
    }

    public final e29 c(boolean z) {
        d1c d1cVar;
        y0c y0cVar = new y0c(d1c.class, f1c.class);
        g1c[] g1cVarArr = (g1c[]) ((Object[]) f().c);
        int length = g1cVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                d1cVar = g1cVarArr[i].b;
            } else {
                d1c d1cVar2 = g1cVarArr[i].b;
                d1cVar = new d1c(d1cVar2.b, d1cVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            y0cVar.add(Pair.create(d1cVar, obj));
        }
        return y0cVar.f();
    }

    public final x0c[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            e29 e29Var = this.f;
            if (e29Var == null) {
                e29Var = c(true);
                this.f = e29Var;
            }
            if (!this.g) {
                a(e29Var, true);
                this.g = true;
            }
            e29 e29Var2 = this.f;
            int i = 0;
            while (true) {
                d1c[] d1cVarArr = (d1c[]) ((Object[]) e29Var2.c);
                if (i >= d1cVarArr.length) {
                    break;
                }
                j(arrayList, d1cVarArr[i], ((f1c[]) ((Object[]) e29Var2.d))[i], false);
                i++;
            }
            e29 e29Var3 = this.h;
            if (e29Var3 == null) {
                e29Var3 = c(false);
                this.h = e29Var3;
            }
            if (!this.i) {
                a(e29Var3, false);
                this.i = true;
            }
            e29 e29Var4 = this.h;
            int i2 = 0;
            while (true) {
                d1c[] d1cVarArr2 = (d1c[]) ((Object[]) e29Var4.c);
                if (i2 >= d1cVarArr2.length) {
                    break;
                }
                j(arrayList2, d1cVarArr2[i2], ((f1c[]) ((Object[]) e29Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new d1c(i3, i4), new f1c(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new d1c(0, e), this.v, false);
            j(arrayList2, new d1c(e, 0), this.w, false);
            x0c[] q = q(arrayList);
            x0c[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(x0c[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (x0c[]) objArr;
        }
        if (!this.o) {
            e29 e29Var5 = this.f;
            if (e29Var5 == null) {
                e29Var5 = c(true);
                this.f = e29Var5;
            }
            if (!this.g) {
                a(e29Var5, true);
                this.g = true;
            }
            e29 e29Var6 = this.h;
            if (e29Var6 == null) {
                e29Var6 = c(false);
                this.h = e29Var6;
            }
            if (!this.i) {
                a(e29Var6, false);
                this.i = true;
            }
            this.o = true;
        }
        return this.n;
    }

    public final int e() {
        int max = Math.max(this.b, h());
        if (max <= 1024) {
            return max;
        }
        j1c.h("Table grid count out of bounds");
        throw null;
    }

    public final e29 f() {
        g1c g1cVar;
        int i;
        int i2;
        int i3;
        g1c g1cVar2;
        a1c a1cVar;
        e29 e29Var = this.d;
        boolean z = this.a;
        j1c j1cVar = this.x;
        if (e29Var == null) {
            y0c y0cVar = new y0c(g1c.class, a1c.class);
            int childCount = j1cVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                e1c e1cVar = j1cVar.e(i4).a;
                if (z) {
                    g1cVar2 = e1cVar.b;
                } else {
                    g1cVar2 = e1cVar.a;
                }
                g1c g1cVar3 = g1c.e;
                switch (g1cVar2.a(z).a) {
                    case 3:
                        a1cVar = new a1c();
                        break;
                    default:
                        a1cVar = new a1c();
                        break;
                }
                y0cVar.add(Pair.create(g1cVar2, a1cVar));
            }
            e29Var = y0cVar.f();
            this.d = e29Var;
        }
        if (!this.e) {
            for (a1c a1cVar2 : (a1c[]) ((Object[]) e29Var.d)) {
                a1cVar2.c();
            }
            int childCount2 = j1cVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                c1c e = j1cVar.e(i5);
                e1c e1cVar2 = e.a;
                if (z) {
                    g1cVar = e1cVar2.b;
                    i = e.k;
                } else {
                    g1cVar = e1cVar2.a;
                    i = e.l;
                }
                int f = j1cVar.f(e, z, false) + j1cVar.f(e, z, true) + i;
                float f2 = g1cVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                e29 e29Var2 = this.d;
                a1c a1cVar3 = (a1c) ((Object[]) e29Var2.d)[((int[]) e29Var2.b)[i5]];
                int i7 = a1cVar3.c;
                if (g1cVar.c == j1c.a0 && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                a1cVar3.c = i7 & i3;
                int a = g1cVar.a(z).a(e, i6);
                a1cVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        g1c g1cVar;
        boolean z;
        g1c g1cVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            j1c j1cVar = this.x;
            if (!z2) {
                int childCount = j1cVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        e1c e1cVar = j1cVar.e(i).a;
                        if (z3) {
                            g1cVar2 = e1cVar.b;
                        } else {
                            g1cVar2 = e1cVar.a;
                        }
                        if (g1cVar2.d != 0.0f) {
                            z = true;
                            break;
                        }
                        i++;
                    } else {
                        z = false;
                        break;
                    }
                }
                this.r = z;
                this.s = true;
            }
            if (!this.r) {
                p(d(), iArr, true);
            } else {
                int[] iArr2 = this.t;
                if (iArr2 == null) {
                    iArr2 = new int[j1cVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (j1cVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = j1cVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        e1c e1cVar2 = j1cVar.e(i2).a;
                        if (z3) {
                            g1cVar = e1cVar2.b;
                        } else {
                            g1cVar = e1cVar2.a;
                        }
                        f += g1cVar.d;
                    }
                    int i3 = -1;
                    boolean z4 = true;
                    int i4 = 0;
                    while (i4 < childCount2) {
                        int i5 = (int) ((i4 + childCount2) / 2);
                        l();
                        o(f, i5);
                        boolean p = p(d(), iArr, false);
                        if (p) {
                            i4 = i5 + 1;
                            i3 = i5;
                        } else {
                            childCount2 = i5;
                        }
                        z4 = p;
                    }
                    if (i3 > 0 && !z4) {
                        l();
                        o(f, i3);
                        p(d(), iArr, true);
                    }
                }
            }
            if (!this.u) {
                int i6 = iArr[0];
                int length = iArr.length;
                for (int i7 = 0; i7 < length; i7++) {
                    iArr[i7] = iArr[i7] - i6;
                }
            }
            this.q = true;
        }
        return this.p;
    }

    public final int h() {
        g1c g1cVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            j1c j1cVar = this.x;
            int childCount = j1cVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                e1c e1cVar = j1cVar.e(i4).a;
                if (this.a) {
                    g1cVar = e1cVar.b;
                } else {
                    g1cVar = e1cVar.a;
                }
                d1c d1cVar = g1cVar.b;
                i3 = Math.max(Math.max(Math.max(i3, d1cVar.a), d1cVar.b), d1cVar.a());
            }
            if (i3 != -1) {
                i2 = i3;
            }
            int max = Math.max(0, i2);
            this.c = max;
            return max;
        }
        return i;
    }

    public final int i(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        f1c f1cVar = this.w;
        f1c f1cVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                f1cVar2.a = size;
                f1cVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            f1cVar2.a = 0;
            f1cVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        f1cVar2.a = 0;
        f1cVar.a = -size;
        this.q = false;
        return g()[e()];
    }

    public final void k() {
        this.c = Integer.MIN_VALUE;
        this.d = null;
        this.f = null;
        this.h = null;
        this.j = null;
        this.l = null;
        this.n = null;
        this.p = null;
        this.t = null;
        this.s = false;
        l();
    }

    public final void l() {
        this.e = false;
        this.g = false;
        this.i = false;
        this.k = false;
        this.m = false;
        this.o = false;
        this.q = false;
    }

    public final void n(int i) {
        String str;
        if (i != Integer.MIN_VALUE && i < h()) {
            if (this.a) {
                str = "column";
            } else {
                str = "row";
            }
            j1c.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        g1c g1cVar;
        Arrays.fill(this.t, 0);
        j1c j1cVar = this.x;
        int childCount = j1cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            e1c e1cVar = j1cVar.e(i2).a;
            if (this.a) {
                g1cVar = e1cVar.b;
            } else {
                g1cVar = e1cVar.a;
            }
            float f2 = g1cVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(x0c[] x0cVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < x0cVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (x0c x0cVar : x0cVarArr) {
                    z2 |= m(iArr, x0cVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[x0cVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = x0cVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, x0cVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= x0cVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    x0c x0cVar2 = x0cVarArr[i5];
                    d1c d1cVar = x0cVar2.a;
                    if (d1cVar.a >= d1cVar.b) {
                        x0cVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final x0c[] q(ArrayList arrayList) {
        sw6 sw6Var = new sw6(this, (x0c[]) arrayList.toArray(new x0c[0]));
        int length = ((x0c[][]) sw6Var.d).length;
        for (int i = 0; i < length; i++) {
            sw6Var.B(i);
        }
        return (x0c[]) sw6Var.c;
    }
}
