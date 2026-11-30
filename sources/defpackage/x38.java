package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class x38 extends ClickableSpan {
    public final g48 a;

    public x38(g48 g48Var) {
        this.a = g48Var;
    }

    @Override
    public final void onClick(View view) {
        g48 g48Var = this.a;
        n01.u(g48Var.getParentActivity(), g48Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(hl.o());
    }
}
