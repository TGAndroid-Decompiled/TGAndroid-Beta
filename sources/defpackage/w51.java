package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class w51 implements Runnable {
    public final byte a;
    public final x51 b;

    public w51(x51 x51Var, byte b) {
        this.a = b;
        this.b = x51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x51 x51Var = this.b;
        switch (b) {
            case 0:
                x51Var.b();
                return;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = x51Var.a;
                disablepeerconnectedbot.peer = ep7.s1(i).j1(x51Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                SharedPreferences.Editor edit = ep7.s1(i).c4.edit();
                SharedPreferences.Editor remove = edit.remove("dialog_botid" + x51Var.s);
                SharedPreferences.Editor remove2 = remove.remove("dialog_boturl" + x51Var.s);
                remove2.remove("dialog_botflags" + x51Var.s).apply();
                v18.f(i).k(82, Long.valueOf(x51Var.s));
                y51.a(i).f = false;
                return;
            default:
                l21.u(x51Var.getContext(), x51Var.y);
                return;
        }
    }
}
