package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;
public final class xs4 implements ug3 {
    public final b6 a;
    public final zd5 b;

    public xs4(b6 b6Var, GroupCallMessage groupCallMessage) {
        zd5 zd5Var = new zd5(b6Var.getContext());
        this.b = zd5Var;
        zd5Var.setBackgroundColor(mo2.o(-16777216, 34));
        ywa ywaVar = zd5Var.w;
        ywaVar.setMaxLines(1);
        ywaVar.setSingleLine(true);
        ywaVar.setEllipsize(TextUtils.TruncateAt.END);
        zd5Var.set(groupCallMessage);
        zd5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(zd5Var);
    }

    @Override
    public final void a() {
        this.a.removeView(this.b);
    }
}
