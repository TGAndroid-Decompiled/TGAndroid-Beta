package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class ysb {
    public final boolean a;
    public en9 d;
    public en9 f;
    public en9 h;
    public int[] j;
    public int[] l;
    public wsb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final itb x;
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
    public final etb v = new etb(0);
    public final etb w = new etb(-100000);

    public ysb(itb itbVar, boolean z) {
        this.x = itbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, ctb ctbVar, etb etbVar, boolean z) {
        if (ctbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((wsb) obj).a.equals(ctbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new wsb(ctbVar, etbVar));
        }
    }

    public static boolean m(int[] iArr, wsb wsbVar) {
        if (wsbVar.c) {
            ctb ctbVar = wsbVar.a;
            int i = ctbVar.a;
            int i2 = ctbVar.b;
            int i3 = iArr[i] + wsbVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(en9 en9Var, boolean z) {
        for (etb etbVar : (etb[]) ((Object[]) en9Var.d)) {
            etbVar.a = Integer.MIN_VALUE;
        }
        zsb[] zsbVarArr = (zsb[]) ((Object[]) f().d);
        for (int i = 0; i < zsbVarArr.length; i++) {
            int d = zsbVarArr[i].d(z);
            etb etbVar2 = (etb) ((Object[]) en9Var.d)[((int[]) en9Var.b)[i]];
            int i2 = etbVar2.a;
            if (!z) {
                d = -d;
            }
            etbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        ftb ftbVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        itb itbVar = this.x;
        int childCount = itbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            btb e = itbVar.e(i2);
            dtb dtbVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                ftbVar = dtbVar.b;
            } else {
                ftbVar = dtbVar.a;
            }
            ctb ctbVar = ftbVar.b;
            if (z) {
                i = ctbVar.a;
            } else {
                i = ctbVar.b;
            }
            iArr[i] = Math.max(iArr[i], itbVar.g(e, z2, z));
        }
    }

    public final en9 c(boolean z) {
        ctb ctbVar;
        xsb xsbVar = new xsb(ctb.class, etb.class);
        ftb[] ftbVarArr = (ftb[]) ((Object[]) f().c);
        int length = ftbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                ctbVar = ftbVarArr[i].b;
            } else {
                ctb ctbVar2 = ftbVarArr[i].b;
                ctbVar = new ctb(ctbVar2.b, ctbVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            xsbVar.add(Pair.create(ctbVar, obj));
        }
        return xsbVar.h();
    }

    public final wsb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            en9 en9Var = this.f;
            if (en9Var == null) {
                en9Var = c(true);
                this.f = en9Var;
            }
            if (!this.g) {
                a(en9Var, true);
                this.g = true;
            }
            en9 en9Var2 = this.f;
            int i = 0;
            while (true) {
                ctb[] ctbVarArr = (ctb[]) ((Object[]) en9Var2.c);
                if (i >= ctbVarArr.length) {
                    break;
                }
                j(arrayList, ctbVarArr[i], ((etb[]) ((Object[]) en9Var2.d))[i], false);
                i++;
            }
            en9 en9Var3 = this.h;
            if (en9Var3 == null) {
                en9Var3 = c(false);
                this.h = en9Var3;
            }
            if (!this.i) {
                a(en9Var3, false);
                this.i = true;
            }
            en9 en9Var4 = this.h;
            int i2 = 0;
            while (true) {
                ctb[] ctbVarArr2 = (ctb[]) ((Object[]) en9Var4.c);
                if (i2 >= ctbVarArr2.length) {
                    break;
                }
                j(arrayList2, ctbVarArr2[i2], ((etb[]) ((Object[]) en9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new ctb(i3, i4), new etb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new ctb(0, e), this.v, false);
            j(arrayList2, new ctb(e, 0), this.w, false);
            wsb[] q = q(arrayList);
            wsb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(wsb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (wsb[]) objArr;
        }
        if (!this.o) {
            en9 en9Var5 = this.f;
            if (en9Var5 == null) {
                en9Var5 = c(true);
                this.f = en9Var5;
            }
            if (!this.g) {
                a(en9Var5, true);
                this.g = true;
            }
            en9 en9Var6 = this.h;
            if (en9Var6 == null) {
                en9Var6 = c(false);
                this.h = en9Var6;
            }
            if (!this.i) {
                a(en9Var6, false);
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
        itb.h("Table grid count out of bounds");
        throw null;
    }

    public final en9 f() {
        ftb ftbVar;
        int i;
        int i2;
        int i3;
        ftb ftbVar2;
        zsb zsbVar;
        en9 en9Var = this.d;
        boolean z = this.a;
        itb itbVar = this.x;
        if (en9Var == null) {
            xsb xsbVar = new xsb(ftb.class, zsb.class);
            int childCount = itbVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                dtb dtbVar = itbVar.e(i4).a;
                if (z) {
                    ftbVar2 = dtbVar.b;
                } else {
                    ftbVar2 = dtbVar.a;
                }
                ftb ftbVar3 = ftb.e;
                switch (ftbVar2.a(z).a) {
                    case 3:
                        zsbVar = new zsb();
                        break;
                    default:
                        zsbVar = new zsb();
                        break;
                }
                xsbVar.add(Pair.create(ftbVar2, zsbVar));
            }
            en9Var = xsbVar.h();
            this.d = en9Var;
        }
        if (!this.e) {
            for (zsb zsbVar2 : (zsb[]) ((Object[]) en9Var.d)) {
                zsbVar2.c();
            }
            int childCount2 = itbVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                btb e = itbVar.e(i5);
                dtb dtbVar2 = e.a;
                if (z) {
                    ftbVar = dtbVar2.b;
                    i = e.k;
                } else {
                    ftbVar = dtbVar2.a;
                    i = e.l;
                }
                int f = itbVar.f(e, z, false) + itbVar.f(e, z, true) + i;
                float f2 = ftbVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                en9 en9Var2 = this.d;
                zsb zsbVar3 = (zsb) ((Object[]) en9Var2.d)[((int[]) en9Var2.b)[i5]];
                int i7 = zsbVar3.c;
                if (ftbVar.c == itb.U && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                zsbVar3.c = i7 & i3;
                int a = ftbVar.a(z).a(e, i6);
                zsbVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        ftb ftbVar;
        boolean z;
        ftb ftbVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            itb itbVar = this.x;
            if (!z2) {
                int childCount = itbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        dtb dtbVar = itbVar.e(i).a;
                        if (z3) {
                            ftbVar2 = dtbVar.b;
                        } else {
                            ftbVar2 = dtbVar.a;
                        }
                        if (ftbVar2.d != 0.0f) {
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
                    iArr2 = new int[itbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (itbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = itbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        dtb dtbVar2 = itbVar.e(i2).a;
                        if (z3) {
                            ftbVar = dtbVar2.b;
                        } else {
                            ftbVar = dtbVar2.a;
                        }
                        f += ftbVar.d;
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
        ftb ftbVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            itb itbVar = this.x;
            int childCount = itbVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                dtb dtbVar = itbVar.e(i4).a;
                if (this.a) {
                    ftbVar = dtbVar.b;
                } else {
                    ftbVar = dtbVar.a;
                }
                ctb ctbVar = ftbVar.b;
                i3 = Math.max(Math.max(Math.max(i3, ctbVar.a), ctbVar.b), ctbVar.a());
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
        etb etbVar = this.w;
        etb etbVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                etbVar2.a = size;
                etbVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            etbVar2.a = 0;
            etbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        etbVar2.a = 0;
        etbVar.a = -size;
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
            itb.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        ftb ftbVar;
        Arrays.fill(this.t, 0);
        itb itbVar = this.x;
        int childCount = itbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            dtb dtbVar = itbVar.e(i2).a;
            if (this.a) {
                ftbVar = dtbVar.b;
            } else {
                ftbVar = dtbVar.a;
            }
            float f2 = ftbVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(wsb[] wsbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < wsbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (wsb wsbVar : wsbVarArr) {
                    z2 |= m(iArr, wsbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[wsbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = wsbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, wsbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= wsbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    wsb wsbVar2 = wsbVarArr[i5];
                    ctb ctbVar = wsbVar2.a;
                    if (ctbVar.a >= ctbVar.b) {
                        wsbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final wsb[] q(ArrayList arrayList) {
        ncc nccVar = new ncc(this, (wsb[]) arrayList.toArray(new wsb[0]));
        int length = ((wsb[][]) nccVar.d).length;
        for (int i = 0; i < length; i++) {
            nccVar.w(i);
        }
        return (wsb[]) nccVar.c;
    }
}
