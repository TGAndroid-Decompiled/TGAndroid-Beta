package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import j$.util.Objects;
public final class xtc extends hn {
    public final byte s;
    public final auc w;

    public xtc(auc aucVar, Context context, byte b) {
        super(context, false, true, true, true, true);
        this.s = b;
        this.w = aucVar;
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
        auc aucVar = this.w;
        switch (b) {
            case 0:
                float c = getDrawable().c();
                float a = aucVar.a();
                if (c > 0.0f) {
                    f = Math.min(1.0f, aucVar.V / c);
                } else {
                    f = 1.0f;
                }
                float f2 = ((f - a) * aucVar.U) + a;
                aucVar.b = f2;
                int save = canvas.save();
                canvas.scale(f2, f2, 0.0f, getHeight() / 2.0f);
                float e = (1.0f - aucVar.U) * aucVar.g0.e(false, aucVar.e0);
                gn drawable = getDrawable();
                Objects.requireNonNull(drawable);
                aucVar.c(e, new lvb(drawable, (byte) 17), new fmc(this, canvas, (byte) 19));
                canvas.restoreToCount(save);
                return;
            default:
                float e2 = (1.0f - aucVar.U) * aucVar.g0.e(false, aucVar.e0);
                gn drawable2 = getDrawable();
                Objects.requireNonNull(drawable2);
                aucVar.c(e2, new lvb(drawable2, (byte) 17), new fmc(this, canvas, (byte) 20));
                return;
        }
    }
}
