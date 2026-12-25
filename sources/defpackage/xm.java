package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class xm extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final z6c c;

    public xm(boolean z, int i, z6c z6cVar) {
        this.a = z;
        this.b = i;
        this.c = z6cVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(cn.o());
        }
        textPaint.setColor(d7c.u0(this.b, this.c));
    }
}
