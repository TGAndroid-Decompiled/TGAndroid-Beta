package defpackage;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextPaint;
public final class x77 extends em1 {
    public final TextPaint A2;
    public final z77 B2;
    public final um0 z2;

    public x77(z77 z77Var, Context context, b87 b87Var) {
        super(b87Var, context, false);
        this.B2 = z77Var;
        this.z2 = new um0(z77Var.d, this, 10, false);
        TextPaint textPaint = new TextPaint(1);
        this.A2 = textPaint;
        textPaint.setTypeface(ol.o());
        textPaint.setTextSize(ol.M(Math.max(16, mka.R0) - 2));
        textPaint.setColor(-1);
    }

    @Override
    public final Paint R(String str) {
        float f;
        float f2;
        if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
            if ("paintChatActionBackground".equals(str)) {
                t18 t18Var = this.B2.h;
                t18Var.x0 = true;
                boolean z = t18Var.D0;
                um0 um0Var = this.z2;
                if (um0Var.r != z) {
                    um0Var.r = z;
                    if (um0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        if (um0Var.r) {
                            f = 0.97f;
                        } else {
                            f = 0.92f;
                        }
                        ol.m2(colorMatrix, f);
                        if (um0Var.r) {
                            f2 = 0.12f;
                        } else {
                            f2 = -0.06f;
                        }
                        ol.h(colorMatrix, f2);
                        um0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        um0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                Paint c = um0Var.c(1.0f);
                if (c != null) {
                    return c;
                }
            }
            return super.R(str);
        }
        return this.A2;
    }
}
