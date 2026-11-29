package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xj3 implements qe5 {
    public final ie a;
    public final bl3 b;

    public xj3(bl3 bl3Var, ie ieVar) {
        this.b = bl3Var;
        this.a = ieVar;
    }

    @Override
    public final void a(re5 re5Var, final long j) {
        final e[] eVarArr = {re5Var, null};
        rfc rfcVar = new rfc(this) {
            public final xj3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                xj3 xj3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        bl3 bl3Var = xj3Var.b;
                        Boolean bool = bl3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", bl3Var.H.has_username.booleanValue());
                            gj1 gj1Var = new gj1(bundle);
                            gj1Var.v0 = new q92(runnable, (byte) 18);
                            bl3Var.presentFragment(gj1Var);
                            eVarArr2[1] = gj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        bl3 bl3Var2 = xj3Var.b;
                        bl3Var2.m5(bl3Var2.getMessagesController().N0(Long.valueOf(j2)), runnable, new ye3(xj3Var, eVarArr2, (byte) 6));
                        return;
                }
            }
        };
        rfc rfcVar2 = new rfc(this) {
            public final xj3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                xj3 xj3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        bl3 bl3Var = xj3Var.b;
                        Boolean bool = bl3Var.H.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", bl3Var.H.has_username.booleanValue());
                            gj1 gj1Var = new gj1(bundle);
                            gj1Var.v0 = new q92(runnable, (byte) 18);
                            bl3Var.presentFragment(gj1Var);
                            eVarArr2[1] = gj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        bl3 bl3Var2 = xj3Var.b;
                        bl3Var2.m5(bl3Var2.getMessagesController().N0(Long.valueOf(j2)), runnable, new ye3(xj3Var, eVarArr2, (byte) 6));
                        return;
                }
            }
        };
        ie ieVar = this.a;
        Utilities.u(0, rfcVar, rfcVar2, new q7c(this, ieVar, j, (byte) 2), new rfc(this) {
            public final xj3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                xj3 xj3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        bl3 bl3Var = xj3Var.b;
                        if (bl3Var.H.bot_admin_rights != null) {
                            TLRPC.User Y1 = bl3Var.getMessagesController().Y1(Long.valueOf(bl3Var.I));
                            ye7 messagesController = bl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = bl3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, Y1, tL_chatAdminRights, null, false, bl3Var, z2, true, null, runnable, new te(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        bl3 bl3Var2 = xj3Var.b;
                        if (bl3Var2.H.user_admin_rights != null) {
                            ye7 messagesController2 = bl3Var2.getMessagesController();
                            long j2 = j;
                            bl3Var2.getMessagesController().e5(j2, aec.h(bl3Var2.getAccountInstance().a).f(), we2.p0(messagesController2.N0(Long.valueOf(j2)).admin_rights, bl3Var2.H.user_admin_rights), null, false, bl3Var2, false, true, null, runnable2, new te(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new rfc(this) {
            public final xj3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                xj3 xj3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        bl3 bl3Var = xj3Var.b;
                        if (bl3Var.H.bot_admin_rights != null) {
                            TLRPC.User Y1 = bl3Var.getMessagesController().Y1(Long.valueOf(bl3Var.I));
                            ye7 messagesController = bl3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = bl3Var.H;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, Y1, tL_chatAdminRights, null, false, bl3Var, z2, true, null, runnable, new te(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        bl3 bl3Var2 = xj3Var.b;
                        if (bl3Var2.H.user_admin_rights != null) {
                            ye7 messagesController2 = bl3Var2.getMessagesController();
                            long j2 = j;
                            bl3Var2.getMessagesController().e5(j2, aec.h(bl3Var2.getAccountInstance().a).f(), we2.p0(messagesController2.N0(Long.valueOf(j2)).admin_rights, bl3Var2.H.user_admin_rights), null, false, bl3Var2, false, true, null, runnable2, new te(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new s7c(this, ieVar, j, eVarArr, (byte) 3));
    }
}
