package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class xp1 extends dz7 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final z77 g;
    public final t79 h;
    public final z77 i;
    public final SparseIntArray j;
    public final int k;
    public final lnc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final ov1 p;

    public xp1(ov1 ov1Var, int i, SparseArray sparseArray, boolean z, List list, z77 z77Var, t79 t79Var, z77 z77Var2, SparseIntArray sparseIntArray, int i2, lnc lncVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = ov1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = z77Var;
        this.h = t79Var;
        this.i = z77Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = lncVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(lnc lncVar, Object obj) {
        lncVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(lnc lncVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            lncVar.addView(view);
            return view;
        }
        if (this.e) {
            i2 = i - 1;
        } else {
            i2 = i;
        }
        if (i2 >= 0) {
            reactionCount = (TLRPC.ReactionCount) this.f.get(i2);
        } else {
            reactionCount = null;
        }
        TLRPC.ReactionCount reactionCount2 = reactionCount;
        Context context = lncVar.getContext();
        ov1 ov1Var = this.p;
        mv1 mv1Var = ov1Var.Da;
        i3 = ((e) ov1Var).currentAccount;
        g89 g89Var = new g89(context, mv1Var, i3, this.g, reactionCount2, true);
        t79 t79Var = this.h;
        g89Var.d(t79Var.getSeenUsers());
        g89Var.H = new fe1(this, (byte) 7);
        g89Var.F = new t01(this, this.i, (byte) 16);
        g89Var.E = new bn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            g89Var.setPredictiveCount(this.o);
            t79Var.setSeenCallback(new fw(g89Var, (byte) 3));
        }
        lncVar.addView(g89Var);
        sparseArray.put(i, g89Var);
        return g89Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
