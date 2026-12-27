package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
public final class zt9 extends TextView {
    public final hr2 a;

    public zt9(Context context, krd krdVar) {
        super(context);
        int i = ord.s8;
        int u0 = ord.u0(i, krdVar);
        qsd.X(this, i, krdVar);
        e4a X = ord.X(ord.q1(0.08f, u0), ord.q1(0.15f, u0), an.M(13.0f), an.M(13.0f));
        msd K = qsd.K(0.08f, i);
        msd K2 = qsd.K(0.15f, i);
        setBackground(X);
        qsd.j(this, X, K, K2, krdVar);
        setPadding(an.M(11.0f), 0, an.M(11.0f), 0);
        setGravity(17);
        setTypeface(an.o());
        m6h.a(this);
        hr2 hr2Var = new hr2(2131230877, 0);
        this.a = hr2Var;
        hr2Var.K = 0.8f;
        hr2Var.r = 0.0f;
        hr2Var.s = an.M(1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(26.0f), 1073741824));
    }

    public void setSorting(defpackage.iu9 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt9.setSorting(iu9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
