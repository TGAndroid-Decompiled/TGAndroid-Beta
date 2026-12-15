package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class wt7 implements Runnable {
    public final byte a;
    public final bu7 b;
    public final String c;

    public wt7(bu7 bu7Var, String str, byte b) {
        this.a = b;
        this.b = bu7Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 1:
                bu7 bu7Var = this.b;
                bm.g(this.c);
                m41.b0(bu7Var.a).i(hi6.M0(2131746937, null)).j();
                return;
            case 2:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                return;
            case 3:
                bu7 bu7Var2 = this.b;
                bm.g(this.c);
                m41.b0(bu7Var2.a).i(hi6.M0(2131746937, null)).j();
                return;
            case 4:
                this.b.a.presentFragment(new t4d(this.c));
                return;
            case 5:
                bu7 bu7Var3 = this.b;
                String str = this.c;
                String str2 = bu7Var3.a().n4.P1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Activity parentActivity = bu7Var3.a.getParentActivity();
                v11.w(parentActivity, str2 + Uri.encode(str), false);
                return;
            case 6:
                v11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                return;
            default:
                bu7 bu7Var4 = this.b;
                String str3 = this.c;
                mt7 mt7Var = bu7Var4.a;
                o.c(str3, mt7Var.getCurrentAccount(), (FrameLayout) mt7Var.getFragmentView(), null, bu7Var4.b);
                return;
        }
    }
}
