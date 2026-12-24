package defpackage;

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_disablePeerConnectedBot;
public final class w61 implements Runnable {
    public final byte a;
    public final x61 b;

    public w61(x61 x61Var, byte b) {
        this.a = b;
        this.b = x61Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x61 x61Var = this.b;
        switch (b) {
            case 0:
                x61Var.b();
                return;
            case 1:
                TLMethod_account_disablePeerConnectedBot tLMethod_account_disablePeerConnectedBot = new TLMethod_account_disablePeerConnectedBot();
                int i = x61Var.a;
                tLMethod_account_disablePeerConnectedBot.peer = pq7.v1(i).m1(x61Var.s);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_disablePeerConnectedBot, null);
                SharedPreferences.Editor edit = pq7.v1(i).c4.edit();
                SharedPreferences.Editor remove = edit.remove("dialog_botid" + x61Var.s);
                SharedPreferences.Editor remove2 = remove.remove("dialog_boturl" + x61Var.s);
                remove2.remove("dialog_botflags" + x61Var.s).apply();
                j38.f(i).k(82, Long.valueOf(x61Var.s));
                y61.a(i).f = false;
                return;
            default:
                m31.u(x61Var.getContext(), x61Var.y);
                return;
        }
    }
}
