package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class ww8 extends URLSpan {
    public final String a;
    public final fx8 b;

    public ww8(fx8 fx8Var, String str, String str2) {
        super(str);
        this.b = fx8Var;
        this.a = str2;
    }

    @Override
    public final void onClick(View view) {
        k11.u(this.b.e.getParentActivity(), this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
