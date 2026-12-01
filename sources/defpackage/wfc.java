package defpackage;

import android.graphics.Canvas;
public final class wfc extends ul {
    @Override
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, gl.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
