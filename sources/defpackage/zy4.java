package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class zy4 extends CharacterStyle {
    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.baselineShift = Math.round(textPaint.getTextSize() * 0.0375f) + textPaint.baselineShift;
    }
}
