package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class zo9 extends bo9 implements Drawable.Callback {
    public final ghf c0;
    public final int d0;
    public final int e0;
    public final int f0;
    public final int g0;
    public ojh h0;
    public Bitmap i0;

    public zo9(fp9 fp9Var, Rect rect, int i, int i2, int i3) {
        super(fp9Var, rect, i);
        this.f0 = i2;
        this.g0 = i3;
        ghf ghfVar = new ghf();
        this.c0 = ghfVar;
        ghfVar.setCallback(this);
        ghfVar.n = rf6.M0(2131743244, null);
        ghfVar.o = rf6.M0(2131743245, null);
        ghfVar.p = rf6.M0(2131743239, null);
        ghfVar.j = new jj9(fp9Var, (byte) 7);
        int i4 = this.c;
        this.d0 = i4;
        this.e0 = ghfVar.a(i4);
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

    public final float j0(nc2 nc2Var) {
        int i;
        if (nc2Var != null) {
            fp9 fp9Var = this.a;
            if (fp9Var.s || fp9Var.u) {
                i = pm.Y1(Math.max(0.0f, Math.min(1.0f, nc2Var.N1)), this.V, this.T);
                return i;
            }
        }
        i = this.T;
        return i;
    }

    public final float k0(nc2 nc2Var) {
        if (nc2Var != null) {
            fp9 fp9Var = this.a;
            if (fp9Var.s || fp9Var.u) {
                return pm.V1(this.U, this.S, Math.max(0.0f, Math.min(1.0f, nc2Var.N1)));
            }
        }
        return this.S;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        ghf ghfVar = this.c0;
        ghfVar.setBounds(i, i2, this.d0 + i, this.e0 + i2);
        ghfVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
