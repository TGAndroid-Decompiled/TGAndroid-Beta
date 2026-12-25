package defpackage;

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public final class zu3 extends CharacterStyle implements UpdateAppearance {
    public final byte a;
    public final Object b;

    public zu3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        float z;
        float z2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                av3 av3Var = (av3) obj;
                LinearGradient linearGradient = av3Var.k;
                if (linearGradient != null && av3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    return;
                }
                return;
            case 1:
                h9d h9dVar = (h9d) obj;
                float f = ((float) (j9d.W3 - h9dVar.c)) / 360.0f;
                if (f <= 0.0f) {
                    z = h9dVar.d;
                } else if (f >= 1.0f) {
                    z = 1.0f;
                } else {
                    float f2 = h9dVar.d;
                    z = pl4.z(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, ((((float) (j9d.W3 - h9dVar.c)) / 1500.0f) - 0.2f) / 0.8f));
                float B = bxb.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(mr2.f(B, j9d.X3, j9d.Y3));
                textPaint.setAlpha((int) (alpha * z));
                float f3 = j9d.Z3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, d7c.q1((1.0f - B) * 0.55f * z, j9d.X3));
                    return;
                }
                return;
            default:
                w9d w9dVar = (w9d) obj;
                float f4 = ((float) (x9d.h2 - w9dVar.c)) / 360.0f;
                if (f4 <= 0.0f) {
                    z2 = w9dVar.d;
                } else if (f4 >= 1.0f) {
                    z2 = 1.0f;
                } else {
                    float f5 = w9dVar.d;
                    z2 = pl4.z(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = x9d.b(((((float) (x9d.h2 - w9dVar.c)) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = bxb.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(mr2.f(B2, x9d.d2, x9d.e2));
                textPaint.setAlpha((int) (alpha2 * z2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(x9d.f2, 0.0f, 0.0f, d7c.q1((1.0f - B2) * 0.55f * z2, x9d.d2));
                    return;
                }
                return;
        }
    }
}
