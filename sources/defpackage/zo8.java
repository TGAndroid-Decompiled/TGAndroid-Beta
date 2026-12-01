package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class zo8 extends hn {
    public final byte s;
    public final bp8 w;

    public zo8(bp8 bp8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = bp8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        bp8 bp8Var = this.w;
        switch (b) {
            case 0:
                if (bp8Var.P > 0.0f) {
                    if (bp8Var.O == null) {
                        bp8Var.O = new fj2(bp8Var.f.getTextColor());
                    }
                    int M = (int) ((1.0f - bp8Var.P) * gl.M(24.0f));
                    bp8Var.O.setBounds(0, M, getWidth(), getHeight() + M);
                    bp8Var.O.setAlpha((int) (bp8Var.P * 255.0f));
                    bp8Var.O.draw(canvas);
                    invalidate();
                }
                float f = bp8Var.P;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (bp8Var.P * gl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (bp8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (bp8Var.P > 0.0f) {
                    if (bp8Var.O == null) {
                        bp8Var.O = new fj2(bp8Var.f.getTextColor());
                    }
                    int M2 = (int) ((1.0f - bp8Var.P) * gl.M(24.0f));
                    bp8Var.O.setBounds(0, M2, getWidth(), getHeight() + M2);
                    bp8Var.O.setAlpha((int) (bp8Var.P * 255.0f));
                    bp8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = bp8Var.P;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (bp8Var.P * gl.M(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (bp8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
        }
    }
}
