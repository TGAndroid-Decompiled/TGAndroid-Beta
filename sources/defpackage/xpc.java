package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
public final class xpc extends mqc {
    public boolean W;
    private final Path a0;
    public final ypc b0;

    public xpc(ypc ypcVar, Context context) {
        super(context, null);
        this.b0 = ypcVar;
        this.a0 = new Path();
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        e c0 = ((qn6) this.b0).c0();
        if (!(c0 instanceof pn6)) {
            return false;
        }
        return ((pn6) c0).X(motionEvent, false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float O = pl.O(24.0f);
            RectF rectF = pl.P;
            rectF.set(0.0f, pl.m, getWidth(), getHeight());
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
        e c0 = ((qn6) this.b0).c0();
        if (c0 instanceof pn6) {
            return ((pn6) c0).X(motionEvent, true);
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
        rl3 rl3Var;
        ypc ypcVar = this.b0;
        qn6 qn6Var = (qn6) ypcVar;
        if (qn6Var.J != null) {
            qn6Var.u0(qn6Var.c.getCurrentPosition(), true);
            qn6Var.v0(false, 0.0f);
        }
        qn6Var.d0();
        xpc xpcVar = qn6Var.c;
        if (xpcVar != null) {
            int currentPosition = xpcVar.getCurrentPosition();
            qn6Var.i0(true);
            if (currentPosition != 3) {
                qn6Var.b0(3);
            }
            Integer num = qn6Var.M;
            if (num != null && currentPosition == qn6Var.w && (rl3Var = qn6Var.N) != null) {
                rl3Var.Q4(num.intValue());
                qn6Var.M = null;
            }
        }
        if (qn6Var.y) {
            qn6Var.y = false;
            pl.e3(new ln6(qn6Var, (byte) 7));
        }
        ypcVar.Z();
    }

    @Override
    public final void v(boolean z) {
        ypc ypcVar = this.b0;
        qn6 qn6Var = (qn6) ypcVar;
        boolean z2 = !z;
        if (qn6Var.J != null) {
            float positionAnimated = qn6Var.c.getPositionAnimated();
            qn6Var.v0(z2, positionAnimated);
            if (!z) {
                qn6Var.u0(Math.round(positionAnimated), true);
            }
        }
        qn6Var.j0();
        qn6Var.d0();
        qn6Var.b.invalidate();
        ypcVar.Z();
        ypcVar.checkSystemBarColors();
    }
}
