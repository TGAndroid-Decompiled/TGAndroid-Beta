package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class w52 extends m42 {
    public ew M;
    public int N;
    public u52 O;
    public h11 P;
    public byte Q;
    public my2 R;

    @Override
    public final void M(int i, int i2) {
        int i3;
        ew ewVar = this.M;
        h11 h11Var = this.P;
        y42 y42Var = this.d;
        if (y42Var.m()) {
            this.Q = (byte) 4;
        } else if (y42Var.o()) {
            this.Q = (byte) 4;
        } else {
            this.Q = (byte) 3;
        }
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = y42Var.N0();
        int M = ((i - cn.M(12.0f)) - cn.M(10.0f)) / this.Q;
        if (this.N != M) {
            this.N = M;
            h11Var.f();
        }
        this.O.x1(Math.max(1, ((this.Q - 1) * cn.M(5.0f)) + (M * this.Q)));
        ((ArrayList) h11Var.e).size();
        y42Var.N0();
        if (y42Var.l()) {
            i3 = (int) (i2 / 3.5f);
        } else {
            i3 = (i2 / 5) << 1;
        }
        int M2 = i3 - cn.M(52.0f);
        if (M2 < 0) {
            M2 = 0;
        }
        if (ewVar.getPaddingTop() != M2) {
            ewVar.setPadding(cn.M(6.0f), M2, cn.M(6.0f), cn.M(48.0f));
        }
    }

    @Override
    public final void T(m42 m42Var) {
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(uo6.M0(2131745219, null));
        this.O.g1(0, 0);
    }

    @Override
    public final void V() {
        this.M.E0(0);
    }

    @Override
    public int getCurrentItemTop() {
        ew ewVar = this.M;
        if (ewVar.getChildCount() <= 0) {
            ewVar.setTopGlowOffset(ewVar.getPaddingTop());
            return Integer.MAX_VALUE;
        }
        View childAt = ewVar.getChildAt(0);
        en9 en9Var = (en9) ewVar.J(childAt);
        int top = childAt.getTop();
        int M = cn.M(7.0f);
        if (top < cn.M(7.0f) || en9Var == null || en9Var.b() != 0) {
            top = M;
        }
        ewVar.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return cn.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.M.getPaddingTop();
    }

    @Override
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override
    public final int r() {
        return 1;
    }

    public void setDelegate(my2 my2Var) {
        this.R = my2Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
