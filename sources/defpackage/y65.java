package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class y65 implements c75 {
    public static final fn4 s = new fn4((byte) 27);
    public final Paint a;
    public final w65 b;
    public final ti2 c;
    public x65 d;
    public BitmapShader e;
    public Bitmap f;
    public int h;
    public int n;
    public Bitmap r;

    public y65() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new w65();
        this.c = new ti2((byte) 3);
        this.d = s;
        paint.setFilterBitmap(true);
    }

    public final Matrix a() {
        Bitmap bitmap = this.f;
        w65 w65Var = this.b;
        Matrix matrix = w65Var.a;
        if (bitmap == null) {
            matrix.reset();
            return matrix;
        }
        return w65Var.a(this.d, bitmap, this.h, this.n);
    }

    public final void b(Bitmap bitmap) {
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

    public final void c(Matrix matrix) {
        ti2 ti2Var = this.c;
        ((Matrix) ti2Var.c).set(matrix);
        ti2Var.b++;
        this.d = ti2Var;
    }

    @Override
    public final void g(Paint paint, float f, float f2, float f3, float f4, float f5) {
        v65 v65Var;
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled()) {
            if ((paint.getShader() instanceof v65) && ((v65) paint.getShader()).a == this.f) {
                v65Var = (v65) paint.getShader();
            } else {
                v65Var = new v65(this.f);
            }
            Matrix matrix = v65Var.c;
            matrix.set(v65Var.b.a(this.d, this.f, f, f2));
            matrix.postTranslate(-f3, -f4);
            v65Var.setLocalMatrix(matrix);
            paint.setShader(v65Var);
            paint.setFilterBitmap(true);
            paint.setColor(-16777216);
            paint.setAlpha(rh4.f(f5, 255));
            return;
        }
        paint.setShader(null);
        paint.setColor(0);
    }

    @Override
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled() && (bitmapShader = this.e) != null) {
            bitmapShader.setLocalMatrix(a());
            canvas.drawRect(f, f2, f3, f4, this.a);
        }
    }
}
