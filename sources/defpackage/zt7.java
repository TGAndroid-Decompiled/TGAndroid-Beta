package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class zt7 implements Runnable {
    public final byte a;
    public final eu7 b;
    public final String c;

    public zt7(eu7 eu7Var, String str, byte b) {
        this.a = b;
        this.b = eu7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                eu7 eu7Var = this.b;
                bm.g(this.c);
                m41.b0(eu7Var.a).i(ki6.M0(2131746937, null)).j();
                return;
            case 2:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                eu7 eu7Var2 = this.b;
                bm.g(this.c);
                m41.b0(eu7Var2.a).i(ki6.M0(2131746937, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new x4d(this.c));
                return;
            case 5:
                eu7 eu7Var3 = this.b;
                String str = this.c;
                String str2 = eu7Var3.a().n4.P1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = eu7Var3.a.getParentActivity();
                v11.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                v11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                eu7 eu7Var4 = this.b;
                String str3 = this.c;
                pt7 pt7Var = eu7Var4.a;
                o.c(str3, pt7Var.getCurrentAccount(), (FrameLayout) pt7Var.getFragmentView(), null, eu7Var4.b);
                return;
        }
    }
}
