package defpackage;

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
public final class ys2 extends ws2 {
    public int d;
    public boolean e;
    public final byte f;

    public ys2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override
    public final void Z(Canvas canvas, rwf rwfVar) {
        switch (this.f) {
            case 0:
                u(canvas, rwfVar, rwfVar.b(), -16777216);
                return;
            default:
                u(canvas, rwfVar, rwfVar.e(), rwfVar.j);
                return;
        }
    }

    public final void u(Canvas canvas, rwf rwfVar, int i, int i2) {
        r(rwfVar.k, rwfVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((rma) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, rwfVar);
    }
}
