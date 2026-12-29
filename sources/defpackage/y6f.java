package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class y6f extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final oke e;

    public y6f(CharSequence charSequence, int i, int i2, byte b, oke okeVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = okeVar;
    }

    public final void a() {
        nm.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(nm.M(apa.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(yle.v0(null, yle.Qc, false));
        } else {
            textPaint.setColor(yle.v0(null, yle.Pc, false));
        }
        oke okeVar = this.e;
        if (okeVar != null) {
            okeVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(nm.M(apa.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        oke okeVar = this.e;
        if (okeVar != null) {
            okeVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
