package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class zq1 extends i58 {
    public final int c;
    public final SparseArray d;
    public final boolean e;
    public final List f;
    public final dc7 g;
    public final jd9 h;
    public final dc7 i;
    public final SparseIntArray j;
    public final int k;
    public final ajf l;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final int[] n;
    public final int o;
    public final yv1 p;

    public zq1(yv1 yv1Var, int i, SparseArray sparseArray, boolean z, List list, dc7 dc7Var, jd9 jd9Var, dc7 dc7Var2, SparseIntArray sparseIntArray, int i2, ajf ajfVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = yv1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = dc7Var;
        this.h = jd9Var;
        this.i = dc7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = ajfVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override
    public final void a(ajf ajfVar, Object obj) {
        ajfVar.removeView((View) obj);
    }

    @Override
    public final int b() {
        return this.c;
    }

    @Override
    public final Object e(ajf ajfVar, int i) {
        int i2;
        TLRPC.ReactionCount reactionCount;
        int i3;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            ajfVar.addView(view);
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
        Context context = ajfVar.getContext();
        yv1 yv1Var = this.p;
        wv1 wv1Var = yv1Var.Na;
        i3 = ((e) yv1Var).currentAccount;
        vd9 vd9Var = new vd9(context, wv1Var, i3, this.g, reactionCount2, true);
        jd9 jd9Var = this.h;
        vd9Var.d(jd9Var.getSeenUsers());
        vd9Var.K = new md1(this, (byte) 8);
        vd9Var.I = new z11(this, this.i, (byte) 16);
        vd9Var.H = new qo0(this.j, i, this.k, this.l, this.m, this.n);
        if (i2 < 0) {
            vd9Var.setPredictiveCount(this.o);
            jd9Var.setSeenCallback(new px(vd9Var, (byte) 3));
        }
        ajfVar.addView(vd9Var);
        sparseArray.put(i, vd9Var);
        return vd9Var;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
