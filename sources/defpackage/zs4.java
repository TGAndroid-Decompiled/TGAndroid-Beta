package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class zs4 implements ah3 {
    public final b6 a;
    public final fe5 b;

    public zs4(b6 b6Var, GroupCallMessage groupCallMessage) {
        fe5 fe5Var = new fe5(b6Var.getContext());
        this.b = fe5Var;
        fe5Var.setBackgroundColor(qo2.o(-16777216, 34));
        hxa hxaVar = fe5Var.w;
        hxaVar.setMaxLines(1);
        hxaVar.setSingleLine(true);
        hxaVar.setEllipsize(TextUtils.TruncateAt.END);
        fe5Var.set(groupCallMessage);
        fe5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(fe5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
