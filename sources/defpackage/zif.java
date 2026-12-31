package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class zif {
    public final Activity a;
    public final int b;
    public final jt4 c;
    public final String d;
    public final gjd e;
    public final wue f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final long j;
    public final s8d k;
    public boolean l;
    public uif m;
    public nif n;
    public j41 o;
    public boolean p;

    public zif(Activity activity, int i, jt4 jt4Var, String str, gjd gjdVar, wue wueVar) {
        long n;
        ArrayList arrayList;
        this.a = activity;
        this.b = i;
        this.c = jt4Var;
        this.d = str;
        this.e = gjdVar;
        this.f = wueVar;
        bnc bncVar = gjdVar.assigned_to;
        if (bncVar == null) {
            n = 0;
        } else {
            n = nth.n(bncVar);
        }
        this.j = n;
        gg7 w1 = gg7.w1(i);
        ArrayList arrayList2 = w1.y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            qub qubVar = (qub) obj;
            if (nth.y(qubVar.id)) {
                b(w1.O0(Long.valueOf(-qubVar.id)));
            }
        }
        long j = this.j;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 < 0) {
            iqb O0 = w1.O0(Long.valueOf(-j));
            if (O0 != null && !this.g.contains(O0) && !this.h.contains(O0)) {
                if (gd2.V(O0)) {
                    arrayList = this.g;
                } else {
                    arrayList = this.h;
                }
                arrayList.add(0, O0);
            }
        } else if (i3 > 0 && j != zhf.h(i).e()) {
            s8d b2 = w1.b2(Long.valueOf(this.j));
            if (b2 != null && b2.bot) {
                this.i.add(b2);
            } else {
                this.k = b2;
            }
        }
    }

    public final void a(sca scaVar) {
        boolean z;
        ArrayList arrayList = (ArrayList) scaVar.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b(gg7.w1(this.b).O0(Long.valueOf(((iqb) obj).id)));
        }
        ArrayList arrayList2 = (ArrayList) scaVar.c;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            s8d s8dVar = (s8d) obj2;
            ArrayList arrayList3 = this.i;
            int size3 = arrayList3.size();
            boolean z2 = false;
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (((s8d) obj3).id == s8dVar.id) {
                    z = true;
                } else {
                    z = false;
                }
                z2 |= z;
            }
            if (!z2) {
                arrayList3.add(s8dVar);
            }
        }
    }

    public final void b(iqb iqbVar) {
        ArrayList arrayList;
        if (iqbVar != null && gd2.T(iqbVar) && !gd2.r0(iqbVar) && gd2.t0(iqbVar) && !gd2.p0(iqbVar)) {
            if (iqbVar.creator || iqbVar.admin_rights != null) {
                if (gd2.V(iqbVar)) {
                    arrayList = this.g;
                } else {
                    arrayList = this.h;
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((iqb) obj).id == iqbVar.id) {
                        return;
                    }
                }
                arrayList.add(iqbVar);
            }
        }
    }
}
