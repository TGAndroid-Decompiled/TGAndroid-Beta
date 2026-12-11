package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class ws7 implements Runnable {
    public final byte a;
    public final bt7 b;
    public final String c;

    public ws7(bt7 bt7Var, String str, byte b) {
        this.a = b;
        this.b = bt7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                bt7 bt7Var = this.b;
                am.g(this.c);
                m41.b0(bt7Var.a).i(jh6.M0(2131746953, null)).j();
                return;
            case 2:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                bt7 bt7Var2 = this.b;
                am.g(this.c);
                m41.b0(bt7Var2.a).i(jh6.M0(2131746953, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new p2d(this.c));
                return;
            case 5:
                bt7 bt7Var3 = this.b;
                String str = this.c;
                String str2 = bt7Var3.a().n4.Q1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = bt7Var3.a.getParentActivity();
                v11.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                v11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                bt7 bt7Var4 = this.b;
                String str3 = this.c;
                ms7 ms7Var = bt7Var4.a;
                o.c(str3, ms7Var.getCurrentAccount(), (FrameLayout) ms7Var.getFragmentView(), null, bt7Var4.b);
                return;
        }
    }
}
