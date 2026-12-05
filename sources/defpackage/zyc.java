package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class zyc extends vn {
    public final byte s;
    public final czc w;

    public zyc(czc czcVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = czcVar;
    }

    public final void e(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final void f(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        byte b = this.s;
        czc czcVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = czcVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, czcVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * czcVar.U) + a;
                czcVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - czcVar.U) * czcVar.g0.e(false, czcVar.e0);
                un drawable = getDrawable();
                Objects.requireNonNull(drawable);
                czcVar.c(e, new t0c(drawable, (byte) 16), new ixc(this, canvas, (byte) 2));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - czcVar.U) * czcVar.g0.e(false, czcVar.e0);
                un drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                czcVar.c(e2, new t0c(drawable2, (byte) 16), new ixc(this, canvas, (byte) 3));
                return;
        }
    }
}
