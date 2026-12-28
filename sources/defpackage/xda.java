package defpackage;

import java.util.ArrayList;
public final class xda implements Runnable {
    public final hd7 H;
    public final wq8 I;
    public final ArrayList J;
    public final ArrayList K;
    public final ArrayList a;
    public final ArrayList b;
    public final j5 c;
    public final ArrayList d;
    public final long e;
    public final xa7 f;
    public final xa7 h;
    public final pv1 n;
    public final boolean r;
    public final int s;
    public final fda w;
    public final long x;
    public final long y;

    public xda(ArrayList arrayList, ArrayList arrayList2, j5 j5Var, ArrayList arrayList3, long j, xa7 xa7Var, xa7 xa7Var2, pv1 pv1Var, boolean z, int i, fda fdaVar, long j2, long j3, hd7 hd7Var, wq8 wq8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = j5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = xa7Var;
        this.h = xa7Var2;
        this.n = pv1Var;
        this.r = z;
        this.s = i;
        this.w = fdaVar;
        this.x = j2;
        this.y = j3;
        this.H = hd7Var;
        this.I = wq8Var;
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
        vfa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.H, this.I, this.w, null, null, arrayList, this.d, arrayList2, null, this.J, this.K, null, this.r, false);
    }
}
