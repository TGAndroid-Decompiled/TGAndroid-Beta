package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class yq4 implements hf3 {
    public final b6 a;
    public final yb5 b;

    public yq4(b6 b6Var, GroupCallMessage groupCallMessage) {
        yb5 yb5Var = new yb5(b6Var.getContext());
        this.b = yb5Var;
        yb5Var.setBackgroundColor(fn2.o(-16777216, 34));
        nta ntaVar = yb5Var.w;
        ntaVar.setMaxLines(1);
        ntaVar.setSingleLine(true);
        ntaVar.setEllipsize(TextUtils.TruncateAt.END);
        yb5Var.set(groupCallMessage);
        yb5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(yb5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
