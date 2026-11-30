package defpackage;

import android.text.TextPaint;
public final class yac extends xac {
    public yac(String str) {
        super(str.replace((char) 8238, ' '), (hpb) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(gl.o());
        textPaint.setUnderlineText(false);
    }
}
