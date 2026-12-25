package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public abstract class wi1 extends j5b {
    public final yi1 a0;

    public wi1(yi1 yi1Var, Context context) {
        super(context, null);
        this.a0 = yi1Var;
    }

    public final void R(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        yi1 yi1Var = this.a0;
        if (yi1Var.w.f1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, yi1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, yi1Var.w.getY());
        yi1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = yi1Var.w.getChildCount();
            ew ewVar = yi1Var.w;
            if (i < childCount) {
                View childAt = ewVar.getChildAt(i);
                RectF rectF2 = yi1Var.T0;
                if (rectF != null && yi1Var.w != null && childAt != null) {
                    rectF2.set(childAt.getX(), yi1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), yi1Var.w.getY() + childAt.getY() + childAt.getHeight());
                    z = !rectF2.intersect(rectF);
                } else {
                    z = false;
                }
                if (!z) {
                    if (childAt instanceof dg2) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        dg2 dg2Var = (dg2) childAt;
                        if (dg2Var.M0()) {
                            canvas.save();
                            canvas.translate(0.0f, dg2Var.c0);
                            dg2Var.N0(canvas, true, false);
                            canvas.restore();
                        }
                        canvas.restore();
                        yi1Var.w.drawChild(canvas, childAt, uptimeMillis);
                        if (dg2Var.s2()) {
                            canvas.save();
                            canvas.translate(dg2Var.getX(), dg2Var.getY());
                            dg2Var.j1(canvas);
                            canvas.restore();
                        }
                    } else {
                        boolean z2 = childAt instanceof do1;
                        ew ewVar2 = yi1Var.w;
                        if (z2) {
                            ewVar2.drawChild(canvas, childAt, uptimeMillis);
                            canvas.save();
                            canvas.translate(childAt.getX(), childAt.getY());
                            ((do1) childAt).I(canvas);
                            canvas.restore();
                        } else {
                            ewVar2.drawChild(canvas, childAt, uptimeMillis);
                        }
                    }
                }
                i++;
            } else {
                ewVar.getClass();
                canvas.restore();
                return;
            }
        }
    }
}
