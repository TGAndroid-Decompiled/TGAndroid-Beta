package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xk3 implements ii5 {
    public final ce a;
    public final am3 b;

    public xk3(am3 am3Var, ce ceVar) {
        this.b = am3Var;
        this.a = ceVar;
    }

    @Override
    public final void a(ji5 ji5Var, final long j) {
        final e[] eVarArr = {ji5Var, null};
        xkc xkcVar = new xkc(this) {
            public final xk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                xk3 xk3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        am3 am3Var = xk3Var.b;
                        Boolean bool = am3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", am3Var.H.has_username.booleanValue());
                            pj1 pj1Var = new pj1(bundle);
                            pj1Var.u0 = new ia2(runnable, (byte) 18);
                            am3Var.presentFragment(pj1Var);
                            eVarArr2[1] = pj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        am3 am3Var2 = xk3Var.b;
                        am3Var2.n5(am3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new fg3(xk3Var, eVarArr2, (byte) 5));
                        return;
                }
            }
        };
        xkc xkcVar2 = new xkc(this) {
            public final xk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                xk3 xk3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        am3 am3Var = xk3Var.b;
                        Boolean bool = am3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", am3Var.H.has_username.booleanValue());
                            pj1 pj1Var = new pj1(bundle);
                            pj1Var.u0 = new ia2(runnable, (byte) 18);
                            am3Var.presentFragment(pj1Var);
                            eVarArr2[1] = pj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        am3 am3Var2 = xk3Var.b;
                        am3Var2.n5(am3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new fg3(xk3Var, eVarArr2, (byte) 5));
                        return;
                }
            }
        };
        ce ceVar = this.a;
        Utilities.u(0, xkcVar, xkcVar2, new vcc(this, ceVar, j, (byte) 2), new xkc(this) {
            public final xk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                xk3 xk3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        am3 am3Var = xk3Var.b;
                        if (am3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = am3Var.getMessagesController().X1(Long.valueOf(am3Var.I));
                            li7 messagesController = am3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = am3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, am3Var, z2, true, null, runnable, new ne(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        am3 am3Var2 = xk3Var.b;
                        if (am3Var2.H.user_admin_rights != null) {
                            li7 messagesController2 = am3Var2.getMessagesController();
                            long j2 = j;
                            am3Var2.getMessagesController().e5(j2, djc.h(am3Var2.getAccountInstance().a).f(), of2.q0(messagesController2.M0(Long.valueOf(j2)).admin_rights, am3Var2.H.user_admin_rights), null, false, am3Var2, false, true, null, runnable2, new ne(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new xkc(this) {
            public final xk3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                xk3 xk3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        am3 am3Var = xk3Var.b;
                        if (am3Var.H.bot_admin_rights != null) {
                            TLRPC.User X1 = am3Var.getMessagesController().X1(Long.valueOf(am3Var.I));
                            li7 messagesController = am3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = am3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, am3Var, z2, true, null, runnable, new ne(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        am3 am3Var2 = xk3Var.b;
                        if (am3Var2.H.user_admin_rights != null) {
                            li7 messagesController2 = am3Var2.getMessagesController();
                            long j2 = j;
                            am3Var2.getMessagesController().e5(j2, djc.h(am3Var2.getAccountInstance().a).f(), of2.q0(messagesController2.M0(Long.valueOf(j2)).admin_rights, am3Var2.H.user_admin_rights), null, false, am3Var2, false, true, null, runnable2, new ne(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new xcc(this, ceVar, j, eVarArr, (byte) 3));
    }
}
