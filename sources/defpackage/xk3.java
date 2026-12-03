package defpackage;

import android.graphics.Canvas;
public final class xk3 extends dm {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(pl.M(-2.0f), pl.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
