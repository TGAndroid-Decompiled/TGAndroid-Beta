package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import java.lang.ref.WeakReference;
public final class xm0 extends t3h {
    public final Paint a;
    public final Paint b;
    public final Matrix c;
    public WeakReference d;
    public BitmapShader e;
    public final cn0 f;

    public xm0(cn0 cn0Var) {
        this.f = cn0Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Matrix();
        this.d = new WeakReference(null);
        paint.setFilterBitmap(true);
    }

    @Override
    public final void b(Canvas canvas, b45 b45Var) {
        f45 f45Var = (f45) cn0.w(b45Var);
        cn0 cn0Var = this.f;
        bn0 bn0Var = cn0Var.V;
        int i = cn0Var.c;
        Bitmap bitmap = f45Var.f;
        Object obj = this.d.get();
        Paint paint = this.a;
        if (bitmap != obj) {
            this.d = new WeakReference(bitmap);
            if (bitmap != null && !bitmap.isRecycled()) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                this.e = bitmapShader;
                paint.setShader(bitmapShader);
            } else {
                this.e = null;
                paint.setShader(null);
            }
        }
        if (Color.alpha(cn0Var.x) > 0) {
            cn0Var.h0.c(canvas, 0);
        }
        if (this.e != null && bitmap != null && !bitmap.isRecycled() && i > 0) {
            Matrix a = f45Var.a();
            Matrix matrix = this.c;
            matrix.set(a);
            matrix.postTranslate(-cn0Var.d, -cn0Var.e);
            this.e.setLocalMatrix(matrix);
            paint.setAlpha(i);
            bn0Var.c(canvas, paint);
        }
        int q1 = ave.q1(i / 255.0f, cn0Var.y);
        if (Color.alpha(q1) > 0) {
            Paint paint2 = this.b;
            paint2.setColor(q1);
            bn0Var.c(canvas, paint2);
        }
    }
}
