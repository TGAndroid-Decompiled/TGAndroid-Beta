package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zi3 implements ud5 {
    public final hd a;
    public final dk3 b;

    public zi3(dk3 dk3Var, hd hdVar) {
        this.b = dk3Var;
        this.a = hdVar;
    }

    @Override
    public final void a(vd5 vd5Var, final long j) {
        final e[] eVarArr = {vd5Var, null};
        gfc gfcVar = new gfc(this) {
            public final zi3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                zi3 zi3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        dk3 dk3Var = zi3Var.b;
                        Boolean bool = dk3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", dk3Var.H.has_username.booleanValue());
                            ii1 ii1Var = new ii1(bundle);
                            ii1Var.v0 = new t82(runnable, (byte) 18);
                            dk3Var.presentFragment(ii1Var);
                            eVarArr2[1] = ii1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        dk3 dk3Var2 = zi3Var.b;
                        dk3Var2.l5(dk3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new fe3(zi3Var, eVarArr2, (byte) 5));
                        return;
                }
            }
        };
        gfc gfcVar2 = new gfc(this) {
            public final zi3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                zi3 zi3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        dk3 dk3Var = zi3Var.b;
                        Boolean bool = dk3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", dk3Var.H.has_username.booleanValue());
                            ii1 ii1Var = new ii1(bundle);
                            ii1Var.v0 = new t82(runnable, (byte) 18);
                            dk3Var.presentFragment(ii1Var);
                            eVarArr2[1] = ii1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        dk3 dk3Var2 = zi3Var.b;
                        dk3Var2.l5(dk3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new fe3(zi3Var, eVarArr2, (byte) 5));
                        return;
                }
            }
        };
        hd hdVar = this.a;
        Utilities.u(0, gfcVar, gfcVar2, new g7c(this, hdVar, j, (byte) 2), new gfc(this) {
            public final zi3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                zi3 zi3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        dk3 dk3Var = zi3Var.b;
                        if (dk3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = dk3Var.getMessagesController().X1(Long.valueOf(dk3Var.I));
                            ce7 messagesController = dk3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = dk3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.d5(j, X1, tL_chatAdminRights, null, false, dk3Var, z2, true, null, runnable, new sd(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        dk3 dk3Var2 = zi3Var.b;
                        if (dk3Var2.H.user_admin_rights != null) {
                            ce7 messagesController2 = dk3Var2.getMessagesController();
                            long j2 = j;
                            dk3Var2.getMessagesController().d5(j2, pdc.h(dk3Var2.getAccountInstance().a).f(), yd2.n0(messagesController2.M0(Long.valueOf(j2)).admin_rights, dk3Var2.H.user_admin_rights), null, false, dk3Var2, false, true, null, runnable2, new sd(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new gfc(this) {
            public final zi3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                zi3 zi3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        dk3 dk3Var = zi3Var.b;
                        if (dk3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = dk3Var.getMessagesController().X1(Long.valueOf(dk3Var.I));
                            ce7 messagesController = dk3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = dk3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.d5(j, X1, tL_chatAdminRights, null, false, dk3Var, z2, true, null, runnable, new sd(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        dk3 dk3Var2 = zi3Var.b;
                        if (dk3Var2.H.user_admin_rights != null) {
                            ce7 messagesController2 = dk3Var2.getMessagesController();
                            long j2 = j;
                            dk3Var2.getMessagesController().d5(j2, pdc.h(dk3Var2.getAccountInstance().a).f(), yd2.n0(messagesController2.M0(Long.valueOf(j2)).admin_rights, dk3Var2.H.user_admin_rights), null, false, dk3Var2, false, true, null, runnable2, new sd(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new i7c(this, hdVar, j, eVarArr, (byte) 3));
    }
}
