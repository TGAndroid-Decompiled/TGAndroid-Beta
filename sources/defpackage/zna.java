package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class zna extends wna {
    public final ArrayList E;
    public boolean F;
    public final coa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public tab s;
    public final int w;
    public final xna x;
    public boolean y;

    public zna(defpackage.coa r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zna.<init>(coa, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        z77 z77Var;
        TL_stories.StoryItem storyItem;
        tab tabVar = this.s;
        if (tabVar == null || i < 0 || i >= tabVar.i.size() || (z77Var = (z77) this.s.i.get(i)) == null || (storyItem = z77Var.l) == null) {
            return null;
        }
        return ue6.e0(storyItem.date, true);
    }

    @Override
    public final void I() {
        int i;
        if (this.h) {
            i = 9;
        } else {
            i = 8;
        }
        this.G.n1(i, true);
    }

    public final boolean L(int i) {
        tab tabVar;
        if (!this.h && (tabVar = this.s) != null) {
            if (tabVar instanceof nab) {
                coa coaVar = this.G;
                TLRPC.User X1 = fg7.s1(coaVar.y1.getCurrentAccount()).X1(Long.valueOf(coaVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < tabVar.i.size()) {
                z77 z77Var = (z77) this.s.i.get(i);
                tab tabVar2 = this.s;
                if (tabVar2.f > 0) {
                    return true;
                }
                return tabVar2.m(z77Var.e1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void M() {
        wma wmaVar;
        wma wmaVar2;
        wma wmaVar3;
        wma wmaVar4;
        tab tabVar = this.s;
        if (tabVar != null && !this.h) {
            coa coaVar = this.G;
            boolean z = coaVar.o1;
            wma[] wmaVarArr = coaVar.n0;
            int[] iArr = coaVar.p1;
            if ((!z || (coaVar.n1 && tabVar.g() > 1)) && this.s.g() > 0 && !coaVar.s0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (wmaVarArr != null && (wmaVar3 = wmaVarArr[0]) != null && (wmaVar4 = wmaVarArr[1]) != null && wmaVar3.h != null && wmaVar4.h != null) {
                        coaVar.z1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    coaVar.n1 = z2;
                } else if (coaVar.n1) {
                    coaVar.n1 = false;
                    iArr[1] = Math.max(2, sja.q1);
                    if (wmaVarArr != null && (wmaVar = wmaVarArr[0]) != null && (wmaVar2 = wmaVarArr[1]) != null && wmaVar.h != null && wmaVar2.h != null) {
                        coaVar.z1(false);
                    }
                }
                coaVar.o1 = true;
            }
        }
    }

    public final int N() {
        coa coaVar = this.G;
        ima imaVar = coaVar.K;
        int[] iArr = coaVar.p1;
        if (this == imaVar) {
            return iArr[0];
        }
        if (coaVar.x1(this) != -1) {
            return iArr[1];
        }
        return coaVar.t1;
    }

    public final void O() {
        if (this.s == null) {
            return;
        }
        int N = N();
        this.s.p(Math.min(100, Math.max(1, N / 2) * N * N), false);
    }

    @Override
    public final int b() {
        int i = 0;
        if (this.s == null) {
            return 0;
        }
        int size = this.r.size();
        if (!this.s.l() || !this.G.d0()) {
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
            coa coaVar = this.G;
            if (coaVar.l0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = fg7.s1(this.s.c).O1().E(coaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        M();
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && vc9Var.f == 19) {
            View view = vc9Var.a;
            if (view instanceof foa) {
                foa foaVar = (foa) view;
                foaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    zab zabVar = (zab) arrayList.get(i);
                    foaVar.g0 = false;
                    z77 z77Var = zabVar.L;
                    if (z77Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = zabVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = zabVar.f;
                        z77 z77Var2 = new z77(this.s.c, tL_storyItem);
                        zabVar.L = z77Var2;
                        z77Var2.m = zabVar;
                        z77Var = z77Var2;
                    }
                    foaVar.k(N(), z77Var, false);
                    foaVar.e0 = true;
                    foaVar.setReorder(false);
                    foaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    z77 z77Var3 = (z77) this.s.i.get(size);
                    if (z77Var3 != null && this.s.m(z77Var3.e1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    foaVar.g0 = z;
                    coa coaVar = this.G;
                    if (!coaVar.l0() && !foaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    foaVar.setReorder(z2);
                    foaVar.h = coaVar.q0();
                    foaVar.k(N(), z77Var3, false);
                    if (coaVar.F1 && z77Var3 != null) {
                        SparseArray[] sparseArrayArr = coaVar.c1;
                        if (z77.B0(z77Var3.k) == coaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(z77Var3.e1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        foaVar.i(z3, true);
                    } else {
                        foaVar.i(false, false);
                    }
                    foaVar.l(this.y, false);
                    return;
                }
                foaVar.g0 = false;
                foaVar.k(N(), null, false);
                foaVar.e0 = true;
            }
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        vc9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof foa) {
            ((foa) view).e0 = true;
        }
        return x;
    }

    public zna(coa coaVar, Context context, boolean z) {
        this(coaVar, context, 0, z);
    }
}
