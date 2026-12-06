package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
public final class yj9 extends TextView {
    public final ro2 a;
    public final int b;
    public final boolean c;

    public yj9(nvb nvbVar, Context context, boolean z) {
        super(context);
        this.c = z;
        if (z) {
            qwb.X(this, svb.G6, nvbVar);
            setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
            setTextSize(1, 15.0f);
            this.b = ul.M(40.0f);
        } else {
            int i = svb.y8;
            int w0 = svb.w0(i, nvbVar);
            qwb.X(this, i, nvbVar);
            kg0 Z = svb.Z(svb.r1(0.08f, w0), svb.r1(0.15f, w0), ul.M(13.0f), ul.M(13.0f));
            mwb K = qwb.K(0.08f, i);
            mwb K2 = qwb.K(0.15f, i);
            setBackground(Z);
            qwb.j(this, Z, K, K2, nvbVar);
            setPadding(ul.M(11.0f), 0, ul.M(11.0f), 0);
            this.b = ul.M(26.0f);
        }
        setGravity(17);
        setTypeface(ul.o());
        if (!z) {
            b7f.a(this);
        }
        ro2 ro2Var = new ro2(2131230876, 0);
        this.a = ro2Var;
        ro2Var.H = 0.8f;
        ro2Var.r = 0.0f;
        ro2Var.s = ul.M(1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.b, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.c && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public void setSorting(defpackage.fk9 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj9.setSorting(fk9):void");
    }

    public void setValue(CharSequence charSequence) {
        SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) " v");
        int length = append.length();
        append.setSpan(this.a, append.length() - 1, length, 33);
        setText(append);
    }
}
