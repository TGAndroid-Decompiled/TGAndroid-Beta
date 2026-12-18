package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class xl extends CharacterStyle {
    public final boolean a;
    public final int b;
    public final f6c c;

    public xl(boolean z, int i, f6c f6cVar) {
        this.a = z;
        this.b = i;
        this.c = f6cVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(cm.o());
        }
        textPaint.setColor(j6c.u0(this.b, this.c));
    }
}
