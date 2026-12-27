package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
public final class wdb extends v71 {
    public final krd T;
    public String U;
    public int V;

    public wdb(Context context, krd krdVar) {
        super(context);
        this.T = krdVar;
        qsd.X(this, ord.A6, krdVar);
        setTextSize(1, 14.0f);
        setPadding(0, an.M(4.0f), 0, an.M(4.0f));
    }

    public final void f(String str, int i, tab tabVar) {
        p89 p89Var;
        if (str == this.U && this.V == i) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(p24.m(str, getPaint().getFontMetricsInt(), false, null, 0));
        SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) " ");
        String R0 = fc.R0(i);
        if (tabVar != null) {
            p89Var = new p89(this, tabVar, i, (byte) 18);
        } else {
            p89Var = null;
        }
        append.append((CharSequence) w71.b(R0, p89Var, this.T, null));
        setText(spannableStringBuilder);
        this.U = str;
        this.V = i;
    }
}
