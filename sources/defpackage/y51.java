package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;
public final class y51 extends ReplacementSpan {
    public final hvb a;
    public final Paint b = new Paint(1);
    public final asb c;
    public final Runnable d;
    public u51 e;
    public Integer f;

    public y51(String str, Runnable runnable, hvb hvbVar) {
        this.a = hvbVar;
        this.d = runnable;
        this.c = new asb(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, hvb hvbVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        y51 y51Var = new y51(str, runnable, hvbVar);
        spannableString.setSpan(y51Var, 0, spannableString.length(), 33);
        y51Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + pl.M(14.0f));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float a;
        int v0;
        float O = pl.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        RectF rectF = pl.P;
        float f3 = O / 2.0f;
        rectF.set(f, f2 - f3, a() + f, f2 + f3);
        u51 u51Var = this.e;
        if (u51Var == null) {
            a = 1.0f;
        } else {
            a = u51Var.a(0.025f);
        }
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        if (num != null) {
            v0 = num.intValue();
        } else {
            v0 = lvb.v0(lvb.Fi, this.a);
        }
        int i6 = v0;
        int p1 = lvb.p1(0.15f, i6);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, f3, f3, paint2);
        this.c.c(f + pl.M(7.0f), f2, 1.0f, i6, canvas);
        canvas.restore();
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt(fontMetricsInt);
        }
        return a();
    }
}
