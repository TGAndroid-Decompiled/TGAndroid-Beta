package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class xja implements RequestDelegate {
    public final byte a;
    public final SessionsActivity b;

    public xja(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                bm.f3(new bfa(sessionsActivity, (byte) 4));
                return;
            case 1:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        zu2.u(null, 2131754270, m41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        zu2.u(null, 2131743437, m41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.q0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.q0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.q0(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    ilc h = ilc.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        oj7.s1(i).l4(joa.e, joa.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                return;
            case 2:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        zu2.u(null, 2131754270, m41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        zu2.u(null, 2131743437, m41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.q0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.q0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.q0(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    ilc h2 = ilc.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        oj7.s1(i2).l4(joa.e, joa.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        zu2.u(null, 2131754270, m41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        zu2.u(null, 2131743437, m41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.q0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.q0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    zu2.u(null, 2131754275, m41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.q0(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
