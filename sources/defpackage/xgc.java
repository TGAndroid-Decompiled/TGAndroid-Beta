package defpackage;

import android.text.TextPaint;
public final class xgc extends wgc {
    public xgc(String str) {
        super(str.replace((char) 8238, ' '), (fvb) null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setTypeface(bm.o());
        textPaint.setUnderlineText(false);
    }
}
