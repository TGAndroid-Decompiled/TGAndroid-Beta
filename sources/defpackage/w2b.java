package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class w2b extends ClickableSpan {
    public final long a;
    public final s4b b;

    public w2b(s4b s4bVar, long j) {
        this.b = s4bVar;
        this.a = j;
    }

    @Override
    public final void onClick(View view) {
        this.b.V1(this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(textPaint.linkColor);
    }
}
