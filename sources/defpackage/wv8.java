package defpackage;

import org.telegram.ui.ProfileActivity;
public final class wv8 implements Runnable {
    public final byte a;
    public final xv8 b;

    public wv8(xv8 xv8Var, byte b) {
        this.a = b;
        this.b = xv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xv8 xv8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = xv8Var.t0;
                kv8 kv8Var = profileActivity.T5;
                if (kv8Var != null) {
                    kv8Var.dismiss();
                    profileActivity.T5 = null;
                    return;
                }
                return;
            default:
                try {
                    ub9 currentListView = xv8Var.n0.O.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
        }
    }
}
