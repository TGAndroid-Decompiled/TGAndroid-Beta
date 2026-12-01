package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class xp1 extends zy7 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final z77 g;
    public final p79 h;
    public final z77 i;
    public final SparseIntArray j;
    public final int k;
    public final enc l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final ov1 p;

    public xp1(ov1 ov1Var, int i, SparseArray sparseArray, boolean z, List list, z77 z77Var, p79 p79Var, z77 z77Var2, SparseIntArray sparseIntArray, int i2, enc encVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = ov1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = z77Var;
        this.h = p79Var;
        this.i = z77Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = encVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(enc encVar, Object obj) {
        encVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(enc encVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            encVar.addView(view);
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
        Context context = encVar.getContext();
        ov1 ov1Var = this.p;
        mv1 mv1Var = ov1Var.Da;
        i3 = ((e) ov1Var).currentAccount;
        c89 c89Var = new c89(context, mv1Var, i3, this.g, reactionCount2, true);
        p79 p79Var = this.h;
        c89Var.d(p79Var.getSeenUsers());
        c89Var.H = new fe1(this, (byte) 7);
        c89Var.F = new t01(this, this.i, (byte) 16);
        c89Var.E = new bn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            c89Var.setPredictiveCount(this.o);
            p79Var.setSeenCallback(new fw(c89Var, (byte) 3));
        }
        encVar.addView(c89Var);
        sparseArray.put(i, c89Var);
        return c89Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
