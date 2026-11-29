package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class yq4 implements eg3 {
    public final b6 a;
    public final pb5 b;

    public yq4(b6 b6Var, GroupCallMessage groupCallMessage) {
        pb5 pb5Var = new pb5(b6Var.getContext());
        this.b = pb5Var;
        pb5Var.setBackgroundColor(co2.p(-16777216, 34));
        osa osaVar = pb5Var.w;
        osaVar.setMaxLines(1);
        osaVar.setSingleLine(true);
        osaVar.setEllipsize(TextUtils.TruncateAt.END);
        pb5Var.set(groupCallMessage);
        pb5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(pb5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
