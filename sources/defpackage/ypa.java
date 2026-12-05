package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class ypa extends vpa {
    public final ArrayList E;
    public boolean F;
    public final bqa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public fdb s;
    public final int w;
    public final wpa x;
    public boolean y;

    public ypa(defpackage.bqa r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ypa.<init>(bqa, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        e97 e97Var;
        TL_stories.StoryItem storyItem;
        fdb fdbVar = this.s;
        if (fdbVar == null || i < 0 || i >= fdbVar.i.size() || (e97Var = (e97) this.s.i.get(i)) == null || (storyItem = e97Var.l) == null) {
            return null;
        }
        return ag6.e0(storyItem.date, true);
    }

    @Override
    public final void I() {
        int i;
        if (this.h) {
            i = 9;
        } else {
            i = 8;
        }
        this.G.r1(i, true);
    }

    public final boolean M(int i) {
        fdb fdbVar;
        if (!this.h && (fdbVar = this.s) != null) {
            if (fdbVar instanceof zcb) {
                bqa bqaVar = this.G;
                TLRPC.User X1 = kh7.s1(bqaVar.y1.getCurrentAccount()).X1(Long.valueOf(bqaVar.m1));
                if (X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < fdbVar.i.size()) {
                e97 e97Var = (e97) this.s.i.get(i);
                fdb fdbVar2 = this.s;
                if (fdbVar2.f > 0) {
                    return true;
                }
                return fdbVar2.m(e97Var.f1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        xoa xoaVar;
        xoa xoaVar2;
        xoa xoaVar3;
        xoa xoaVar4;
        fdb fdbVar = this.s;
        if (fdbVar != null && !this.h) {
            bqa bqaVar = this.G;
            boolean z = bqaVar.o1;
            xoa[] xoaVarArr = bqaVar.n0;
            int[] iArr = bqaVar.p1;
            if ((!z || (bqaVar.n1 && fdbVar.g() > 1)) && this.s.g() > 0 && !bqaVar.w0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (xoaVarArr != null && (xoaVar3 = xoaVarArr[0]) != null && (xoaVar4 = xoaVarArr[1]) != null && xoaVar3.h != null && xoaVar4.h != null) {
                        bqaVar.E1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    bqaVar.n1 = z2;
                } else if (bqaVar.n1) {
                    bqaVar.n1 = false;
                    iArr[1] = Math.max(2, tla.p1);
                    if (xoaVarArr != null && (xoaVar = xoaVarArr[0]) != null && (xoaVar2 = xoaVarArr[1]) != null && xoaVar.h != null && xoaVar2.h != null) {
                        bqaVar.E1(false);
                    }
                }
                bqaVar.o1 = true;
            }
        }
    }

    public final int O() {
        bqa bqaVar = this.G;
        joa joaVar = bqaVar.K;
        int[] iArr = bqaVar.p1;
        if (this == joaVar) {
            return iArr[0];
        }
        if (bqaVar.C1(this) != -1) {
            return iArr[1];
        }
        return bqaVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((e97) this.s.i.get(i)).f1()));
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
        if (!this.s.l() || !this.G.f0()) {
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
            bqa bqaVar = this.G;
            if (bqaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = kh7.s1(this.s.c).O1().E(bqaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && ue9Var.f == 19) {
            View view = ue9Var.a;
            if (view instanceof fqa) {
                fqa fqaVar = (fqa) view;
                fqaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    ldb ldbVar = (ldb) arrayList.get(i);
                    fqaVar.g0 = false;
                    e97 e97Var = ldbVar.L;
                    if (e97Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = ldbVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = ldbVar.f;
                        e97 e97Var2 = new e97(this.s.c, tL_storyItem);
                        ldbVar.L = e97Var2;
                        e97Var2.m = ldbVar;
                        e97Var = e97Var2;
                    }
                    fqaVar.k(O(), e97Var, false);
                    fqaVar.e0 = true;
                    fqaVar.setReorder(false);
                    fqaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    e97 e97Var3 = (e97) this.s.i.get(size);
                    if (e97Var3 != null && this.s.m(e97Var3.f1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    fqaVar.g0 = z;
                    bqa bqaVar = this.G;
                    if (!bqaVar.o0() && !fqaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    fqaVar.setReorder(z2);
                    fqaVar.h = bqaVar.u0();
                    fqaVar.k(O(), e97Var3, false);
                    if (bqaVar.F1 && e97Var3 != null) {
                        SparseArray[] sparseArrayArr = bqaVar.c1;
                        if (e97.B0(e97Var3.k) == bqaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(e97Var3.f1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        fqaVar.i(z3, true);
                    } else {
                        fqaVar.i(false, false);
                    }
                    fqaVar.l(this.y, false);
                    return;
                }
                fqaVar.g0 = false;
                fqaVar.k(O(), null, false);
                fqaVar.e0 = true;
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        ue9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof fqa) {
            ((fqa) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }

    public ypa(bqa bqaVar, Context context, boolean z) {
        this(bqaVar, context, 0, z);
    }
}
