package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class zrc extends sv2 {
    public final byte d;

    public zrc(byte b) {
        super((byte) 3);
        this.d = b;
    }

    @Override
    public final void u0(Canvas canvas, fjd fjdVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = fjdVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(fjdVar.a);
                canvas.save();
                canvas.concat(fjdVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, fjdVar.c(), fjdVar);
                return;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(fjdVar.b());
                paint2.setAlpha(fjdVar.a);
                canvas.drawRect(fjdVar.b, paint2);
                b(canvas, fjdVar.c(), fjdVar);
                return;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(fjdVar.j);
                paint3.setAlpha(fjdVar.a);
                canvas.drawRect(fjdVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(fjdVar.e());
                Bitmap bitmap = fjdVar.k;
                paint4.setAlpha(fjdVar.a);
                canvas.save();
                canvas.concat(fjdVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                return;
        }
    }
}
