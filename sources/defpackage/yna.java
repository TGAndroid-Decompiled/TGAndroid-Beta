package defpackage;

import java.util.ArrayList;
public final class yna implements Runnable {
    public final kk7 H;
    public final gz8 I;
    public final ArrayList J;
    public final ArrayList K;
    public final ArrayList a;
    public final ArrayList b;
    public final k5 c;
    public final ArrayList d;
    public final long e;
    public final vh7 f;
    public final vh7 h;
    public final gx1 n;
    public final boolean r;
    public final int s;
    public final hna w;
    public final long x;
    public final long y;

    public yna(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, vh7 vh7Var, vh7 vh7Var2, gx1 gx1Var, boolean z, int i, hna hnaVar, long j2, long j3, kk7 kk7Var, gz8 gz8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = vh7Var;
        this.h = vh7Var2;
        this.n = gx1Var;
        this.r = z;
        this.s = i;
        this.w = hnaVar;
        this.x = j2;
        this.y = j3;
        this.H = kk7Var;
        this.I = gz8Var;
        this.J = arrayList4;
        this.K = arrayList5;
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.b;
        if (isEmpty && arrayList2.isEmpty()) {
            return;
        }
        wpa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.H, this.I, this.w, null, null, arrayList, this.d, arrayList2, null, this.J, this.K, null, this.r, false);
    }
}
