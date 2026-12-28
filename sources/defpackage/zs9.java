package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class zs9 extends bs9 implements Drawable.Callback {
    public final l5f c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public dm5 h0;
    public Bitmap i0;

    public zs9(ft9 ft9Var, Rect rect, int i, int i2, int i3) {
        super(ft9Var, rect, i);
        this.f0 = i2;
        this.g0 = i3;
        l5f l5fVar = new l5f();
        this.c0 = l5fVar;
        l5fVar.setCallback(this);
        l5fVar.n = ki6.M0(2131743280, null);
        l5fVar.o = ki6.M0(2131743281, null);
        l5fVar.p = ki6.M0(2131743275, null);
        l5fVar.j = new vm9(ft9Var, (byte) 8);
        int i4 = this.c;
        this.d0 = i4;
        this.e0 = l5fVar.a(i4);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.e0 + rect.bottom;
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.b0;
        if (view != null) {
            return this.c0.i.a(view, motionEvent);
        }
        return false;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    public final float j0(vd2 vd2Var) {
        int i;
        if (vd2Var != null) {
            ft9 ft9Var = this.a;
            if (ft9Var.s || ft9Var.u) {
                i = nm.Y1(Math.max(0.0f, Math.min(1.0f, vd2Var.N1)), this.V, this.T);
                return i;
            }
        }
        i = this.T;
        return i;
    }

    public final float k0(vd2 vd2Var) {
        if (vd2Var != null) {
            ft9 ft9Var = this.a;
            if (ft9Var.s || ft9Var.u) {
                return nm.V1(this.U, this.S, Math.max(0.0f, Math.min(1.0f, vd2Var.N1)));
            }
        }
        return this.S;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        l5f l5fVar = this.c0;
        l5fVar.setBounds(i, i2, this.d0 + i, this.e0 + i2);
        l5fVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
