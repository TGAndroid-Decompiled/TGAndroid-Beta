package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class zy8 implements bz8 {
    public Bitmap a;
    public Canvas b;
    public final Paint c;
    public final Paint d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final cz8 i;

    public zy8(cz8 cz8Var) {
        this.i = cz8Var;
        Paint paint = new Paint();
        this.c = paint;
        Paint paint2 = new Paint();
        this.d = paint2;
        paint.setFlags(7);
        paint.setFilterBitmap(true);
        paint2.setFlags(7);
        paint2.setFilterBitmap(true);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        paint.setColorFilter(new ColorMatrixColorFilter(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 60.0f, -7500.0f}));
    }

    @Override
    public final void c(d38 d38Var, Canvas canvas) {
        Canvas canvas2;
        int i;
        int i2;
        cz8 cz8Var = (cz8) d38Var.b;
        cz8 cz8Var2 = this.i;
        Paint paint = cz8Var2.a;
        Bitmap bitmap = this.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            int a = (int) ((1.0f - ((aze.a(cz8Var2.f, 0.2f, 0.3f) - 0.2f) / 0.10000001f)) * 255.0f);
            float width = (cz8Var2.getWidth() - this.f) / 2.0f;
            canvas.save();
            canvas.translate(0.0f, -gl.M(32.0f));
            if (a != 255) {
                this.a.eraseColor(0);
                this.b.save();
                this.b.scale(this.a.getWidth() / this.g, this.a.getHeight() / this.h);
                float f = -width;
                this.b.translate(f, 0.0f);
                cz8Var.b(this.b);
                this.b.restore();
                this.b.save();
                this.b.scale(this.a.getWidth() / this.g, this.a.getHeight() / this.h);
                yq7 yq7Var = cz8Var2.n;
                Canvas canvas3 = this.b;
                if (yq7Var != null) {
                    canvas3.save();
                    this.b.translate(f, gl.M(32.0f));
                    yq7 yq7Var2 = cz8Var2.n;
                    if (yq7Var2.c) {
                        Canvas canvas4 = this.b;
                        float centerX = cz8Var2.n.e.centerX();
                        RectF rectF = cz8Var2.n.e;
                        canvas4.drawCircle(centerX, rectF.bottom - (rectF.width() / 2.0f), Math.min(yq7Var2.e.width(), cz8Var2.n.e.height()) / 2.0f, paint);
                    } else if (yq7Var2.b) {
                        this.b.drawPath(yq7Var2.d, paint);
                    } else {
                        float max = Math.max(yq7Var2.e.width(), cz8Var2.n.e.height()) / 2.0f;
                        this.b.drawRoundRect(cz8Var2.n.e, max, max, paint);
                    }
                    this.b.restore();
                } else {
                    canvas3.drawRect(0.0f, 0.0f, this.f, gl.M(32.0f), paint);
                }
                this.b.restore();
                Utilities.stackBlurBitmap(this.a, (int) ((cz8Var2.d * 2.0f) / 6.0f));
                canvas.save();
                canvas.translate(width, 0.0f);
                i = 255;
                canvas2 = canvas;
                canvas2.saveLayer(0.0f, 0.0f, this.g, this.h, null);
                canvas2.scale(this.g / this.a.getWidth(), this.h / this.a.getHeight());
                canvas2.drawBitmap(this.a, 0.0f, 0.0f, this.c);
                canvas2.drawBitmap(this.a, 0.0f, 0.0f, this.d);
                canvas2.restore();
                canvas2.restore();
            } else {
                canvas2 = canvas;
                i = 255;
            }
            if (a != 0) {
                if (a != i) {
                    Canvas canvas5 = canvas2;
                    i2 = a;
                    canvas5.saveLayerAlpha(width, 0.0f, width + this.f, this.e, i2);
                    canvas2 = canvas5;
                } else {
                    i2 = a;
                }
                cz8Var.b(canvas2);
                if (i2 != i) {
                    canvas2.restore();
                }
            }
            canvas2.restore();
        }
    }

    @Override
    public final void d(int i, int i2) {
        Bitmap bitmap = this.a;
        if (bitmap != null) {
            bitmap.recycle();
            this.a = null;
        }
        this.f = Math.min(gl.M(120.0f), i);
        int min = Math.min(gl.M(220.0f), i2);
        this.e = min;
        this.g = this.f;
        int M = gl.M(32.0f) + min;
        this.h = M;
        this.a = Bitmap.createBitmap((int) (this.g / 6.0f), (int) (M / 6.0f), Bitmap.Config.ARGB_8888);
        this.b = new Canvas(this.a);
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void b(float f) {
    }
}
