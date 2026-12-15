package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class xt9 extends zs9 implements Drawable.Callback {
    public final nkc Z;
    public final int a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public uuf e0;
    public Bitmap f0;

    public xt9(du9 du9Var, Rect rect, int i, int i2, int i3) {
        super(du9Var, rect, i);
        this.c0 = i2;
        this.d0 = i3;
        nkc nkcVar = new nkc();
        this.Z = nkcVar;
        nkcVar.setCallback(this);
        nkcVar.n = ii6.M0(2131743389, null);
        nkcVar.o = ii6.M0(2131743390, null);
        nkcVar.p = ii6.M0(2131743384, null);
        nkcVar.j = new j49(du9Var, (byte) 28);
        int i4 = this.c;
        this.a0 = i4;
        this.b0 = nkcVar.a(i4);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.b0 + rect.bottom;
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view != null) {
            return this.Z.i.a(view, motionEvent);
        }
        return false;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    public final float j0(fe2 fe2Var) {
        int i;
        if (fe2Var != null) {
            du9 du9Var = this.a;
            if (du9Var.s || du9Var.u) {
                i = bm.X1(Math.max(0.0f, Math.min(1.0f, fe2Var.L1)), this.S, this.Q);
                return i;
            }
        }
        i = this.Q;
        return i;
    }

    public final float k0(fe2 fe2Var) {
        if (fe2Var != null) {
            du9 du9Var = this.a;
            if (du9Var.s || du9Var.u) {
                return bm.U1(this.R, this.P, Math.max(0.0f, Math.min(1.0f, fe2Var.L1)));
            }
        }
        return this.P;
    }

    @Override
    public final void r(Canvas canvas) {
        Rect rect = this.b;
        int i = rect.left;
        int i2 = rect.top;
        nkc nkcVar = this.Z;
        nkcVar.setBounds(i, i2, this.a0 + i, this.b0 + i2);
        nkcVar.draw(canvas);
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
