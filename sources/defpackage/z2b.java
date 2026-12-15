package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class z2b extends ClickableSpan {
    public final long a;
    public final v4b b;

    public z2b(v4b v4bVar, long j) {
        this.b = v4bVar;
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
