package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class xn8 extends rb9 {
    public final f65 i3;
    public long j3;
    public final do8 k3;

    public xn8(do8 do8Var, Context context) {
        super(context, null);
        this.k3 = do8Var;
        this.i3 = new f65(8);
    }

    @Override
    public final boolean L0(float f) {
        if (f >= this.k3.x1 + pm.m) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        do8 do8Var = this.k3;
        if (do8Var.E1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.j3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.j3 = elapsedRealtime;
            do8Var.C1 = zo6.e((float) abs, do8Var.D1, 1800.0f, do8Var.C1);
            while (true) {
                f = do8Var.C1;
                float f2 = do8Var.D1 * 2.0f;
                if (f < f2) {
                    break;
                }
                do8Var.C1 = f - f2;
            }
            do8Var.B1.setTranslate(f, 0.0f);
            do8Var.A1.setLocalMatrix(do8Var.B1);
            n1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - pm.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        f65 f65Var = this.i3;
        f65Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        f65Var.b(ave.u0(ave.c5, this.r2));
        f65Var.draw(canvas);
    }
}
