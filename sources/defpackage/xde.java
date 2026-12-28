package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class xde {
    public final boolean a;
    public wa7 d;
    public wa7 f;
    public wa7 h;
    public int[] j;
    public int[] l;
    public vde[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final gee x;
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
    public final dee v = new dee(0);
    public final dee w = new dee(-100000);

    public xde(gee geeVar, boolean z) {
        this.x = geeVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, bee beeVar, dee deeVar, boolean z) {
        if (beeVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((vde) obj).a.equals(beeVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new vde(beeVar, deeVar));
        }
    }

    public static boolean m(int[] iArr, vde vdeVar) {
        if (vdeVar.c) {
            bee beeVar = vdeVar.a;
            int i = beeVar.a;
            int i2 = beeVar.b;
            int i3 = iArr[i] + vdeVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(wa7 wa7Var, boolean z) {
        for (dee deeVar : (dee[]) ((Object[]) wa7Var.d)) {
            deeVar.a = Integer.MIN_VALUE;
        }
        yde[] ydeVarArr = (yde[]) ((Object[]) f().d);
        for (int i = 0; i < ydeVarArr.length; i++) {
            int d = ydeVarArr[i].d(z);
            dee deeVar2 = (dee) ((Object[]) wa7Var.d)[((int[]) wa7Var.b)[i]];
            int i2 = deeVar2.a;
            if (!z) {
                d = -d;
            }
            deeVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        eee eeeVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        gee geeVar = this.x;
        int childCount = geeVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            aee e = geeVar.e(i2);
            cee ceeVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                eeeVar = ceeVar.b;
            } else {
                eeeVar = ceeVar.a;
            }
            bee beeVar = eeeVar.b;
            if (z) {
                i = beeVar.a;
            } else {
                i = beeVar.b;
            }
            iArr[i] = Math.max(iArr[i], geeVar.g(e, z2, z));
        }
    }

    public final wa7 c(boolean z) {
        bee beeVar;
        wde wdeVar = new wde(bee.class, dee.class);
        eee[] eeeVarArr = (eee[]) ((Object[]) f().c);
        int length = eeeVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                beeVar = eeeVarArr[i].b;
            } else {
                bee beeVar2 = eeeVarArr[i].b;
                beeVar = new bee(beeVar2.b, beeVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            wdeVar.add(Pair.create(beeVar, obj));
        }
        return wdeVar.c();
    }

    public final vde[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            wa7 wa7Var = this.f;
            if (wa7Var == null) {
                wa7Var = c(true);
                this.f = wa7Var;
            }
            if (!this.g) {
                a(wa7Var, true);
                this.g = true;
            }
            wa7 wa7Var2 = this.f;
            int i = 0;
            while (true) {
                bee[] beeVarArr = (bee[]) ((Object[]) wa7Var2.c);
                if (i >= beeVarArr.length) {
                    break;
                }
                j(arrayList, beeVarArr[i], ((dee[]) ((Object[]) wa7Var2.d))[i], false);
                i++;
            }
            wa7 wa7Var3 = this.h;
            if (wa7Var3 == null) {
                wa7Var3 = c(false);
                this.h = wa7Var3;
            }
            if (!this.i) {
                a(wa7Var3, false);
                this.i = true;
            }
            wa7 wa7Var4 = this.h;
            int i2 = 0;
            while (true) {
                bee[] beeVarArr2 = (bee[]) ((Object[]) wa7Var4.c);
                if (i2 >= beeVarArr2.length) {
                    break;
                }
                j(arrayList2, beeVarArr2[i2], ((dee[]) ((Object[]) wa7Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new bee(i3, i4), new dee(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new bee(0, e), this.v, false);
            j(arrayList2, new bee(e, 0), this.w, false);
            vde[] q = q(arrayList);
            vde[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(vde[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (vde[]) objArr;
        }
        if (!this.o) {
            wa7 wa7Var5 = this.f;
            if (wa7Var5 == null) {
                wa7Var5 = c(true);
                this.f = wa7Var5;
            }
            if (!this.g) {
                a(wa7Var5, true);
                this.g = true;
            }
            wa7 wa7Var6 = this.h;
            if (wa7Var6 == null) {
                wa7Var6 = c(false);
                this.h = wa7Var6;
            }
            if (!this.i) {
                a(wa7Var6, false);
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
        gee.h("Table grid count out of bounds");
        throw null;
    }

    public final wa7 f() {
        eee eeeVar;
        int i;
        int i2;
        int i3;
        eee eeeVar2;
        yde ydeVar;
        wa7 wa7Var = this.d;
        boolean z = this.a;
        gee geeVar = this.x;
        if (wa7Var == null) {
            wde wdeVar = new wde(eee.class, yde.class);
            int childCount = geeVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                cee ceeVar = geeVar.e(i4).a;
                if (z) {
                    eeeVar2 = ceeVar.b;
                } else {
                    eeeVar2 = ceeVar.a;
                }
                eee eeeVar3 = eee.e;
                switch (eeeVar2.a(z).a) {
                    case 3:
                        ydeVar = new yde();
                        break;
                    default:
                        ydeVar = new yde();
                        break;
                }
                wdeVar.add(Pair.create(eeeVar2, ydeVar));
            }
            wa7Var = wdeVar.c();
            this.d = wa7Var;
        }
        if (!this.e) {
            for (yde ydeVar2 : (yde[]) ((Object[]) wa7Var.d)) {
                ydeVar2.c();
            }
            int childCount2 = geeVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                aee e = geeVar.e(i5);
                cee ceeVar2 = e.a;
                if (z) {
                    eeeVar = ceeVar2.b;
                    i = e.k;
                } else {
                    eeeVar = ceeVar2.a;
                    i = e.l;
                }
                int f = geeVar.f(e, z, false) + geeVar.f(e, z, true) + i;
                float f2 = eeeVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                wa7 wa7Var2 = this.d;
                yde ydeVar3 = (yde) ((Object[]) wa7Var2.d)[((int[]) wa7Var2.b)[i5]];
                int i7 = ydeVar3.c;
                if (eeeVar.c == gee.a0 && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                ydeVar3.c = i7 & i3;
                int a = eeeVar.a(z).a(e, i6);
                ydeVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        eee eeeVar;
        boolean z;
        eee eeeVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            gee geeVar = this.x;
            if (!z2) {
                int childCount = geeVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        cee ceeVar = geeVar.e(i).a;
                        if (z3) {
                            eeeVar2 = ceeVar.b;
                        } else {
                            eeeVar2 = ceeVar.a;
                        }
                        if (eeeVar2.d != 0.0f) {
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
                    iArr2 = new int[geeVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (geeVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = geeVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        cee ceeVar2 = geeVar.e(i2).a;
                        if (z3) {
                            eeeVar = ceeVar2.b;
                        } else {
                            eeeVar = ceeVar2.a;
                        }
                        f += eeeVar.d;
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
        eee eeeVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            gee geeVar = this.x;
            int childCount = geeVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                cee ceeVar = geeVar.e(i4).a;
                if (this.a) {
                    eeeVar = ceeVar.b;
                } else {
                    eeeVar = ceeVar.a;
                }
                bee beeVar = eeeVar.b;
                i3 = Math.max(Math.max(Math.max(i3, beeVar.a), beeVar.b), beeVar.a());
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
        dee deeVar = this.w;
        dee deeVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                deeVar2.a = size;
                deeVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            deeVar2.a = 0;
            deeVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        deeVar2.a = 0;
        deeVar.a = -size;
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
            gee.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        eee eeeVar;
        Arrays.fill(this.t, 0);
        gee geeVar = this.x;
        int childCount = geeVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            cee ceeVar = geeVar.e(i2).a;
            if (this.a) {
                eeeVar = ceeVar.b;
            } else {
                eeeVar = ceeVar.a;
            }
            float f2 = eeeVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(vde[] vdeVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < vdeVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (vde vdeVar : vdeVarArr) {
                    z2 |= m(iArr, vdeVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[vdeVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = vdeVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, vdeVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= vdeVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    vde vdeVar2 = vdeVarArr[i5];
                    bee beeVar = vdeVar2.a;
                    if (beeVar.a >= beeVar.b) {
                        vdeVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final vde[] q(ArrayList arrayList) {
        gxe gxeVar = new gxe(this, (vde[]) arrayList.toArray(new vde[0]));
        int length = ((vde[][]) gxeVar.d).length;
        for (int i = 0; i < length; i++) {
            gxeVar.z(i);
        }
        return (vde[]) gxeVar.c;
    }
}
