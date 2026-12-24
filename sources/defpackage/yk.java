package defpackage;

import android.widget.TextView;
public final class yk extends vj6 {
    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(u24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
    }
}
