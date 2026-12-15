package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class z32 extends p22 {
    public cv J;
    public int K;
    public js0 L;
    public uz0 M;
    public byte N;
    public fw2 O;

    @Override
    public final void O(int i, int i2) {
        int i3;
        cv cvVar = this.J;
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
        int M = ((i - bm.M(12.0f)) - bm.M(10.0f)) / this.N;
        if (this.K != M) {
            this.K = M;
            uz0Var.f();
        }
        this.L.x1(Math.max(1, ((this.N - 1) * bm.M(5.0f)) + (M * this.N)));
        ((ArrayList) uz0Var.e).size();
        b32Var.N0();
        if (b32Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M2 = i3 - bm.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (cvVar.getPaddingTop() != M2) {
            cvVar.setPadding(bm.M(6.0f), M2, bm.M(6.0f), bm.M(48.0f));
        }
    }

    @Override
    public final void U(p22 p22Var) {
        try {
            this.d.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(ii6.M0(2131745297, null));
        this.L.g1(0, 0);
    }

    @Override
    public final void W() {
        this.J.D0(0);
    }

    @Override
    public int getCurrentItemTop() {
        cv cvVar = this.J;
        if (cvVar.getChildCount() <= 0) {
            cvVar.setTopGlowOffset(cvVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = cvVar.getChildAt(0);
        of9 of9Var = (of9) cvVar.I(childAt);
        int top = childAt.getTop();
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || of9Var == null || of9Var.b() != 0) {
            top = M;
        }
        cvVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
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

    public void setDelegate(fw2 fw2Var) {
        this.O = fw2Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
