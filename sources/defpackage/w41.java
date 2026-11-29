package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class w41 implements Runnable {
    public final byte a;
    public final x41 b;

    public w41(x41 x41Var, byte b) {
        this.a = b;
        this.b = x41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x41 x41Var = this.b;
        switch (b) {
            case 0:
                x41Var.b();
                return;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = x41Var.a;
                disablepeerconnectedbot.peer = ye7.t1(i).k1(x41Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                SharedPreferences.Editor edit = ye7.t1(i).X3.edit();
                SharedPreferences.Editor remove = edit.remove("dialog_botid" + x41Var.s);
                SharedPreferences.Editor remove2 = remove.remove("dialog_boturl" + x41Var.s);
                remove2.remove("dialog_botflags" + x41Var.s).apply();
                op7.f(i).k(80, Long.valueOf(x41Var.s));
                y41.a(i).f = false;
                return;
            default:
                m11.u(x41Var.getContext(), x41Var.y);
                return;
        }
    }
}
