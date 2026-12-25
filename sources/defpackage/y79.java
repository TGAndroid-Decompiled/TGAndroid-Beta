package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class y79 extends URLSpan {
    public final String a;
    public final h89 b;

    public y79(h89 h89Var, String str, String str2) {
        super(str);
        this.b = h89Var;
        this.a = str2;
    }

    @Override
    public final void onClick(View view) {
        k31.u(this.b.e.getParentActivity(), this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
