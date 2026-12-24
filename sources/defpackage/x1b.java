package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class x1b extends u1b {
    public final ArrayList H;
    public boolean I;
    public final a2b J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public mpb s;
    public final int w;
    public final v1b x;
    public boolean y;

    public x1b(defpackage.a2b r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x1b.<init>(a2b, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        fi7 fi7Var;
        TL_stories.StoryItem storyItem;
        mpb mpbVar = this.s;
        if (mpbVar == null || i < 0 || i >= mpbVar.i.size() || (fi7Var = (fi7) this.s.i.get(i)) == null || (storyItem = fi7Var.l) == null) {
            return null;
        }
        return xo6.e0(storyItem.date, true);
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
        mpb mpbVar;
        if (!this.h && (mpbVar = this.s) != null) {
            if (mpbVar instanceof gpb) {
                a2b a2bVar = this.J;
                TLRPC.User a2 = pq7.v1(a2bVar.k1.getCurrentAccount()).a2(Long.valueOf(a2bVar.c1));
                if (a2 != null && a2.bot && a2.bot_has_main_app && a2.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < mpbVar.i.size()) {
                fi7 fi7Var = (fi7) this.s.i.get(i);
                mpb mpbVar2 = this.s;
                if (mpbVar2.f > 0) {
                    return true;
                }
                return mpbVar2.m(fi7Var.i1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        w0b w0bVar;
        w0b w0bVar2;
        w0b w0bVar3;
        w0b w0bVar4;
        mpb mpbVar = this.s;
        if (mpbVar != null && !this.h) {
            a2b a2bVar = this.J;
            boolean z = a2bVar.e1;
            w0b[] w0bVarArr = a2bVar.b0;
            int[] iArr = a2bVar.f1;
            if ((!z || (a2bVar.d1 && mpbVar.g() > 1)) && this.s.g() > 0 && !a2bVar.y0()) {
                a2bVar.w();
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (w0bVarArr != null && (w0bVar3 = w0bVarArr[0]) != null && (w0bVar4 = w0bVarArr[1]) != null && w0bVar3.h != null && w0bVar4.h != null) {
                        a2bVar.D1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    a2bVar.d1 = z2;
                } else if (a2bVar.d1) {
                    a2bVar.d1 = false;
                    iArr[1] = Math.max(2, yxa.q1);
                    if (w0bVarArr != null && (w0bVar = w0bVarArr[0]) != null && (w0bVar2 = w0bVarArr[1]) != null && w0bVar.h != null && w0bVar2.h != null) {
                        a2bVar.D1(false);
                    }
                }
                a2bVar.e1 = true;
            }
        }
    }

    public final int O() {
        a2b a2bVar = this.J;
        if (this == a2bVar.n) {
            return a2bVar.f1[0];
        }
        return a2bVar.f1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((fi7) this.s.i.get(i)).i1()));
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
            a2b a2bVar = this.J;
            if (a2bVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = pq7.v1(this.s.c).R1().E(a2bVar.c1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && vp9Var.f == 19) {
            View view = vp9Var.a;
            if (view instanceof d2b) {
                d2b d2bVar = (d2b) view;
                d2bVar.h0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    tpb tpbVar = (tpb) arrayList.get(i);
                    d2bVar.j0 = false;
                    fi7 fi7Var = tpbVar.O;
                    if (fi7Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = tpbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = tpbVar.f;
                        fi7 fi7Var2 = new fi7(this.s.c, tL_storyItem);
                        tpbVar.O = fi7Var2;
                        fi7Var2.m = tpbVar;
                        fi7Var = fi7Var2;
                    }
                    d2bVar.k(O(), fi7Var, false);
                    d2bVar.h0 = true;
                    d2bVar.setReorder(false);
                    d2bVar.j(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    fi7 fi7Var3 = (fi7) this.s.i.get(size);
                    if (fi7Var3 != null && this.s.m(fi7Var3.i1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    d2bVar.j0 = z;
                    a2b a2bVar = this.J;
                    if (!a2bVar.o0() && !d2bVar.j0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    d2bVar.setReorder(z2);
                    d2bVar.h = a2bVar.w0();
                    d2bVar.k(O(), fi7Var3, false);
                    if (a2bVar.r1 && fi7Var3 != null) {
                        SparseArray[] sparseArrayArr = a2bVar.S0;
                        if (fi7.E0(fi7Var3.k) == a2bVar.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(fi7Var3.i1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        d2bVar.j(z3, true);
                    } else {
                        d2bVar.j(false, false);
                    }
                    d2bVar.l(this.y, false);
                    return;
                }
                d2bVar.j0 = false;
                d2bVar.k(O(), null, false);
                d2bVar.h0 = true;
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        vp9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof d2b) {
            ((d2b) view).h0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }
}
