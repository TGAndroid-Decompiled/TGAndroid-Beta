package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class xm extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final h8c c;

    public xm(boolean z, int i, h8c h8cVar) {
        this.a = z;
        this.b = i;
        this.c = h8cVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(cn.o());
        }
        textPaint.setColor(l8c.u0(this.b, this.c));
    }
}
