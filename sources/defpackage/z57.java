package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class z57 extends mc9 {
    public boolean f3;
    public boolean g3;
    public int h3;
    public int i3;
    public final a67 j3;

    public z57(a67 a67Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.j3 = a67Var;
        setOnScrollListener(new hq2(this, (byte) 25));
        i(new y57(this));
    }

    @Override
    public final void o0(int i) {
        a67 a67Var = this.j3;
        a67Var.invalidate();
        a67Var.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        a67 a67Var = this.j3;
        q57 q57Var = a67Var.f;
        sz7 sz7Var = a67Var.e;
        boolean z2 = a67Var.c.t;
        boolean z3 = this.g3;
        if (!z2 ? z3 || sz7Var == null || sz7Var.e == null || !sz7Var.f || motionEvent.getY() >= sz7Var.e.getBottom() : z3 || sz7Var == null || sz7Var.e == null || !sz7Var.f || motionEvent.getY() <= sz7Var.e.getTop()) {
            if (!this.f3 && py2.e().h(motionEvent, a67Var.b, null, this.o2)) {
                z = true;
            } else {
                z = false;
            }
            if (((q57Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && q57Var.N()) {
                if (q57Var.o0 == null) {
                    l24 l24Var = new l24(q57Var, q57Var.f, q57Var.n, q57Var.r, (byte) 1);
                    q57Var.o0 = l24Var;
                    l24Var.a();
                }
                q57Var.o0.b();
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
        a67 a67Var = this.j3;
        boolean g = a67Var.g();
        w86 currentLayoutManager = a67Var.getCurrentLayoutManager();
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
        if (a67Var.J) {
            a67Var.I = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            a67Var.I = false;
            a67Var.J = false;
        } else if (M0 != -1 && i7 == this.h3 && i8 - this.i3 != 0) {
            a67Var.I = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            a67Var.I = false;
        }
        this.i3 = i8;
        this.h3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        a67 a67Var = this.j3;
        sz7 sz7Var = a67Var.e;
        if (sz7Var != null) {
            sz7Var.d = Integer.valueOf(size);
            tb tbVar = sz7Var.e;
            if (tbVar != null) {
                tbVar.requestLayout();
            }
        }
        float min = (int) Math.min(pl.M(126.0f), pl.q.y * 0.22f);
        a67Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a67 a67Var = this.j3;
        sz7 sz7Var = a67Var.e;
        boolean z = a67Var.c.t;
        boolean z2 = this.g3;
        if (z) {
            if (!z2 && sz7Var != null && sz7Var.e != null && sz7Var.f && motionEvent.getY() > sz7Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && sz7Var != null && sz7Var.e != null && sz7Var.f && motionEvent.getY() < sz7Var.e.getBottom()) {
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
        a67 a67Var = this.j3;
        a67Var.invalidate();
        a67Var.b();
    }
}
