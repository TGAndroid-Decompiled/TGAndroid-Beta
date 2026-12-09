package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class wl extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final iwb c;

    public wl(boolean z, int i, iwb iwbVar) {
        this.a = z;
        this.b = i;
        this.c = iwbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(bm.o());
        }
        textPaint.setColor(nwb.w0(this.b, this.c));
    }
}
