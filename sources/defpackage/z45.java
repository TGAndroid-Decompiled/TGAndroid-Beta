package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
public final class z45 extends j2f {
    public final boolean a;
    public final Paint b = new Paint();
    public final Paint c;
    public final Paint d;
    public int e;
    public int f;
    public final d55 g;

    public z45(d55 d55Var, boolean z) {
        this.g = d55Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        this.e = -1;
        this.f = -1;
        this.a = z;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    @Override
    public final void b() {
        this.e = -1;
    }

    @Override
    public final void c(Canvas canvas) {
        boolean z;
        Paint paint;
        float f;
        Paint paint2;
        float f2;
        Paint paint3;
        d55 d55Var;
        float f3;
        float f4;
        d55 d55Var2 = this.g;
        Rect bounds = d55Var2.getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f5 = width;
        int ceil = (int) Math.ceil(f5 / 5.0f);
        float f6 = height;
        int ceil2 = (int) Math.ceil(f6 / 5.0f);
        boolean z2 = this.a;
        if (z2) {
            z = d55Var2.w;
        } else {
            z = d55Var2.x;
        }
        Paint paint4 = this.c;
        Paint paint5 = this.d;
        if (!z && this.e == width && this.f == height) {
            d55Var = d55Var2;
            paint2 = paint4;
            f2 = f5;
            paint3 = paint5;
        } else {
            int i = d55Var2.y;
            if (i != 1 && i != 4) {
                paint = paint4;
                f = f5;
            } else {
                paint = paint4;
                f = f6;
            }
            if (z2) {
                e55 e55Var = d55Var2.E;
                e55Var.getClass();
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                paint2.setShader(d55Var2.l(e55Var, f, 0.0f, -1, 5));
                e55 e55Var2 = d55Var2.F;
                e55Var2.getClass();
                paint3.setShader(d55Var2.l(e55Var2, f, 0.0f, d55Var2.I, 5));
                d55Var = d55Var2;
            } else {
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                e55 e55Var3 = d55Var2.G;
                e55Var3.getClass();
                d55Var = d55Var2;
                paint3.setShader(d55Var2.l(e55Var3, f, 0.0f, d55Var2.K, 1));
            }
            this.e = width;
            this.f = height;
            if (z2) {
                d55Var.w = false;
            } else {
                d55Var.x = false;
            }
        }
        Paint paint6 = this.b;
        if (!z2) {
            paint3.setAlpha(paint6.getAlpha());
            canvas.drawRect(0.0f, 0.0f, f2, f6, paint3);
            return;
        }
        Paint paint7 = paint3;
        canvas.save();
        canvas.scale(5.0f, 5.0f);
        float f7 = ceil;
        float f8 = ceil2;
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, f7, f8, paint6);
        if (z2) {
            canvas.drawColor((d55Var.I & 16777215) | (-16777216));
            canvas.save();
            canvas.scale(0.2f, 0.2f);
            float f9 = d55Var.d;
            float f10 = bounds.left + f9;
            float f11 = d55Var.e;
            float f12 = bounds.top + f11;
            canvas.translate(-f10, -f12);
            d55Var.f.f(f10, f12, bounds.right + f9, f11 + bounds.bottom, canvas);
            canvas.restore();
            f3 = f7;
            f4 = f8;
            canvas.drawRect(0.0f, 0.0f, f3, f4, paint2);
        } else {
            f3 = f7;
            f4 = f8;
        }
        canvas.drawRect(0.0f, 0.0f, f3, f4, paint7);
        canvas.restoreToCount(saveLayer);
        canvas.restore();
    }

    @Override
    public final void e(float f) {
        this.b.setAlpha(Math.round(f * 255.0f));
    }
}
