package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class z32 extends p22 {
    public bv J;
    public int K;
    public js0 L;
    public uz0 M;
    public byte N;
    public tv2 O;

    @Override
    public final void N(int i, int i2) {
        int i3;
        bv bvVar = this.J;
        uz0 uz0Var = this.M;
        b32 b32Var = this.d;
        if (b32Var.m()) {
            this.N = (byte) 4;
        } else if (b32Var.o()) {
            this.N = (byte) 4;
        } else {
            this.N = (byte) 3;
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = b32Var.N0();
        int M = ((i - am.M(12.0f)) - am.M(10.0f)) / this.N;
        if (this.K != M) {
            this.K = M;
            uz0Var.f();
        }
        this.L.x1(Math.max(1, ((this.N - 1) * am.M(5.0f)) + (M * this.N)));
        ((ArrayList) uz0Var.e).size();
        b32Var.N0();
        if (b32Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M2 = i3 - am.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (bvVar.getPaddingTop() != M2) {
            bvVar.setPadding(am.M(6.0f), M2, am.M(6.0f), am.M(48.0f));
        }
    }

    @Override
    public final void T(p22 p22Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(jh6.M0(2131745313, null));
        this.L.g1(0, 0);
    }

    @Override
    public final void V() {
        this.J.C0(0);
    }

    @Override
    public int getCurrentItemTop() {
        bv bvVar = this.J;
        if (bvVar.getChildCount() <= 0) {
            bvVar.setTopGlowOffset(bvVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = bvVar.getChildAt(0);
        ie9 ie9Var = (ie9) bvVar.H(childAt);
        int top = childAt.getTop();
        int M = am.M(7.0f);
        if (top < am.M(7.0f) || ie9Var == null || ie9Var.b() != 0) {
            top = M;
        }
        bvVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return am.M(56.0f) + getListTopPadding();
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

    public void setDelegate(tv2 tv2Var) {
        this.O = tv2Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
