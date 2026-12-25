package defpackage;

import android.text.InputFilter;
import android.text.Spanned;
public final class wa4 extends InputFilter.LengthFilter {
    public final ya4 a;

    public wa4(ya4 ya4Var) {
        super(128);
        this.a = ya4Var;
    }

    @Override
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        CharSequence filter = super.filter(charSequence, i, i2, spanned, i3, i4);
        if (filter != null && filter.length() == 0) {
            cn.D3(this.a.a);
            sz0.APP_ERROR.a();
        }
        return filter;
    }
}
