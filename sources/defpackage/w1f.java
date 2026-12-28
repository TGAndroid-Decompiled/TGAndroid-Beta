package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class w1f extends vs2 {
    public final byte d;

    public w1f(byte b) {
        super((byte) 3);
        this.d = b;
    }

    @Override
    public final void a0(Canvas canvas, xsf xsfVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = xsfVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(xsfVar.a);
                canvas.save();
                canvas.concat(xsfVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, xsfVar.c(), xsfVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(xsfVar.b());
                paint2.setAlpha(xsfVar.a);
                canvas.drawRect(xsfVar.b, paint2);
                b(canvas, xsfVar.c(), xsfVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(xsfVar.j);
                paint3.setAlpha(xsfVar.a);
                canvas.drawRect(xsfVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(xsfVar.e());
                Bitmap bitmap = xsfVar.k;
                paint4.setAlpha(xsfVar.a);
                canvas.save();
                canvas.concat(xsfVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
