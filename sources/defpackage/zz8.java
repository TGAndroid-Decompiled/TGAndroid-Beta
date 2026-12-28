package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
public final class zz8 extends URLSpan {
    public final String a;
    public final i09 b;

    public zz8(i09 i09Var, String str, String str2) {
        super(str);
        this.b = i09Var;
        this.a = str2;
    }

    @Override
    public final void onClick(View view) {
        e21.u(this.b.e.getParentActivity(), this.a);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(true);
    }
}
