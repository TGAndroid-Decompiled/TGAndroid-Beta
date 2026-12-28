package defpackage;

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
public final class xs2 extends vs2 {
    public int d;
    public boolean e;
    public final byte f;

    public xs2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override
    public final void a0(Canvas canvas, xsf xsfVar) {
        switch (this.f) {
            case 0:
                u(canvas, xsfVar, xsfVar.b(), -16777216);
                return;
            default:
                u(canvas, xsfVar, xsfVar.e(), xsfVar.j);
                return;
        }
    }

    public final void u(Canvas canvas, xsf xsfVar, int i, int i2) {
        r(xsfVar.k, xsfVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((wka) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, xsfVar);
    }
}
