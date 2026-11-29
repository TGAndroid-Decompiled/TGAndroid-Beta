package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public final class w42 extends g22 {
    public final t34 n;
    public final u99 r;
    public final v66 s;
    public final HorizontalScrollView w;
    public final boolean x;

    public w42(o22 o22Var, Context context, wqb wqbVar, boolean z) {
        super(o22Var, wqbVar, context);
        this.x = z;
        this.f = true;
        e eVar = o22Var.Z1;
        boolean z2 = !z ? 1 : 0;
        t34 t34Var = new t34(eVar, z2, z, false, getContext(), true, null, null, false, wqbVar, false, true);
        this.n = t34Var;
        t34Var.x0 = false;
        t34Var.H(z2, z, false, false);
        t34Var.o2 = true;
        j14 j14Var = t34Var.y;
        if (j14Var != null) {
            j14Var.setVisibility(8);
        }
        t34Var.p2 = true;
        ImageView imageView = t34Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t34Var.S2 = true;
        addView(t34Var, dve.c(-1.0f, -1));
        HorizontalScrollView w = t34Var.w(z2 ? 1 : 0);
        this.w = w;
        u99 v = t34Var.v(z2 ? 1 : 0);
        this.r = v;
        v.j(new y(this, (byte) 21));
        this.s = (v66) v.getLayoutManager();
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final void C(int r3, int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w42.C(int, int):void");
    }

    @Override
    public final void H(g22 g22Var) {
        int i;
        o22 o22Var = this.b;
        try {
            o22Var.U2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        x20 x20Var = o22Var.U2;
        if (this.x) {
            i = 2131745348;
        } else {
            i = 2131745354;
        }
        x20Var.setTitle(nd6.M0(i, null));
        this.s.g1(0, 0);
    }

    @Override
    public final void J() {
        this.r.A0(0);
    }

    @Override
    public int getCurrentItemTop() {
        u99 u99Var = this.r;
        if (u99Var.getChildCount() <= 0) {
            u99Var.setTopGlowOffset(u99Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = u99Var.getChildAt(0);
        e99 e99Var = (e99) u99Var.H(childAt);
        int top = childAt.getTop() - hm.L(36.0f);
        int L = hm.L(7.0f);
        if (top < hm.L(7.0f) || e99Var == null || e99Var.b() != 0) {
            top = L;
        }
        u99Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return hm.L(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    @Override
    public final int j() {
        return 1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    public void setDelegate(u24 u24Var) {
        this.n.setDelegate(u24Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        invalidate();
    }
}
