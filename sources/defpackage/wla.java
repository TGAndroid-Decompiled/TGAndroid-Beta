package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class wla extends tla {
    public final ArrayList E;
    public boolean F;
    public final zla G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public s8b s;
    public final int w;
    public final ula x;
    public boolean y;

    public wla(defpackage.zla r20, android.content.Context r21, int r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wla.<init>(zla, android.content.Context, int, boolean):void");
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        s67 s67Var;
        TL_stories.StoryItem storyItem;
        s8b s8bVar = this.s;
        if (s8bVar == null || i < 0 || i >= s8bVar.i.size() || (s67Var = (s67) this.s.i.get(i)) == null || (storyItem = s67Var.l) == null) {
            return null;
        }
        return nd6.e0(storyItem.date, true);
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

    public final boolean M(int i) {
        s8b s8bVar;
        if (!this.h && (s8bVar = this.s) != null) {
            if (s8bVar instanceof m8b) {
                zla zlaVar = this.G;
                TLRPC.User Y1 = ye7.t1(zlaVar.y1.getCurrentAccount()).Y1(Long.valueOf(zlaVar.m1));
                if (Y1 != null && Y1.bot && Y1.bot_has_main_app && Y1.bot_can_edit) {
                    return true;
                }
                return false;
            } else if (i >= 0 && i < s8bVar.i.size()) {
                s67 s67Var = (s67) this.s.i.get(i);
                s8b s8bVar2 = this.s;
                if (s8bVar2.f > 0) {
                    return true;
                }
                return s8bVar2.m(s67Var.e1());
            } else {
                return false;
            }
        }
        return false;
    }

    public final void N() {
        uka ukaVar;
        uka ukaVar2;
        uka ukaVar3;
        uka ukaVar4;
        s8b s8bVar = this.s;
        if (s8bVar != null && !this.h) {
            zla zlaVar = this.G;
            boolean z = zlaVar.o1;
            uka[] ukaVarArr = zlaVar.n0;
            int[] iArr = zlaVar.p1;
            if ((!z || (zlaVar.n1 && s8bVar.g() > 1)) && this.s.g() > 0 && !zlaVar.s0()) {
                boolean z2 = false;
                if (this.s.g() < 5) {
                    iArr[1] = this.s.g();
                    if (ukaVarArr != null && (ukaVar3 = ukaVarArr[0]) != null && (ukaVar4 = ukaVarArr[1]) != null && ukaVar3.h != null && ukaVar4.h != null) {
                        zlaVar.z1(false);
                    }
                    if (iArr[1] == 1) {
                        z2 = true;
                    }
                    zlaVar.n1 = z2;
                } else if (zlaVar.n1) {
                    zlaVar.n1 = false;
                    iArr[1] = Math.max(2, rha.q1);
                    if (ukaVarArr != null && (ukaVar = ukaVarArr[0]) != null && (ukaVar2 = ukaVarArr[1]) != null && ukaVar.h != null && ukaVar2.h != null) {
                        zlaVar.z1(false);
                    }
                }
                zlaVar.o1 = true;
            }
        }
    }

    public final int O() {
        zla zlaVar = this.G;
        gka gkaVar = zlaVar.K;
        int[] iArr = zlaVar.p1;
        if (this == gkaVar) {
            return iArr[0];
        }
        if (zlaVar.x1(this) != -1) {
            return iArr[1];
        }
        return zlaVar.t1;
    }

    public final void P() {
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
            zla zlaVar = this.G;
            if (zlaVar.l0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = ye7.t1(this.s.c).P1().E(zlaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        if (this.s != null && xa9Var.f == 19) {
            View view = xa9Var.a;
            if (view instanceof dma) {
                dma dmaVar = (dma) view;
                dmaVar.e0 = true;
                ArrayList arrayList = this.r;
                if (i >= 0 && i < arrayList.size()) {
                    y8b y8bVar = (y8b) arrayList.get(i);
                    dmaVar.g0 = false;
                    s67 s67Var = y8bVar.L;
                    if (s67Var == null) {
                        TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                        long j = y8bVar.a;
                        int i2 = (int) (j ^ (j >>> 32));
                        tL_storyItem.messageId = i2;
                        tL_storyItem.id = i2;
                        tL_storyItem.attachPath = y8bVar.f;
                        s67 s67Var2 = new s67(this.s.c, tL_storyItem);
                        y8bVar.L = s67Var2;
                        s67Var2.m = y8bVar;
                        s67Var = s67Var2;
                    }
                    dmaVar.k(O(), s67Var, false);
                    dmaVar.e0 = true;
                    dmaVar.setReorder(false);
                    dmaVar.i(false, false);
                    return;
                }
                int size = i - arrayList.size();
                if (size >= 0 && size < this.s.i.size()) {
                    s67 s67Var3 = (s67) this.s.i.get(size);
                    if (s67Var3 != null && this.s.m(s67Var3.e1())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dmaVar.g0 = z;
                    zla zlaVar = this.G;
                    if (!zlaVar.l0() && !dmaVar.g0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    dmaVar.setReorder(z2);
                    dmaVar.h = zlaVar.q0();
                    dmaVar.k(O(), s67Var3, false);
                    if (zlaVar.F1 && s67Var3 != null) {
                        SparseArray[] sparseArrayArr = zlaVar.c1;
                        if (s67.B0(s67Var3.k) == zlaVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(s67Var3.e1()) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        dmaVar.i(z3, true);
                    } else {
                        dmaVar.i(false, false);
                    }
                    dmaVar.l(this.y, false);
                    return;
                }
                dmaVar.g0 = false;
                dmaVar.k(O(), null, false);
                dmaVar.e0 = true;
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        xa9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof dma) {
            ((dma) view).e0 = true;
        }
        return x;
    }

    @Override
    public final int L(int i) {
        return i;
    }

    public wla(zla zlaVar, Context context, boolean z) {
        this(zlaVar, context, 0, z);
    }
}
