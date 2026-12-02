package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class yya extends ClickableSpan {
    public final long a;
    public final q0b b;

    public yya(q0b q0bVar, long j) {
        this.b = q0bVar;
        this.a = j;
    }

    @Override
    public final void onClick(View view) {
        this.b.T1(this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(textPaint.linkColor);
    }
}
