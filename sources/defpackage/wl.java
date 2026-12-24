package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class wl extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final k0c c;

    public wl(boolean z, int i, k0c k0cVar) {
        this.a = z;
        this.b = i;
        this.c = k0cVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(bm.o());
        }
        textPaint.setColor(p0c.u0(this.b, this.c));
    }
}
