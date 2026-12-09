package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class x2b extends h61 {
    public final iwb Q;
    public String R;
    public int S;

    public x2b(Context context, iwb iwbVar) {
        super(context);
        this.Q = iwbVar;
        lxb.X(this, nwb.G6, iwbVar);
        setTextSize(1, 14.0f);
        setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
    }

    public final void e(String str, int i, a0b a0bVar) {
        qz8 qz8Var;
        if (str == this.R && this.S == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dy3.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String J0 = fc.J0(i);
        if (a0bVar != null) {
            qz8Var = new qz8(this, a0bVar, i, (byte) 16);
        } else {
            qz8Var = null;
        }
        append.append((CharSequence) i61.b(J0, qz8Var, this.Q, null));
        setText(spannableStringBuilder);
        this.R = str;
        this.S = i;
    }
}
