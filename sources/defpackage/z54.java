package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
public final class z54 extends InputFilter.LengthFilter {
    public final b64 a;

    public z54(b64 b64Var) {
        super(128);
        this.a = b64Var;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            pl.B3(this.a.a);
            wx0.APP_ERROR.a();
        }
        return filter;
    }
}
