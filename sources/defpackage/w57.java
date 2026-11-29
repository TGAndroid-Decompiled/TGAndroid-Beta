package defpackage;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;
public final class w57 extends dm1 {
    public final TextPaint A2;
    public final y57 B2;
    public final xm0 z2;

    public w57(y57 y57Var, Context context, a67 a67Var) {
        super(a67Var, context, false);
        this.B2 = y57Var;
        this.z2 = new xm0(y57Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.A2 = textPaint;
        textPaint.setTypeface(hm.o());
        textPaint.setTextSize(hm.L(Math.max(16, rha.S0) - 2));
        textPaint.setColor(-1);
    }

    @Override
    public final Paint Q(String str) {
        float f;
        float f2;
        if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
            if ("paintChatActionBackground".equals(str)) {
                cz7 cz7Var = this.B2.h;
                cz7Var.x0 = true;
                boolean z = cz7Var.D0;
                xm0 xm0Var = this.z2;
                if (xm0Var.r != z) {
                    xm0Var.r = z;
                    if (xm0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        if (xm0Var.r) {
                            f = 0.97f;
                        } else {
                            f = 0.92f;
                        }
                        hm.l2(colorMatrix, f);
                        if (xm0Var.r) {
                            f2 = 0.12f;
                        } else {
                            f2 = -0.06f;
                        }
                        hm.h(colorMatrix, f2);
                        xm0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        xm0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                Paint c = xm0Var.c(1.0f);
                if (c != null) {
                    return c;
                }
            }
            return super.Q(str);
        }
        return this.A2;
    }
}
