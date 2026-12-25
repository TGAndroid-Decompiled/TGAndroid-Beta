package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class wm extends ClickableSpan {
    public final boolean a;
    public final int b;
    public final z6c c;
    public final Runnable d;

    public wm(boolean z, int i, z6c z6cVar, Runnable runnable) {
        this.a = z;
        this.b = i;
        this.c = z6cVar;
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
        textPaint.setColor(d7c.u0(this.b, this.c));
    }
}
