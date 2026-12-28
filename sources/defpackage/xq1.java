package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class xq1 extends p38 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final xa7 g;
    public final qb9 h;
    public final xa7 i;
    public final SparseIntArray j;
    public final int k;
    public final dff l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final yv1 p;

    public xq1(yv1 yv1Var, int i, SparseArray sparseArray, boolean z, List list, xa7 xa7Var, qb9 qb9Var, xa7 xa7Var2, SparseIntArray sparseIntArray, int i2, dff dffVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = yv1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = xa7Var;
        this.h = qb9Var;
        this.i = xa7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = dffVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(dff dffVar, Object obj) {
        dffVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(dff dffVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            dffVar.addView(view);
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
        Context context = dffVar.getContext();
        yv1 yv1Var = this.p;
        wv1 wv1Var = yv1Var.Na;
        i3 = ((e) yv1Var).currentAccount;
        dc9 dc9Var = new dc9(context, wv1Var, i3, this.g, reactionCount2, true);
        qb9 qb9Var = this.h;
        dc9Var.d(qb9Var.getSeenUsers());
        dc9Var.K = new ld1(this, (byte) 8);
        dc9Var.I = new y11(this, this.i, (byte) 16);
        dc9Var.H = new qo0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            dc9Var.setPredictiveCount(this.o);
            qb9Var.setSeenCallback(new px(dc9Var, (byte) 3));
        }
        dffVar.addView(dc9Var);
        sparseArray.put(i, dc9Var);
        return dc9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
