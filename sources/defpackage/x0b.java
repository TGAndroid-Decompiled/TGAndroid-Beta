package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class x0b extends u0b {
    public final ArrayList H;
    public boolean I;
    public final a1b J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public nob s;
    public final int w;
    public final v0b x;
    public boolean y;

    public x0b(defpackage.a1b r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x0b.<init>(a1b, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        qh7 qh7Var;
        TL_stories.StoryItem storyItem;
        nob nobVar = this.s;
        if (nobVar == null || i < 0 || i >= nobVar.i.size() || (qh7Var = (qh7) this.s.i.get(i)) == null || (storyItem = qh7Var.l) == null) {
            return null;
        }
        return uo6.e0(storyItem.date, true);
    }

    @Override
    public final void I() {
        int i;
        if (this.h) {
            i = 9;
        } else {
            i = 8;
        }
        this.J.t1(i, true);
    }

    public final boolean M(int i) {
        nob nobVar;
        if (!this.h && (nobVar = this.s) != null) {
            if (nobVar instanceof hob) {
                a1b a1bVar = this.J;
                TLRPC.User b2 = cq7.w1(a1bVar.k1.getCurrentAccount()).b2(Long.valueOf(a1bVar.c1));
                if (b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < nobVar.i.size()) {
                qh7 qh7Var = (qh7) this.s.i.get(i);
                nob nobVar2 = this.s;
                if (nobVar2.f > 0) {
                    return true;
                }
                return nobVar2.m(qh7Var.i1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        wza wzaVar;
        wza wzaVar2;
        wza wzaVar3;
        wza wzaVar4;
        nob nobVar = this.s;
        if (nobVar != null && !this.h) {
            a1b a1bVar = this.J;
            boolean z = a1bVar.e1;
            wza[] wzaVarArr = a1bVar.b0;
            int[] iArr = a1bVar.f1;
            if ((!z || (a1bVar.d1 && nobVar.g() > 1)) && this.s.g() > 0 && !a1bVar.y0()) {
                a1bVar.w();
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (wzaVarArr != null && (wzaVar3 = wzaVarArr[0]) != null && (wzaVar4 = wzaVarArr[1]) != null && wzaVar3.h != null && wzaVar4.h != null) {
                        a1bVar.D1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    a1bVar.d1 = z2;
                } else if (a1bVar.d1) {
                    a1bVar.d1 = false;
                    iArr[1] = Math.max(2, xwa.q1);
                    if (wzaVarArr != null && (wzaVar = wzaVarArr[0]) != null && (wzaVar2 = wzaVarArr[1]) != null && wzaVar.h != null && wzaVar2.h != null) {
                        a1bVar.D1(false);
                    }
                }
                a1bVar.e1 = true;
            }
        }
    }

    public final int O() {
        a1b a1bVar = this.J;
        if (this == a1bVar.n) {
            return a1bVar.f1[0];
        }
        return a1bVar.f1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((qh7) this.s.i.get(i)).i1()));
            }
        }
        return arrayList;
    }

    public final void Q() {
        if (this.s == null) {
            return;
        }
        int O = O();
        this.s.p(Math.min(100, Math.max(1, O / 2) * O * O), false);
    }

    @Override
    public final int b() {
        int i = 0;
        if (this.s == null) {
            return 0;
        }
        int size = this.r.size();
        if (!this.s.l() || !this.J.f0()) {
            i = this.s.g();
        }
        return size + i;
    }

    @Override
    public final int d(int i) {
        return 19;
    }

    @Override
    public final int e() {
        return b();
    }

    @Override
    public void f() {
        if (this.s != null) {
            a1b a1bVar = this.J;
            if (a1bVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = cq7.w1(this.s.c).S1().E(a1bVar.c1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && vo9Var.f == 19) {
            View view = vo9Var.a;
            if (view instanceof d1b) {
                d1b d1bVar = (d1b) view;
                d1bVar.h0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    tob tobVar = (tob) arrayList.get(i);
                    d1bVar.j0 = false;
                    qh7 qh7Var = tobVar.O;
                    if (qh7Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = tobVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = tobVar.f;
                        qh7 qh7Var2 = new qh7(this.s.c, tL_storyItem);
                        tobVar.O = qh7Var2;
                        qh7Var2.m = tobVar;
                        qh7Var = qh7Var2;
                    }
                    d1bVar.k(O(), qh7Var, false);
                    d1bVar.h0 = true;
                    d1bVar.setReorder(false);
                    d1bVar.j(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    qh7 qh7Var3 = (qh7) this.s.i.get(size);
                    if (qh7Var3 != null && this.s.m(qh7Var3.i1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    d1bVar.j0 = z;
                    a1b a1bVar = this.J;
                    if (!a1bVar.o0() && !d1bVar.j0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    d1bVar.setReorder(z2);
                    d1bVar.h = a1bVar.w0();
                    d1bVar.k(O(), qh7Var3, false);
                    if (a1bVar.r1 && qh7Var3 != null) {
                        SparseArray[] sparseArrayArr = a1bVar.S0;
                        if (qh7.E0(qh7Var3.k) == a1bVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(qh7Var3.i1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        d1bVar.j(z3, true);
                    } else {
                        d1bVar.j(false, false);
                    }
                    d1bVar.l(this.y, false);
                    return;
                }
                d1bVar.j0 = false;
                d1bVar.k(O(), null, false);
                d1bVar.h0 = true;
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        vo9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof d1b) {
            ((d1b) view).h0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }
}
