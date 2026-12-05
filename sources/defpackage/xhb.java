package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class xhb extends zn7 {
    private final Path O;
    public final bjb P;

    public xhb(bjb bjbVar, Activity activity, w73 w73Var, rm0 rm0Var) {
        super(activity, w73Var, rm0Var);
        this.P = bjbVar;
        this.O = new Path();
    }

    @Override
    public final void a(vm0 vm0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.O.rewind();
        this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.O);
        canvas.translate(0.0f, 0.0f);
        vm0Var.b(canvas, true);
        canvas.restore();
    }
}
