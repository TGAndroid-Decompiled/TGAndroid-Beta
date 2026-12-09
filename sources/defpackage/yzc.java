package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class yzc extends io {
    public final byte s;
    public final b0d w;

    public yzc(b0d b0dVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = b0dVar;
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
        b0d b0dVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = b0dVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, b0dVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * b0dVar.U) + a;
                b0dVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - b0dVar.U) * b0dVar.g0.e(false, b0dVar.e0);
                ho drawable = getDrawable();
                Objects.requireNonNull(drawable);
                b0dVar.c(e, new j1c(drawable, (byte) 17), new gwc(this, canvas, (byte) 12));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - b0dVar.U) * b0dVar.g0.e(false, b0dVar.e0);
                ho drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                b0dVar.c(e2, new j1c(drawable2, (byte) 17), new gwc(this, canvas, (byte) 13));
                return;
        }
    }
}
