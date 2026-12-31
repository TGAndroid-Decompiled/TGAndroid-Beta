package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class z32 extends g12 {
    public final w34 M;
    public final rb9 N;
    public final l86 O;
    public final HorizontalScrollView P;
    public final boolean Q;

    public z32(s12 s12Var, Context context, wue wueVar, boolean z) {
        super(s12Var, wueVar, context);
        this.Q = z;
        this.n = true;
        e eVar = s12Var.n1;
        boolean z2 = !z ? 1 : 0;
        w34 w34Var = new w34(eVar, z2, z, false, getContext(), true, null, null, false, wueVar, false, true);
        this.M = w34Var;
        w34Var.A0 = false;
        w34Var.G(z2, z, false, false);
        w34Var.q2 = true;
        e7 e7Var = w34Var.y;
        if (e7Var != null) {
            e7Var.setVisibility(8);
        }
        w34Var.r2 = true;
        ImageView imageView = w34Var.H;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        w34Var.U2 = true;
        addView(w34Var, g2i.c(-1.0f, -1));
        HorizontalScrollView w = w34Var.w(z2 ? 1 : 0);
        this.P = w;
        rb9 v = w34Var.v(z2 ? 1 : 0);
        this.N = v;
        v.l(new x(this, (byte) 22));
        this.O = (l86) v.getLayoutManager();
        a(v);
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final void L(int i, int i2) {
        int i3;
        s12 s12Var = this.d;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = s12Var.N0();
        if (s12Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M = i3 - pm.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = pm.M(36.0f) + M;
        rb9 rb9Var = this.N;
        if (rb9Var.getPaddingTop() != M2) {
            rb9Var.setPadding(pm.M(6.0f), M2, pm.M(6.0f), pm.M(48.0f));
        }
    }

    @Override
    public final void T(g12 g12Var) {
        int i;
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.Q) {
            i = 2131745175;
        } else {
            i = 2131745181;
        }
        setHeaderTitle(rf6.M0(i, null));
        this.O.g1(0, 0);
    }

    @Override
    public final void V() {
        this.N.E0(0);
    }

    @Override
    public int getCurrentItemTop() {
        rb9 rb9Var = this.N;
        if (rb9Var.getChildCount() <= 0) {
            rb9Var.setTopGlowOffset(rb9Var.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = rb9Var.getChildAt(0);
        bb9 bb9Var = (bb9) rb9Var.J(childAt);
        int top = childAt.getTop() - pm.M(36.0f);
        int M = pm.M(7.0f);
        if (top < pm.M(7.0f) || bb9Var == null || bb9Var.b() != 0) {
            top = M;
        }
        rb9Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return pm.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.P.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override
    public final int r() {
        return 1;
    }

    public void setDelegate(a34 a34Var) {
        this.M.setDelegate(a34Var);
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
