package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
public final class xs7 extends mz8 implements tz5 {
    private final Path b;
    public final Matrix c;

    public xs7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override
    public final void d(rz5 rz5Var) {
        if (getAlpha() > 0.0f && (getBackground() instanceof qm0)) {
            float scaleX = getScaleX();
            float scaleY = getScaleY();
            Matrix matrix = this.c;
            matrix.setScale(scaleX, scaleY);
            ((qm0) getBackground()).m().transform(matrix, this.b);
            rz5Var.a(this.b);
        }
    }
}
