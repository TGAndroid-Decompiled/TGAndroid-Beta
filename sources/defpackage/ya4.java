package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
public final class ya4 extends InputFilter.LengthFilter {
    public final ab4 a;

    public ya4(ab4 ab4Var) {
        super(128);
        this.a = ab4Var;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            cn.D3(this.a.a);
            tz0.APP_ERROR.a();
        }
        return filter;
    }
}
