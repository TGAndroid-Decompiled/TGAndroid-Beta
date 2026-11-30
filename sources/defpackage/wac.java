package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
public final class wac extends MetricAffectingSpan {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final byte d;
    public final hpb e;

    public wac(CharSequence charSequence, int i, int i2, byte b, hpb hpbVar) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = b;
        this.e = hpbVar;
    }

    public final void a() {
        gl.g(this.a.subSequence(this.b, this.c).toString());
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(gl.M(kha.S0 - 1));
        byte b = this.d;
        if (b == 2) {
            textPaint.setColor(-1);
        } else if (b == 1) {
            textPaint.setColor(pqb.w0(null, pqb.Wc, false));
        } else {
            textPaint.setColor(pqb.w0(null, pqb.Vc, false));
        }
        hpb hpbVar = this.e;
        if (hpbVar != null) {
            hpbVar.a(textPaint);
            return;
        }
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(gl.M(kha.S0 - 1));
        textPaint.setFlags(textPaint.getFlags() | 128);
        hpb hpbVar = this.e;
        if (hpbVar != null) {
            hpbVar.a(textPaint);
        } else {
            textPaint.setTypeface(Typeface.MONOSPACE);
        }
    }
}
