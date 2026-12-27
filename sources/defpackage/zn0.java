package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import java.lang.ref.WeakReference;
public final class zn0 extends l1g {
    public final Paint a;
    public final Paint b;
    public final Matrix c;
    public WeakReference d;
    public BitmapShader e;
    public final eo0 f;

    public zn0(eo0 eo0Var) {
        this.f = eo0Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Matrix();
        this.d = new WeakReference(null);
        paint.setFilterBitmap(true);
    }

    @Override
    public final void b(Canvas canvas, wa5 wa5Var) {
        ab5 ab5Var = (ab5) eo0.w(wa5Var);
        eo0 eo0Var = this.f;
        do0 do0Var = eo0Var.V;
        int i = eo0Var.c;
        Bitmap bitmap = ab5Var.f;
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
        if (Color.alpha(eo0Var.x) > 0) {
            eo0Var.h0.c(canvas, 0);
        }
        if (this.e != null && bitmap != null && !bitmap.isRecycled() && i > 0) {
            Matrix a = ab5Var.a();
            Matrix matrix = this.c;
            matrix.set(a);
            matrix.postTranslate(-eo0Var.d, -eo0Var.e);
            this.e.setLocalMatrix(matrix);
            paint.setAlpha(i);
            do0Var.c(canvas, paint);
        }
        int q1 = ord.q1(i / 255.0f, eo0Var.y);
        if (Color.alpha(q1) > 0) {
            Paint paint2 = this.b;
            paint2.setColor(q1);
            do0Var.c(canvas, paint2);
        }
    }
}
