package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.LineHeightSpan;
import android.text.style.MetricAffectingSpan;
public final class wa4 extends MetricAffectingSpan implements LeadingMarginSpan, LineHeightSpan {
    public final float a;

    public wa4(float f) {
        this.a = f;
    }

    @Override
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (i <= spanned.getSpanStart(this)) {
                fontMetricsInt.ascent -= hl.M(10.0f);
                fontMetricsInt.top -= hl.M(10.0f);
            }
            if (i2 >= spanned.getSpanEnd(this)) {
                fontMetricsInt.descent = hl.M(10.0f) + fontMetricsInt.descent;
                fontMetricsInt.bottom = hl.M(10.0f) + fontMetricsInt.bottom;
            }
        }
    }

    @Override
    public final int getLeadingMargin(boolean z) {
        return hl.M(2.0f);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTextSize(this.a);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTextSize(this.a);
        textPaint.setTextScaleX(1.0f);
    }

    @Override
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }
}
