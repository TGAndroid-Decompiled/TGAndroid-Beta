package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
public final class zm0 extends t3h {
    public NinePatchDrawable d;
    public long e;
    public final cn0 g;
    public final thb a = new Object();
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    public final Bitmap[] f = new Bitmap[1];

    public zm0(cn0 cn0Var) {
        this.g = cn0Var;
    }

    @Override
    public final void b(Canvas canvas, b45 b45Var) {
        int i;
        b45 w = cn0.w(b45Var);
        cn0 cn0Var = this.g;
        if (Color.alpha(cn0Var.y) != 255 && (w instanceof g45)) {
            i = ((g45) w).b;
        } else {
            i = 0;
        }
        c(canvas, en2.l(cn0Var.y, i));
    }

    public final void c(Canvas canvas, int i) {
        long j;
        int i2;
        cn0 cn0Var = this.g;
        bn0 bn0Var = cn0Var.V;
        if (Color.alpha(i) == 0 && Color.alpha(cn0Var.x) == 0) {
            return;
        }
        if (bn0Var.e()) {
            float f = cn0Var.c / 255.0f;
            int q1 = ave.q1(f, i);
            Paint paint = this.b;
            paint.setColor(q1);
            int q12 = ave.q1(f * cn0Var.a0, cn0Var.x);
            if (Color.alpha(q12) != 0) {
                paint.setShadowLayer(cn0Var.Y, 0.0f, cn0Var.Z, q12);
            } else {
                paint.clearShadowLayer();
            }
            canvas.drawPath(bn0Var.k, paint);
            return;
        }
        thb thbVar = this.a;
        thbVar.a = 0L;
        thbVar.b = false;
        thbVar.a(i);
        thbVar.a(cn0Var.x);
        for (float f2 : bn0Var.b) {
            thbVar.c(f2);
        }
        thbVar.c(cn0Var.Y);
        thbVar.c(0.0f);
        thbVar.c(cn0Var.Z);
        if (thbVar.b) {
            j = -1;
        } else {
            j = thbVar.a;
        }
        NinePatchDrawable ninePatchDrawable = this.d;
        Rect rect = this.c;
        if (ninePatchDrawable == null || this.e != j) {
            this.e = j;
            if (Color.alpha(i) == 255) {
                i2 = i;
            } else {
                i2 = 1;
            }
            NinePatchDrawable b = c5i.b(this.f, i, bn0Var.b, cn0Var.Y, cn0Var.x, cn0Var.Z, i2);
            this.d = b;
            b.getPadding(rect);
        }
        NinePatchDrawable ninePatchDrawable2 = this.d;
        Rect rect2 = bn0Var.m;
        ninePatchDrawable2.setBounds(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
        ninePatchDrawable2.setAlpha(cn0Var.c);
        ninePatchDrawable2.draw(canvas);
    }
}
