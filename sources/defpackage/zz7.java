package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class zz7 implements Runnable {
    public final byte a;
    public final e08 b;
    public final String c;

    public zz7(e08 e08Var, String str, byte b) {
        this.a = b;
        this.b = e08Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                l21.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                e08 e08Var = this.b;
                cm.g(this.c);
                d51.b0(e08Var.a).i(on6.M0(2131746901, null)).j();
                return;
            case 2:
                l21.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                e08 e08Var2 = this.b;
                cm.g(this.c);
                d51.b0(e08Var2.a).i(on6.M0(2131746901, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new ffd(this.c));
                return;
            case 5:
                e08 e08Var3 = this.b;
                String str = this.c;
                String str2 = e08Var3.a().q4.Q1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = e08Var3.a.getParentActivity();
                l21.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                l21.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                e08 e08Var4 = this.b;
                String str3 = this.c;
                pz7 pz7Var = e08Var4.a;
                o.c(str3, pz7Var.getCurrentAccount(), (FrameLayout) pz7Var.getFragmentView(), null, e08Var4.b);
                return;
        }
    }
}
