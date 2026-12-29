package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class waf {
    public final Activity a;
    public final int b;
    public final xv4 c;
    public final String d;
    public final dbd e;
    public final ule f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final long j;
    public final k2d k;
    public boolean l;
    public raf m;
    public jaf n;
    public v41 o;
    public boolean p;

    public waf(Activity activity, int i, xv4 xv4Var, String str, dbd dbdVar, ule uleVar) {
        long n;
        ArrayList arrayList;
        this.a = activity;
        this.b = i;
        this.c = xv4Var;
        this.d = str;
        this.e = dbdVar;
        this.f = uleVar;
        ukc ukcVar = dbdVar.assigned_to;
        if (ukcVar == null) {
            n = 0;
        } else {
            n = gj3.n(ukcVar);
        }
        this.j = n;
        mk7 w1 = mk7.w1(i);
        ArrayList arrayList2 = w1.y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            g0c g0cVar = (g0c) obj;
            if (gj3.y(g0cVar.id)) {
                b(w1.O0(Long.valueOf(-g0cVar.id)));
            }
        }
        long j = this.j;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 < 0) {
            bxb O0 = w1.O0(Long.valueOf(-j));
            if (O0 != null && !this.g.contains(O0) && !this.h.contains(O0)) {
                if (qe2.V(O0)) {
                    arrayList = this.g;
                } else {
                    arrayList = this.h;
                }
                arrayList.add(0, O0);
            }
        } else if (i3 > 0 && j != t9f.h(i).e()) {
            k2d b2 = w1.b2(Long.valueOf(this.j));
            if (b2 != null && b2.bot) {
                this.i.add(b2);
            } else {
                this.k = b2;
            }
        }
    }

    public final void a(zzf zzfVar) {
        boolean z;
        ArrayList arrayList = (ArrayList) zzfVar.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b(mk7.w1(this.b).O0(Long.valueOf(((bxb) obj).id)));
        }
        ArrayList arrayList2 = (ArrayList) zzfVar.c;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            k2d k2dVar = (k2d) obj2;
            ArrayList arrayList3 = this.i;
            int size3 = arrayList3.size();
            boolean z2 = false;
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (((k2d) obj3).id == k2dVar.id) {
                    z = true;
                } else {
                    z = false;
                }
                z2 |= z;
            }
            if (!z2) {
                arrayList3.add(k2dVar);
            }
        }
    }

    public final void b(bxb bxbVar) {
        ArrayList arrayList;
        if (bxbVar != null && qe2.T(bxbVar) && !qe2.r0(bxbVar) && qe2.t0(bxbVar) && !qe2.p0(bxbVar)) {
            if (bxbVar.creator || bxbVar.admin_rights != null) {
                if (qe2.V(bxbVar)) {
                    arrayList = this.g;
                } else {
                    arrayList = this.h;
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((bxb) obj).id == bxbVar.id) {
                        return;
                    }
                }
                arrayList.add(bxbVar);
            }
        }
    }
}
