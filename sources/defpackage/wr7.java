package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class wr7 implements Runnable {
    public final byte a;
    public final bs7 b;
    public final String c;

    public wr7(bs7 bs7Var, String str, byte b) {
        this.a = b;
        this.b = bs7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                l11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                bs7 bs7Var = this.b;
                pl.g(this.c);
                c41.b0(bs7Var.a).i(ag6.M0(2131746969, null)).j();
                return;
            case 2:
                l11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                bs7 bs7Var2 = this.b;
                pl.g(this.c);
                c41.b0(bs7Var2.a).i(ag6.M0(2131746969, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new x1d(this.c));
                return;
            case 5:
                bs7 bs7Var3 = this.b;
                String str = this.c;
                String str2 = bs7Var3.a().n4.R1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = bs7Var3.a.getParentActivity();
                l11.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                l11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                bs7 bs7Var4 = this.b;
                String str3 = this.c;
                lr7 lr7Var = bs7Var4.a;
                o.c(str3, lr7Var.getCurrentAccount(), (FrameLayout) lr7Var.getFragmentView(), null, bs7Var4.b);
                return;
        }
    }
}
