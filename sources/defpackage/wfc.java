package defpackage;

import android.text.TextPaint;
public final class wfc extends vfc {
    public wfc(String str) {
        super(str.replace((char) 8238, ' '), (cub) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(pl.o());
        textPaint.setUnderlineText(false);
    }
}
