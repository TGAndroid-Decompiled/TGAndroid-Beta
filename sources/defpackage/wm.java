package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class wm extends ClickableSpan {
    public final boolean a;
    public final int b;
    public final h8c c;
    public final Runnable d;

    public wm(boolean z, int i, h8c h8cVar, Runnable runnable) {
        this.a = z;
        this.b = i;
        this.c = h8cVar;
        this.d = runnable;
    }

    @Override
    public final void onClick(View view) {
        this.d.run();
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        if (this.a) {
            textPaint.setTypeface(cn.o());
        }
        textPaint.setColor(l8c.u0(this.b, this.c));
    }
}
