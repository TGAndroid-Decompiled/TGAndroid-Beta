package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class zi implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final FrameLayout d;
    public final Object e;

    public zi(int i, k61 k61Var, sy0 sy0Var, long j) {
        this.b = i;
        this.d = k61Var;
        this.e = sy0Var;
        this.c = j;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.e;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                ?? tLMethod = new TLMethod();
                tLMethod.random_id = Utilities.b.nextInt();
                int i = this.b;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ai(i, (k61) frameLayout, (sy0) obj, this.c));
                return;
            default:
                gk1 gk1Var = (gk1) frameLayout;
                Activity activity = (Activity) obj;
                if (view.isEnabled()) {
                    k61 k61Var = gk1Var.M0;
                    if (!k61Var.U) {
                        k61Var.setLoading(true);
                        ?? tLMethod2 = new TLMethod();
                        int i2 = this.b;
                        tLMethod2.peer = gg7.w1(i2).n1(this.c);
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new ym(gk1Var, activity, (byte) 12));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public zi(gk1 gk1Var, int i, long j, Activity activity) {
        this.d = gk1Var;
        this.b = i;
        this.c = j;
        this.e = activity;
    }
}
