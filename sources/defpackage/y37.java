package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class y37 extends u99 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final z37 j3;

    public y37(z37 z37Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.j3 = z37Var;
        setOnScrollListener(new wp2(this, (byte) 25));
        i(new x37(this));
    }

    @Override
    public final void n0(int i) {
        z37 z37Var = this.j3;
        z37Var.invalidate();
        z37Var.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        z37 z37Var = this.j3;
        p37 p37Var = z37Var.f;
        ax7 ax7Var = z37Var.e;
        boolean z2 = z37Var.c.t;
        boolean z3 = this.g3;
        if (!z2 ? z3 || ax7Var == null || ax7Var.e == null || !ax7Var.f || motionEvent.getY() >= ax7Var.e.getBottom() : z3 || ax7Var == null || ax7Var.e == null || !ax7Var.f || motionEvent.getY() <= ax7Var.e.getTop()) {
            if (!this.f3 && xx2.e().h(motionEvent, z37Var.b, null, this.o2)) {
                z = true;
            } else {
                z = false;
            }
            if (((p37Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && p37Var.N()) {
                if (p37Var.o0 == null) {
                    m14 m14Var = new m14(p37Var, p37Var.f, p37Var.n, p37Var.r, (byte) 1);
                    p37Var.o0 = m14Var;
                    m14Var.a();
                }
                p37Var.o0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M0;
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        z37 z37Var = this.j3;
        boolean g = z37Var.g();
        v66 currentLayoutManager = z37Var.getCurrentLayoutManager();
        if (g) {
            M0 = currentLayoutManager.K0();
        } else {
            M0 = currentLayoutManager.M0();
        }
        View m = currentLayoutManager.m(M0);
        if (m != null) {
            int top = m.getTop();
            if (g) {
                i6 = 0;
            } else {
                i6 = this.i3 - i8;
            }
            i5 = top - i6;
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (z37Var.J) {
            z37Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            z37Var.I = false;
            z37Var.J = false;
        } else if (M0 != -1 && i7 == this.h3 && i8 - this.i3 != 0) {
            z37Var.I = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            z37Var.I = false;
        }
        this.i3 = i8;
        this.h3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        z37 z37Var = this.j3;
        ax7 ax7Var = z37Var.e;
        if (ax7Var != null) {
            ax7Var.d = Integer.valueOf(size);
            tb tbVar = ax7Var.e;
            if (tbVar != null) {
                tbVar.requestLayout();
            }
        }
        float min = (int) Math.min(hm.L(126.0f), hm.q.y * 0.22f);
        z37Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        z37 z37Var = this.j3;
        ax7 ax7Var = z37Var.e;
        boolean z = z37Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && ax7Var != null && ax7Var.e != null && ax7Var.f && motionEvent.getY() > ax7Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && ax7Var != null && ax7Var.e != null && ax7Var.f && motionEvent.getY() < ax7Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void requestLayout() {
        if (this.j3.I) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        z37 z37Var = this.j3;
        z37Var.invalidate();
        z37Var.b();
    }
}
