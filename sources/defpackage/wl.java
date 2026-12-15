package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class wl extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final yxb c;

    public wl(boolean z, int i, yxb yxbVar) {
        this.a = z;
        this.b = i;
        this.c = yxbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(bm.o());
        }
        textPaint.setColor(cyb.u0(this.b, this.c));
    }
}
