package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class z32 extends p22 {
    public xu J;
    public int K;
    public ds0 L;
    public pz0 M;
    public byte N;
    public pv2 O;

    @Override
    public final void N(int i, int i2) {
        int i3;
        xu xuVar = this.J;
        pz0 pz0Var = this.M;
        b32 b32Var = this.d;
        if (b32Var.m()) {
            this.N = (byte) 4;
        } else if (b32Var.o()) {
            this.N = (byte) 4;
        } else {
            this.N = (byte) 3;
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = b32Var.N0();
        int M = ((i - ul.M(12.0f)) - ul.M(10.0f)) / this.N;
        if (this.K != M) {
            this.K = M;
            pz0Var.f();
        }
        this.L.x1(Math.max(1, ((this.N - 1) * ul.M(5.0f)) + (M * this.N)));
        ((ArrayList) pz0Var.e).size();
        b32Var.N0();
        if (b32Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M2 = i3 - ul.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (xuVar.getPaddingTop() != M2) {
            xuVar.setPadding(ul.M(6.0f), M2, ul.M(6.0f), ul.M(48.0f));
        }
    }

    @Override
    public final void T(p22 p22Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(fg6.M0(2131745336, null));
        this.L.g1(0, 0);
    }

    @Override
    public final void V() {
        this.J.C0(0);
    }

    @Override
    public int getCurrentItemTop() {
        xu xuVar = this.J;
        if (xuVar.getChildCount() <= 0) {
            xuVar.setTopGlowOffset(xuVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = xuVar.getChildAt(0);
        md9 md9Var = (md9) xuVar.H(childAt);
        int top = childAt.getTop();
        int M = ul.M(7.0f);
        if (top < ul.M(7.0f) || md9Var == null || md9Var.b() != 0) {
            top = M;
        }
        xuVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return ul.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.J.getPaddingTop();
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.J);
    }

    @Override
    public final int r() {
        return 1;
    }

    public void setDelegate(pv2 pv2Var) {
        this.O = pv2Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
