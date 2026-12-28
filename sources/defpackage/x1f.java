package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
public final class x1f extends vs2 {
    public final wka d;
    public final Matrix e;
    public final Matrix f;

    public x1f() {
        super((byte) 3);
        this.d = new wka(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override
    public final void a0(Canvas canvas, xsf xsfVar) {
        Bitmap bitmap = xsfVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(xsfVar.a);
        canvas.save();
        Matrix matrix = xsfVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = xsfVar.d();
        wka wkaVar = this.d;
        wkaVar.c(d);
        Matrix matrix2 = xsfVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = wkaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = xsfVar.k;
        paint2.setAlpha(xsfVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}
