package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
public final class zsa implements Runnable {
    public final byte a;
    public final eta b;

    public zsa(eta etaVar, byte b) {
        this.a = b;
        this.b = etaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eta etaVar = this.b;
        switch (b) {
            case 0:
                if (etaVar.a) {
                    ConnectionsManager.native_setSimBindFrozen(etaVar.currentAccount, false);
                }
                etaVar.a = false;
                etaVar.c = null;
                etaVar.Q = -1;
                etaVar.d = -1;
                synchronized (etaVar) {
                    etaVar.e = 0L;
                }
                etaVar.f.clear();
                etaVar.w = 0;
                etaVar.s = 0;
                etaVar.r = 0;
                etaVar.h = 0;
                etaVar.n = null;
                etaVar.b = false;
                etaVar.M = false;
                etaVar.V = false;
                etaVar.H = false;
                etaVar.y = false;
                etaVar.x = false;
                etaVar.K = 0L;
                etaVar.L = null;
                etaVar.U = null;
                etaVar.S = null;
                etaVar.T = 0;
                if (etaVar.W != null) {
                    Utilities.d.a(etaVar.W);
                    etaVar.W = null;
                }
                if (etaVar.J != null) {
                    Utilities.d.a(etaVar.J);
                    etaVar.J = null;
                }
                gta gtaVar = etaVar.R;
                gtaVar.i = null;
                gtaVar.f = 0;
                gtaVar.e = 0;
                if (!gtaVar.g) {
                    gtaVar.b();
                }
                ss6.j(etaVar.z().edit().remove("simb_frozen").remove("simb_state").remove("simb_anchor").remove("simb_seq"), "simb_outbox", "simb_last_report", "simb_next_check_done", "simb_prompted").remove("simb_outcome").remove("simb_state_time").remove("simb_corr").apply();
                nm.h3(new zsa(etaVar, (byte) 4));
                return;
            case 1:
                etaVar.v("frozen by server");
                etaVar.F(true);
                return;
            case 2:
                gta gtaVar2 = etaVar.R;
                if (!gtaVar2.g) {
                    if (gtaVar2.f()) {
                        n7c n7cVar = gtaVar2.i;
                        if (n7cVar != null) {
                            gtaVar2.d(n7cVar);
                            gtaVar2.i = null;
                        }
                        gtaVar2.l();
                    } else {
                        gtaVar2.i = null;
                        gtaVar2.e();
                        if (!gtaVar2.b.isEmpty()) {
                            gtaVar2.b();
                        }
                    }
                }
                if (etaVar.getMessagesController().r4.B.f) {
                    nm.h3(new yt6((byte) 26));
                    if (etaVar.x && etaVar.c == null && !etaVar.H) {
                        etaVar.u(null);
                        return;
                    } else {
                        etaVar.y();
                        return;
                    }
                }
                return;
            case 3:
                etaVar.getMessagesController().Z0();
                yv7.f(etaVar.currentAccount).k(205, new Object[0]);
                return;
            case 4:
                yv7.f(etaVar.currentAccount).k(204, new Object[0]);
                return;
            case 5:
                yv7.f(etaVar.currentAccount).k(206, new Object[0]);
                return;
            case 6:
                etaVar.W = null;
                etaVar.h("subscription_changed", null, null);
                return;
            case 7:
                etaVar.y();
                return;
            case 8:
                if (!etaVar.a && !etaVar.b) {
                    etaVar.b = true;
                    etaVar.v("401 while unfrozen, reading the state");
                    etaVar.u(new zsa(etaVar, (byte) 1));
                    return;
                }
                return;
            case 9:
                etaVar.h("background", null, null);
                return;
            case 10:
                etaVar.u(null);
                return;
            case 11:
                if (etaVar.getUserConfig().o()) {
                    if (etaVar.r()) {
                        etaVar.d("push", true);
                        return;
                    } else {
                        etaVar.u(null);
                        return;
                    }
                }
                return;
            default:
                if (etaVar.U == null) {
                    String format = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
                    etaVar.U = format;
                    etaVar.h("recovery", "verify_shown", format);
                    etaVar.D();
                    return;
                }
                return;
        }
    }
}
