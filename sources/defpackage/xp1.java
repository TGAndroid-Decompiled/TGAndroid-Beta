package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class xp1 extends cz7 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final a87 g;
    public final s79 h;
    public final a87 i;
    public final SparseIntArray j;
    public final int k;
    public final hnc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final ov1 p;

    public xp1(ov1 ov1Var, int i, SparseArray sparseArray, boolean z, List list, a87 a87Var, s79 s79Var, a87 a87Var2, SparseIntArray sparseIntArray, int i2, hnc hncVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = ov1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = a87Var;
        this.h = s79Var;
        this.i = a87Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = hncVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(hnc hncVar, Object obj) {
        hncVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(hnc hncVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            hncVar.addView(view);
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
        Context context = hncVar.getContext();
        ov1 ov1Var = this.p;
        mv1 mv1Var = ov1Var.Da;
        i3 = ((e) ov1Var).currentAccount;
        f89 f89Var = new f89(context, mv1Var, i3, this.g, reactionCount2, true);
        s79 s79Var = this.h;
        f89Var.d(s79Var.getSeenUsers());
        f89Var.H = new fe1(this, (byte) 7);
        f89Var.F = new t01(this, this.i, (byte) 16);
        f89Var.E = new bn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            f89Var.setPredictiveCount(this.o);
            s79Var.setSeenCallback(new fw(f89Var, (byte) 3));
        }
        hncVar.addView(f89Var);
        sparseArray.put(i, f89Var);
        return f89Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
