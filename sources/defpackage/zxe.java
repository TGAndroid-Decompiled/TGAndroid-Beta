package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class zxe extends ip {
    public final byte s;
    public final cye w;

    public zxe(cye cyeVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = cyeVar;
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
        cye cyeVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = cyeVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, cyeVar.c0 / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * cyeVar.b0) + a;
                cyeVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float f3 = (1.0f - cyeVar.b0) * cyeVar.k0.f(false, cyeVar.i0);
                hp drawable = getDrawable();
                Objects.requireNonNull(drawable);
                cyeVar.c(f3, new xxe(drawable, (byte) 1), new lse(this, canvas, (byte) 15));
                canvas.restoreToCount(save);
                return;
            default:
                float f4 = (1.0f - cyeVar.b0) * cyeVar.k0.f(false, cyeVar.i0);
                hp drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                cyeVar.c(f4, new xxe(drawable2, (byte) 1), new lse(this, canvas, (byte) 16));
                return;
        }
    }
}
