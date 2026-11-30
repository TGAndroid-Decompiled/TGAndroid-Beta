package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class x31 implements Runnable {
    public final byte a;
    public final y31 b;

    public x31(y31 y31Var, byte b) {
        this.a = b;
        this.b = y31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y31 y31Var = this.b;
        switch (b) {
            case 0:
                y31Var.b();
                return;
            case 1:
                TL_account.disablePeerConnectedBot disablepeerconnectedbot = new TL_account.disablePeerConnectedBot();
                int i = y31Var.a;
                disablepeerconnectedbot.peer = ce7.s1(i).j1(y31Var.s);
                ConnectionsManager.getInstance(i).sendRequest(disablepeerconnectedbot, null);
                SharedPreferences.Editor edit = ce7.s1(i).X3.edit();
                SharedPreferences.Editor remove = edit.remove("dialog_botid" + y31Var.s);
                SharedPreferences.Editor remove2 = remove.remove("dialog_boturl" + y31Var.s);
                remove2.remove("dialog_botflags" + y31Var.s).apply();
                ep7.f(i).k(80, Long.valueOf(y31Var.s));
                z31.a(i).f = false;
                return;
            default:
                n01.u(y31Var.getContext(), y31Var.y);
                return;
        }
    }
}
