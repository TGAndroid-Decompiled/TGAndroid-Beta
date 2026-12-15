package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class y2b extends ClickableSpan {
    public final long a;
    public final t4b b;

    public y2b(t4b t4bVar, long j) {
        this.b = t4bVar;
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
