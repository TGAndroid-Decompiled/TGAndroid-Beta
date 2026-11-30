package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class ykc extends mlc {
    public boolean W;
    private final Path a0;
    public final zkc b0;

    public ykc(zkc zkcVar, Context context) {
        super(context, null);
        this.b0 = zkcVar;
        this.a0 = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float O = gl.O(24.0f);
            RectF rectF = gl.P;
            rectF.set(0.0f, gl.m, getWidth(), getHeight());
            this.a0.addRoundRect(rectF, O, O, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.a0);
        }
        super.dispatchDraw(canvas);
        if (this.W) {
            canvas.restore();
        }
    }

    @Override
    public final boolean f(MotionEvent motionEvent) {
        e a0 = ((kk6) this.b0).a0();
        if (!(a0 instanceof jk6)) {
            return false;
        }
        return ((jk6) a0).V(motionEvent, false);
    }

    @Override
    public float getAvailableTranslationX() {
        return getMeasuredWidth();
    }

    @Override
    public long getManualScrollDuration() {
        return 320L;
    }

    @Override
    public final boolean i(MotionEvent motionEvent) {
        e a0 = ((kk6) this.b0).a0();
        if (a0 instanceof jk6) {
            return ((jk6) a0).V(motionEvent, true);
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    public void setTabletLayout(boolean z) {
        if (this.W == z) {
            return;
        }
        this.W = z;
        invalidate();
    }

    @Override
    public final void t(View view, View view2, int i, int i2) {
        this.b0.X();
    }

    @Override
    public final void v() {
        dk3 dk3Var;
        zkc zkcVar = this.b0;
        kk6 kk6Var = (kk6) zkcVar;
        if (kk6Var.J != null) {
            kk6Var.s0(kk6Var.c.getCurrentPosition(), true);
            kk6Var.t0(false, 0.0f);
        }
        kk6Var.b0();
        ykc ykcVar = kk6Var.c;
        if (ykcVar != null) {
            int currentPosition = ykcVar.getCurrentPosition();
            kk6Var.g0(true);
            if (currentPosition != 3) {
                kk6Var.Z(3);
            }
            Integer num = kk6Var.M;
            if (num != null && currentPosition == kk6Var.w && (dk3Var = kk6Var.N) != null) {
                dk3Var.P4(num.intValue());
                kk6Var.M = null;
            }
        }
        if (kk6Var.y) {
            kk6Var.y = false;
            gl.d3(new fk6(kk6Var, (byte) 6));
        }
        zkcVar.X();
    }

    @Override
    public final void x(boolean z) {
        zkc zkcVar = this.b0;
        kk6 kk6Var = (kk6) zkcVar;
        boolean z2 = !z;
        if (kk6Var.J != null) {
            float positionAnimated = kk6Var.c.getPositionAnimated();
            kk6Var.t0(z2, positionAnimated);
            if (!z) {
                kk6Var.s0(Math.round(positionAnimated), true);
            }
        }
        kk6Var.h0();
        kk6Var.b0();
        kk6Var.b.invalidate();
        zkcVar.X();
        zkcVar.checkSystemBarColors();
    }
}
