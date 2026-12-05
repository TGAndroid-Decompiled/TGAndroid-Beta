package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class zpb {
    public final boolean a;
    public du9 d;
    public du9 f;
    public du9 h;
    public int[] j;
    public int[] l;
    public xpb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final jqb x;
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
    public final fqb v = new fqb(0);
    public final fqb w = new fqb(-100000);

    public zpb(jqb jqbVar, boolean z) {
        this.x = jqbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, dqb dqbVar, fqb fqbVar, boolean z) {
        if (dqbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((xpb) obj).a.equals(dqbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new xpb(dqbVar, fqbVar));
        }
    }

    public static boolean m(int[] iArr, xpb xpbVar) {
        if (xpbVar.c) {
            dqb dqbVar = xpbVar.a;
            int i = dqbVar.a;
            int i2 = dqbVar.b;
            int i3 = iArr[i] + xpbVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(du9 du9Var, boolean z) {
        for (fqb fqbVar : (fqb[]) ((Object[]) du9Var.d)) {
            fqbVar.a = Integer.MIN_VALUE;
        }
        aqb[] aqbVarArr = (aqb[]) ((Object[]) f().d);
        for (int i = 0; i < aqbVarArr.length; i++) {
            int d = aqbVarArr[i].d(z);
            fqb fqbVar2 = (fqb) ((Object[]) du9Var.d)[((int[]) du9Var.b)[i]];
            int i2 = fqbVar2.a;
            if (!z) {
                d = -d;
            }
            fqbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        gqb gqbVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        jqb jqbVar = this.x;
        int childCount = jqbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            cqb e = jqbVar.e(i2);
            eqb eqbVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                gqbVar = eqbVar.b;
            } else {
                gqbVar = eqbVar.a;
            }
            dqb dqbVar = gqbVar.b;
            if (z) {
                i = dqbVar.a;
            } else {
                i = dqbVar.b;
            }
            iArr[i] = Math.max(iArr[i], jqbVar.g(e, z2, z));
        }
    }

    public final du9 c(boolean z) {
        dqb dqbVar;
        ypb ypbVar = new ypb(dqb.class, fqb.class);
        gqb[] gqbVarArr = (gqb[]) ((Object[]) f().c);
        int length = gqbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                dqbVar = gqbVarArr[i].b;
            } else {
                dqb dqbVar2 = gqbVarArr[i].b;
                dqbVar = new dqb(dqbVar2.b, dqbVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            ypbVar.add(Pair.create(dqbVar, obj));
        }
        return ypbVar.h();
    }

    public final xpb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            du9 du9Var = this.f;
            if (du9Var == null) {
                du9Var = c(true);
                this.f = du9Var;
            }
            if (!this.g) {
                a(du9Var, true);
                this.g = true;
            }
            du9 du9Var2 = this.f;
            int i = 0;
            while (true) {
                dqb[] dqbVarArr = (dqb[]) ((Object[]) du9Var2.c);
                if (i >= dqbVarArr.length) {
                    break;
                }
                j(arrayList, dqbVarArr[i], ((fqb[]) ((Object[]) du9Var2.d))[i], false);
                i++;
            }
            du9 du9Var3 = this.h;
            if (du9Var3 == null) {
                du9Var3 = c(false);
                this.h = du9Var3;
            }
            if (!this.i) {
                a(du9Var3, false);
                this.i = true;
            }
            du9 du9Var4 = this.h;
            int i2 = 0;
            while (true) {
                dqb[] dqbVarArr2 = (dqb[]) ((Object[]) du9Var4.c);
                if (i2 >= dqbVarArr2.length) {
                    break;
                }
                j(arrayList2, dqbVarArr2[i2], ((fqb[]) ((Object[]) du9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new dqb(i3, i4), new fqb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new dqb(0, e), this.v, false);
            j(arrayList2, new dqb(e, 0), this.w, false);
            xpb[] q = q(arrayList);
            xpb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(xpb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (xpb[]) objArr;
        }
        if (!this.o) {
            du9 du9Var5 = this.f;
            if (du9Var5 == null) {
                du9Var5 = c(true);
                this.f = du9Var5;
            }
            if (!this.g) {
                a(du9Var5, true);
                this.g = true;
            }
            du9 du9Var6 = this.h;
            if (du9Var6 == null) {
                du9Var6 = c(false);
                this.h = du9Var6;
            }
            if (!this.i) {
                a(du9Var6, false);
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
        jqb.h("Table grid count out of bounds");
        throw null;
    }

    public final du9 f() {
        gqb gqbVar;
        int i;
        int i2;
        int i3;
        gqb gqbVar2;
        aqb aqbVar;
        du9 du9Var = this.d;
        boolean z = this.a;
        jqb jqbVar = this.x;
        if (du9Var == null) {
            ypb ypbVar = new ypb(gqb.class, aqb.class);
            int childCount = jqbVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                eqb eqbVar = jqbVar.e(i4).a;
                if (z) {
                    gqbVar2 = eqbVar.b;
                } else {
                    gqbVar2 = eqbVar.a;
                }
                gqb gqbVar3 = gqb.e;
                switch (gqbVar2.a(z).a) {
                    case 3:
                        aqbVar = new aqb();
                        break;
                    default:
                        aqbVar = new aqb();
                        break;
                }
                ypbVar.add(Pair.create(gqbVar2, aqbVar));
            }
            du9Var = ypbVar.h();
            this.d = du9Var;
        }
        if (!this.e) {
            for (aqb aqbVar2 : (aqb[]) ((Object[]) du9Var.d)) {
                aqbVar2.c();
            }
            int childCount2 = jqbVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                cqb e = jqbVar.e(i5);
                eqb eqbVar2 = e.a;
                if (z) {
                    gqbVar = eqbVar2.b;
                    i = e.k;
                } else {
                    gqbVar = eqbVar2.a;
                    i = e.l;
                }
                int f = jqbVar.f(e, z, false) + jqbVar.f(e, z, true) + i;
                float f2 = gqbVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                du9 du9Var2 = this.d;
                aqb aqbVar3 = (aqb) ((Object[]) du9Var2.d)[((int[]) du9Var2.b)[i5]];
                int i7 = aqbVar3.c;
                if (gqbVar.c == jqb.U && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                aqbVar3.c = i7 & i3;
                int a = gqbVar.a(z).a(e, i6);
                aqbVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        gqb gqbVar;
        boolean z;
        gqb gqbVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            jqb jqbVar = this.x;
            if (!z2) {
                int childCount = jqbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        eqb eqbVar = jqbVar.e(i).a;
                        if (z3) {
                            gqbVar2 = eqbVar.b;
                        } else {
                            gqbVar2 = eqbVar.a;
                        }
                        if (gqbVar2.d != 0.0f) {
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
                    iArr2 = new int[jqbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (jqbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = jqbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        eqb eqbVar2 = jqbVar.e(i2).a;
                        if (z3) {
                            gqbVar = eqbVar2.b;
                        } else {
                            gqbVar = eqbVar2.a;
                        }
                        f += gqbVar.d;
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
        gqb gqbVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            jqb jqbVar = this.x;
            int childCount = jqbVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                eqb eqbVar = jqbVar.e(i4).a;
                if (this.a) {
                    gqbVar = eqbVar.b;
                } else {
                    gqbVar = eqbVar.a;
                }
                dqb dqbVar = gqbVar.b;
                i3 = Math.max(Math.max(Math.max(i3, dqbVar.a), dqbVar.b), dqbVar.a());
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
        fqb fqbVar = this.w;
        fqb fqbVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                fqbVar2.a = size;
                fqbVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            fqbVar2.a = 0;
            fqbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        fqbVar2.a = 0;
        fqbVar.a = -size;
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
            jqb.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        gqb gqbVar;
        Arrays.fill(this.t, 0);
        jqb jqbVar = this.x;
        int childCount = jqbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            eqb eqbVar = jqbVar.e(i2).a;
            if (this.a) {
                gqbVar = eqbVar.b;
            } else {
                gqbVar = eqbVar.a;
            }
            float f2 = gqbVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(xpb[] xpbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < xpbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (xpb xpbVar : xpbVarArr) {
                    z2 |= m(iArr, xpbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[xpbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = xpbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, xpbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= xpbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    xpb xpbVar2 = xpbVarArr[i5];
                    dqb dqbVar = xpbVar2.a;
                    if (dqbVar.a >= dqbVar.b) {
                        xpbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final xpb[] q(ArrayList arrayList) {
        p9c p9cVar = new p9c(this, (xpb[]) arrayList.toArray(new xpb[0]));
        int length = ((xpb[][]) p9cVar.d).length;
        for (int i = 0; i < length; i++) {
            p9cVar.w(i);
        }
        return (xpb[]) p9cVar.c;
    }
}
