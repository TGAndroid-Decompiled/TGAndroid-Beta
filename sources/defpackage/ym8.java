package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ym8 extends jo {
    public final byte s;
    public final an8 w;

    public ym8(an8 an8Var, Context context, byte b) {
        super(context, true, true, true);
        this.s = b;
        this.w = an8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.s;
        an8 an8Var = this.w;
        switch (b) {
            case 0:
                if (an8Var.P > 0.0f) {
                    if (an8Var.O == null) {
                        an8Var.O = new kj2(an8Var.f.getTextColor());
                    }
                    int L = (int) ((1.0f - an8Var.P) * hm.L(24.0f));
                    an8Var.O.setBounds(0, L, getWidth(), getHeight() + L);
                    an8Var.O.setAlpha((int) (an8Var.P * 255.0f));
                    an8Var.O.draw(canvas);
                    invalidate();
                }
                float f = an8Var.P;
                if (f < 1.0f) {
                    if (f != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (an8Var.P * hm.L(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (an8Var.P * 0.4f));
                        super.onDraw(canvas);
                        canvas.restore();
                        return;
                    }
                    super.onDraw(canvas);
                    return;
                }
                return;
            default:
                if (an8Var.P > 0.0f) {
                    if (an8Var.O == null) {
                        an8Var.O = new kj2(an8Var.f.getTextColor());
                    }
                    int L2 = (int) ((1.0f - an8Var.P) * hm.L(24.0f));
                    an8Var.O.setBounds(0, L2, getWidth(), getHeight() + L2);
                    an8Var.O.setAlpha((int) (an8Var.P * 255.0f));
                    an8Var.O.draw(canvas);
                    invalidate();
                }
                float f2 = an8Var.P;
                if (f2 < 1.0f) {
                    if (f2 != 0.0f) {
                        canvas.save();
                        canvas.translate(0.0f, (int) (an8Var.P * hm.L(-24.0f)));
                        canvas.scale(1.0f, 1.0f - (an8Var.P * 0.4f));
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
