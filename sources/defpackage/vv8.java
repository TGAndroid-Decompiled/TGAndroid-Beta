package defpackage;

import org.telegram.ui.ProfileActivity;
public final class vv8 implements Runnable {
    public final byte a;
    public final wv8 b;

    public vv8(wv8 wv8Var, byte b) {
        this.a = b;
        this.b = wv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wv8 wv8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = wv8Var.t0;
                jv8 jv8Var = profileActivity.T5;
                if (jv8Var != null) {
                    jv8Var.dismiss();
                    profileActivity.T5 = null;
                    return;
                }
                return;
            default:
                try {
                    tb9 currentListView = wv8Var.n0.O.getCurrentListView();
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
