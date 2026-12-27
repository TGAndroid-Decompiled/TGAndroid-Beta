package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class y3b implements Runnable {
    public final byte a;
    public final c4b b;

    public y3b(c4b c4bVar, byte b) {
        this.a = b;
        this.b = c4bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c4b c4bVar = this.b;
        switch (b) {
            case 0:
                if (c4bVar.a) {
                    ConnectionsManager.native_setSimBindFrozen(c4bVar.currentAccount, false);
                }
                c4bVar.a = false;
                c4bVar.c = null;
                c4bVar.Q = -1;
                c4bVar.d = -1;
                synchronized (c4bVar) {
                    c4bVar.e = 0L;
                }
                c4bVar.f.clear();
                c4bVar.w = 0;
                c4bVar.s = 0;
                c4bVar.r = 0;
                c4bVar.h = 0;
                c4bVar.n = null;
                c4bVar.b = false;
                c4bVar.M = false;
                c4bVar.V = false;
                c4bVar.H = false;
                c4bVar.y = false;
                c4bVar.x = false;
                c4bVar.K = 0L;
                c4bVar.L = null;
                c4bVar.U = null;
                c4bVar.S = null;
                c4bVar.T = 0;
                if (c4bVar.W != null) {
                    Utilities.d.a(c4bVar.W);
                    c4bVar.W = null;
                }
                if (c4bVar.J != null) {
                    Utilities.d.a(c4bVar.J);
                    c4bVar.J = null;
                }
                e4b e4bVar = c4bVar.R;
                e4bVar.i = null;
                e4bVar.f = 0;
                e4bVar.e = 0;
                if (!e4bVar.g) {
                    e4bVar.b();
                }
                qz6.i(c4bVar.z().edit().remove("simb_frozen").remove("simb_state").remove("simb_anchor").remove("simb_seq"), "simb_outbox", "simb_last_report", "simb_next_check_done", "simb_prompted").remove("simb_outcome").remove("simb_state_time").remove("simb_corr").apply();
                an.h3(new y3b(c4bVar, (byte) 4));
                return;
            case 1:
                c4bVar.v("frozen by server");
                c4bVar.F(true);
                return;
            case 2:
                e4b e4bVar2 = c4bVar.R;
                if (!e4bVar2.g) {
                    if (e4bVar2.f()) {
                        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = e4bVar2.i;
                        if (inputsimbinddiagnosticevent != null) {
                            e4bVar2.d(inputsimbinddiagnosticevent);
                            e4bVar2.i = null;
                        }
                        e4bVar2.l();
                    } else {
                        e4bVar2.i = null;
                        e4bVar2.e();
                        if (!e4bVar2.b.isEmpty()) {
                            e4bVar2.b();
                        }
                    }
                }
                if (c4bVar.getMessagesController().r4.C.f) {
                    an.h3(new w07((byte) 26));
                    if (c4bVar.x && c4bVar.c == null && !c4bVar.H) {
                        c4bVar.u(null);
                        return;
                    } else {
                        c4bVar.y();
                        return;
                    }
                }
                return;
            case 3:
                c4bVar.getMessagesController().Z0();
                e38.f(c4bVar.currentAccount).k(205, new Object[0]);
                return;
            case 4:
                e38.f(c4bVar.currentAccount).k(204, new Object[0]);
                return;
            case 5:
                e38.f(c4bVar.currentAccount).k(206, new Object[0]);
                return;
            case 6:
                c4bVar.W = null;
                c4bVar.h("subscription_changed", null, null);
                return;
            case 7:
                c4bVar.y();
                return;
            case 8:
                if (!c4bVar.a && !c4bVar.b) {
                    c4bVar.b = true;
                    c4bVar.v("401 while unfrozen, reading the state");
                    c4bVar.u(new y3b(c4bVar, (byte) 1));
                    return;
                }
                return;
            case 9:
                c4bVar.h("background", null, null);
                return;
            case 10:
                c4bVar.u(null);
                return;
            case 11:
                if (c4bVar.getUserConfig().o()) {
                    if (c4bVar.r()) {
                        c4bVar.d("push", true);
                        return;
                    } else {
                        c4bVar.u(null);
                        return;
                    }
                }
                return;
            default:
                if (c4bVar.U == null) {
                    String format = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
                    c4bVar.U = format;
                    c4bVar.h("recovery", "verify_shown", format);
                    c4bVar.D();
                    return;
                }
                return;
        }
    }
}
