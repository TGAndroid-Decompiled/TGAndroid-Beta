package defpackage;

import android.text.SpannableStringBuilder;
import android.util.SparseArray;
public abstract class zh3 {
    public static final SparseArray a = new SparseArray(6);

    public static SpannableStringBuilder a(int i, CharSequence charSequence, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        if (charSequence instanceof SpannableStringBuilder) {
            spannableStringBuilder = (SpannableStringBuilder) charSequence;
        } else {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        }
        if (z) {
            spannableStringBuilder.insert(0, (CharSequence) "* \u2068");
        } else {
            spannableStringBuilder.insert(0, (CharSequence) "* ");
        }
        SparseArray sparseArray = a;
        ro2 ro2Var = (ro2) sparseArray.get(i);
        if (ro2Var == null) {
            ro2Var = new ro2(i, 0);
            ro2Var.a(svb.Xl);
            sparseArray.put(i, ro2Var);
        }
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
        if (z) {
            spannableStringBuilder.append((char) 8297);
        }
        return spannableStringBuilder;
    }
}
