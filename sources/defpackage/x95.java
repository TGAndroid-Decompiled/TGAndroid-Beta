package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
public final class x95 implements ba5 {
    public static final cq4 x = new cq4((byte) 26);
    public final Paint a;
    public final v95 b;
    public final mk2 c;
    public w95 d;
    public BitmapShader e;
    public Bitmap f;
    public int h;
    public int n;
    private final Path r;
    public final float[] s;
    public Bitmap w;

    public x95() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new v95();
        this.c = new mk2((byte) 3);
        this.d = x;
        this.r = new Path();
        this.s = new float[8];
        paint.setFilterBitmap(true);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled() && (bitmapShader = this.e) != null && f3 > 0.0f) {
            bitmapShader.setLocalMatrix(b());
            int round = Math.round(Math.min(1.0f, f3) * 255.0f);
            Paint paint = this.a;
            paint.setAlpha(round);
            if (f <= 0.0f && f2 <= 0.0f) {
                canvas.drawRect(rectF, paint);
            } else if (f == f2) {
                canvas.drawRoundRect(rectF, f, f, paint);
            } else {
                float[] fArr = this.s;
                fArr[3] = f;
                fArr[2] = f;
                fArr[1] = f;
                fArr[0] = f;
                fArr[7] = f2;
                fArr[6] = f2;
                fArr[5] = f2;
                fArr[4] = f2;
                this.r.rewind();
                this.r.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.r, paint);
            }
            paint.setAlpha(255);
        }
    }

    public final Matrix b() {
        Bitmap bitmap = this.f;
        v95 v95Var = this.b;
        Matrix matrix = v95Var.a;
        if (bitmap == null) {
            matrix.reset();
            return matrix;
        }
        return v95Var.a(this.d, bitmap, this.h, this.n);
    }

    public final void c(Bitmap bitmap) {
        if (this.f != bitmap) {
            this.f = bitmap;
            Paint paint = this.a;
            paint.setShader(null);
            this.e = null;
            if (bitmap != null) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                this.e = bitmapShader;
                paint.setShader(bitmapShader);
            }
        }
    }

    public final void d(Matrix matrix) {
        mk2 mk2Var = this.c;
        ((Matrix) mk2Var.c).set(matrix);
        mk2Var.b++;
        this.d = mk2Var;
    }

    @Override
    public final void s(Paint paint, float f, float f2, float f3, float f4, float f5) {
        u95 u95Var;
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled()) {
            if ((paint.getShader() instanceof u95) && ((u95) paint.getShader()).a == this.f) {
                u95Var = (u95) paint.getShader();
            } else {
                u95Var = new u95(this.f);
            }
            Matrix matrix = u95Var.c;
            matrix.set(u95Var.b.a(this.d, this.f, f, f2));
            matrix.postTranslate(-f3, -f4);
            u95Var.setLocalMatrix(matrix);
            paint.setShader(u95Var);
            paint.setFilterBitmap(true);
            paint.setColor(-16777216);
            paint.setAlpha(nk4.f(f5, 255));
            return;
        }
        paint.setShader(null);
        paint.setColor(0);
    }

    @Override
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled() && (bitmapShader = this.e) != null) {
            bitmapShader.setLocalMatrix(b());
            canvas.drawRect(f, f2, f3, f4, this.a);
        }
    }
}
