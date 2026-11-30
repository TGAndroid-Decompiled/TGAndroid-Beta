package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public abstract class wf1 extends rqa {
    public final yf1 m0;

    public wf1(yf1 yf1Var, Context context) {
        super(context, null);
        this.m0 = yf1Var;
    }

    public final void X(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        yf1 yf1Var = this.m0;
        if (yf1Var.w.c1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, yf1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, yf1Var.w.getY());
        yf1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = yf1Var.w.getChildCount();
            fu fuVar = yf1Var.w;
            if (i < childCount) {
                View childAt = fuVar.getChildAt(i);
                RectF rectF2 = yf1Var.Q0;
                if (rectF != null && yf1Var.w != null && childAt != null) {
                    rectF2.set(childAt.getX(), yf1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), yf1Var.w.getY() + childAt.getY() + childAt.getHeight());
                    z = !rectF2.intersect(rectF);
                } else {
                    z = false;
                }
                if (!z) {
                    if (childAt instanceof fc2) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        fc2 fc2Var = (fc2) childAt;
                        if (fc2Var.L0()) {
                            canvas.save();
                            canvas.translate(0.0f, fc2Var.W);
                            fc2Var.M0(canvas, true, false);
                            canvas.restore();
                        }
                        canvas.restore();
                        yf1Var.w.drawChild(canvas, childAt, uptimeMillis);
                        if (fc2Var.l2()) {
                            canvas.save();
                            canvas.translate(fc2Var.getX(), fc2Var.getY());
                            fc2Var.i1(canvas);
                            canvas.restore();
                        }
                    } else {
                        boolean z2 = childAt instanceof fl1;
                        fu fuVar2 = yf1Var.w;
                        if (z2) {
                            fuVar2.drawChild(canvas, childAt, uptimeMillis);
                            canvas.save();
                            canvas.translate(childAt.getX(), childAt.getY());
                            ((fl1) childAt).K(canvas);
                            canvas.restore();
                        } else {
                            fuVar2.drawChild(canvas, childAt, uptimeMillis);
                        }
                    }
                }
                i++;
            } else {
                fuVar.getClass();
                canvas.restore();
                return;
            }
        }
    }
}
