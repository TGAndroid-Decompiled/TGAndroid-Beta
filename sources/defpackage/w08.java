package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
public final class w08 extends k79 implements v66 {
    private final Path b;
    public final Matrix c;

    public w08(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override
    public final void e(t66 t66Var) {
        if (getAlpha() > 0.0f && (getBackground() instanceof eo0)) {
            float scaleX = getScaleX();
            float scaleY = getScaleY();
            Matrix matrix = this.c;
            matrix.setScale(scaleX, scaleY);
            ((eo0) getBackground()).m().transform(matrix, this.b);
            t66Var.a(this.b);
        }
    }
}
