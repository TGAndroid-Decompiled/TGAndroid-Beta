package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
public final class x48 extends ClickableSpan {
    public final h58 a;

    public x48(h58 h58Var) {
        this.a = h58Var;
    }

    @Override
    public final void onClick(View view) {
        h58 h58Var = this.a;
        y01.u(h58Var.getParentActivity(), h58Var.E.privacy_policy_url);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(gl.o());
    }
}
