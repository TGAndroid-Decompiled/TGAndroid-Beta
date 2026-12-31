package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
public final class ym0 extends t3h {
    public final Paint a = new Paint(1);
    public final Paint b;
    public final cn0 c;

    public ym0(cn0 cn0Var) {
        this.c = cn0Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(0);
    }

    @Override
    public final void b(Canvas canvas, b45 b45Var) {
        boolean z;
        cn0 cn0Var = this.c;
        bn0 bn0Var = cn0Var.V;
        int i = cn0Var.c;
        if (i != 0) {
            int q1 = ave.q1(i / 255.0f, cn0Var.y);
            if (Color.alpha(cn0Var.x) > 0 && i == 255) {
                float f = cn0Var.a0;
                if (f > 0.0f) {
                    float f2 = cn0Var.Y;
                    float f3 = cn0Var.Z;
                    int q12 = ave.q1(f, cn0Var.x);
                    Paint paint = this.b;
                    paint.setShadowLayer(f2, 0.0f, f3, q12);
                    bn0Var.d(canvas, paint, cn0Var.X);
                }
            }
            Rect rect = bn0Var.m;
            float f4 = rect.left;
            float f5 = cn0Var.d;
            float f6 = f4 + f5;
            float f7 = rect.top;
            float f8 = cn0Var.e;
            float f9 = f7 + f8;
            float f10 = rect.right;
            float f11 = f10 + f5;
            float f12 = rect.bottom;
            float f13 = f12 + f8;
            if (i != 255) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            if (z2) {
                canvas.saveLayerAlpha(f4, f7, f10, f12, i);
            }
            canvas.save();
            canvas.clipPath(bn0Var.k);
            canvas.translate(rect.left, rect.top);
            canvas.translate(-f6, -f9);
            b45Var.f(f6, f9, f11, f13, canvas);
            canvas.restore();
            if (Color.alpha(q1) > 0) {
                Paint paint2 = this.a;
                paint2.setColor(q1);
                bn0Var.c(canvas, paint2);
            }
            if (z2) {
                canvas.restore();
            }
        }
    }
}
