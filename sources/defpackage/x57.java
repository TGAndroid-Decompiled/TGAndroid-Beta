package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class x57 extends lc9 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final y57 j3;

    public x57(y57 y57Var, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.j3 = y57Var;
        setOnScrollListener(new gq2(this, (byte) 25));
        i(new w57(this));
    }

    @Override
    public final void o0(int i) {
        y57 y57Var = this.j3;
        y57Var.invalidate();
        y57Var.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        y57 y57Var = this.j3;
        o57 o57Var = y57Var.f;
        rz7 rz7Var = y57Var.e;
        boolean z2 = y57Var.c.t;
        boolean z3 = this.g3;
        if (!z2 ? z3 || rz7Var == null || rz7Var.e == null || !rz7Var.f || motionEvent.getY() >= rz7Var.e.getBottom() : z3 || rz7Var == null || rz7Var.e == null || !rz7Var.f || motionEvent.getY() <= rz7Var.e.getTop()) {
            if (!this.f3 && oy2.e().h(motionEvent, y57Var.b, null, this.o2)) {
                z = true;
            } else {
                z = false;
            }
            if (((o57Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && o57Var.N()) {
                if (o57Var.o0 == null) {
                    k24 k24Var = new k24(o57Var, o57Var.f, o57Var.n, o57Var.r, (byte) 1);
                    o57Var.o0 = k24Var;
                    k24Var.a();
                }
                o57Var.o0.b();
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
        y57 y57Var = this.j3;
        boolean g = y57Var.g();
        u86 currentLayoutManager = y57Var.getCurrentLayoutManager();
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
        if (y57Var.J) {
            y57Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            y57Var.I = false;
            y57Var.J = false;
        } else if (M0 != -1 && i7 == this.h3 && i8 - this.i3 != 0) {
            y57Var.I = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            y57Var.I = false;
        }
        this.i3 = i8;
        this.h3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        y57 y57Var = this.j3;
        rz7 rz7Var = y57Var.e;
        if (rz7Var != null) {
            rz7Var.d = Integer.valueOf(size);
            tb tbVar = rz7Var.e;
            if (tbVar != null) {
                tbVar.requestLayout();
            }
        }
        float min = (int) Math.min(ol.M(126.0f), ol.q.y * 0.22f);
        y57Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        y57 y57Var = this.j3;
        rz7 rz7Var = y57Var.e;
        boolean z = y57Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && rz7Var != null && rz7Var.e != null && rz7Var.f && motionEvent.getY() > rz7Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && rz7Var != null && rz7Var.e != null && rz7Var.f && motionEvent.getY() < rz7Var.e.getBottom()) {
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
        y57 y57Var = this.j3;
        y57Var.invalidate();
        y57Var.b();
    }
}
