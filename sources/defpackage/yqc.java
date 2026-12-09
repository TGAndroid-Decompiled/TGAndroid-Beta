package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class yqc extends mrc {
    public boolean W;
    private final Path a0;
    public final zqc b0;

    public yqc(zqc zqcVar, Context context) {
        super(context, null);
        this.b0 = zqcVar;
        this.a0 = new Path();
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        e c0 = ((cp6) this.b0).c0();
        if (!(c0 instanceof bp6)) {
            return false;
        }
        return ((bp6) c0).X(motionEvent, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float O = bm.O(24.0f);
            RectF rectF = bm.P;
            rectF.set(0.0f, bm.m, getWidth(), getHeight());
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
    public final boolean g(MotionEvent motionEvent) {
        e c0 = ((cp6) this.b0).c0();
        if (c0 instanceof bp6) {
            return ((bp6) c0).X(motionEvent, true);
        }
        return false;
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
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void s(View view, View view2, int i, int i2) {
        this.b0.Z();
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
    public final void t() {
        bm3 bm3Var;
        zqc zqcVar = this.b0;
        cp6 cp6Var = (cp6) zqcVar;
        if (cp6Var.J != null) {
            cp6Var.u0(cp6Var.c.getCurrentPosition(), true);
            cp6Var.v0(false, 0.0f);
        }
        cp6Var.d0();
        yqc yqcVar = cp6Var.c;
        if (yqcVar != null) {
            int currentPosition = yqcVar.getCurrentPosition();
            cp6Var.i0(true);
            if (currentPosition != 3) {
                cp6Var.b0(3);
            }
            Integer num = cp6Var.M;
            if (num != null && currentPosition == cp6Var.w && (bm3Var = cp6Var.N) != null) {
                bm3Var.Q4(num.intValue());
                cp6Var.M = null;
            }
        }
        if (cp6Var.y) {
            cp6Var.y = false;
            bm.f3(new xo6(cp6Var, (byte) 7));
        }
        zqcVar.Z();
    }

    @Override
    public final void v(boolean z) {
        zqc zqcVar = this.b0;
        cp6 cp6Var = (cp6) zqcVar;
        boolean z2 = !z;
        if (cp6Var.J != null) {
            float positionAnimated = cp6Var.c.getPositionAnimated();
            cp6Var.v0(z2, positionAnimated);
            if (!z) {
                cp6Var.u0(Math.round(positionAnimated), true);
            }
        }
        cp6Var.j0();
        cp6Var.d0();
        cp6Var.b.invalidate();
        zqcVar.Z();
        zqcVar.checkSystemBarColors();
    }
}
