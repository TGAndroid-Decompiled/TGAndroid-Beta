package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
public final class x64 extends InputFilter.LengthFilter {
    public final z64 a;

    public x64(z64 z64Var) {
        super(128);
        this.a = z64Var;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            bm.C3(this.a.a);
            gy0.APP_ERROR.a();
        }
        return filter;
    }
}
