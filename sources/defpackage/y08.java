package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class y08 implements Runnable {
    public final byte a;
    public final d18 b;
    public final String c;

    public y08(d18 d18Var, String str, byte b) {
        this.a = b;
        this.b = d18Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                k31.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                d18 d18Var = this.b;
                cn.g(this.c);
                b61.b0(d18Var.a).i(uo6.M0(2131746860, null)).j();
                return;
            case 2:
                k31.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                d18 d18Var2 = this.b;
                cn.g(this.c);
                b61.b0(d18Var2.a).i(uo6.M0(2131746860, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new kgd(this.c));
                return;
            case 5:
                d18 d18Var3 = this.b;
                String str = this.c;
                String str2 = d18Var3.a().r4.V1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = d18Var3.a.getParentActivity();
                k31.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                k31.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                d18 d18Var4 = this.b;
                String str3 = this.c;
                o08 o08Var = d18Var4.a;
                o.c(str3, o08Var.getCurrentAccount(), (FrameLayout) o08Var.getFragmentView(), null, d18Var4.b);
                return;
        }
    }
}
