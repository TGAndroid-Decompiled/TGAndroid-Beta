package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
public final class y54 extends InputFilter.LengthFilter {
    public final a64 a;

    public y54(a64 a64Var) {
        super(128);
        this.a = a64Var;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            ol.A3(this.a.a);
            vx0.APP_ERROR.a();
        }
        return filter;
    }
}
