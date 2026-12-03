package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public abstract class wg1 extends psa {
    public final yg1 q0;

    public wg1(yg1 yg1Var, Context context) {
        super(context, null);
        this.q0 = yg1Var;
    }

    public final void Z(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        yg1 yg1Var = this.q0;
        if (yg1Var.w.d1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, yg1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, yg1Var.w.getY());
        yg1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = yg1Var.w.getChildCount();
            su suVar = yg1Var.w;
            if (i < childCount) {
                View childAt = suVar.getChildAt(i);
                RectF rectF2 = yg1Var.Q0;
                if (rectF != null && yg1Var.w != null && childAt != null) {
                    rectF2.set(childAt.getX(), yg1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), yg1Var.w.getY() + childAt.getY() + childAt.getHeight());
                    z = !rectF2.intersect(rectF);
                } else {
                    z = false;
                }
                if (!z) {
                    if (childAt instanceof md2) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        md2 md2Var = (md2) childAt;
                        if (md2Var.L0()) {
                            canvas.save();
                            canvas.translate(0.0f, md2Var.W);
                            md2Var.M0(canvas, true, false);
                            canvas.restore();
                        }
                        canvas.restore();
                        yg1Var.w.drawChild(canvas, childAt, uptimeMillis);
                        if (md2Var.l2()) {
                            canvas.save();
                            canvas.translate(md2Var.getX(), md2Var.getY());
                            md2Var.i1(canvas);
                            canvas.restore();
                        }
                    } else {
                        boolean z2 = childAt instanceof fm1;
                        su suVar2 = yg1Var.w;
                        if (z2) {
                            suVar2.drawChild(canvas, childAt, uptimeMillis);
                            canvas.save();
                            canvas.translate(childAt.getX(), childAt.getY());
                            ((fm1) childAt).L(canvas);
                            canvas.restore();
                        } else {
                            suVar2.drawChild(canvas, childAt, uptimeMillis);
                        }
                    }
                }
                i++;
            } else {
                suVar.getClass();
                canvas.restore();
                return;
            }
        }
    }
}
