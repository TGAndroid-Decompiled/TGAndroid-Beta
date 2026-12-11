package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class xib extends zo7 {
    private final Path O;
    public final bkb P;

    public xib(bkb bkbVar, Activity activity, e83 e83Var, cn0 cn0Var) {
        super(activity, e83Var, cn0Var);
        this.P = bkbVar;
        this.O = new Path();
    }

    @Override
    public final void a(gn0 gn0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.O.rewind();
        this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.O);
        canvas.translate(0.0f, 0.0f);
        gn0Var.b(canvas, true);
        canvas.restore();
    }
}
