package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class wl extends ClickableSpan {
    public final boolean a;
    public final int b;
    public final f6c c;
    public final Runnable d;

    public wl(boolean z, int i, f6c f6cVar, Runnable runnable) {
        this.a = z;
        this.b = i;
        this.c = f6cVar;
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
            textPaint.setTypeface(cm.o());
        }
        textPaint.setColor(j6c.u0(this.b, this.c));
    }
}
