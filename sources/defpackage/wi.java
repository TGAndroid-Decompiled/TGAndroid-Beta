package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class wi implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final FrameLayout d;
    public final Object e;

    public wi(int i, w61 w61Var, dz0 dz0Var, long j) {
        this.b = i;
        this.d = w61Var;
        this.e = dz0Var;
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
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new yh(i, (w61) frameLayout, (dz0) obj, this.c));
                return;
            default:
                zk1 zk1Var = (zk1) frameLayout;
                Activity activity = (Activity) obj;
                if (view.isEnabled()) {
                    w61 w61Var = zk1Var.M0;
                    if (!w61Var.U) {
                        w61Var.setLoading(true);
                        ?? tLMethod2 = new TLMethod();
                        int i2 = this.b;
                        tLMethod2.peer = mk7.w1(i2).n1(this.c);
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new wm(zk1Var, activity, (byte) 12));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public wi(zk1 zk1Var, int i, long j, Activity activity) {
        this.d = zk1Var;
        this.b = i;
        this.c = j;
        this.e = activity;
    }
}
