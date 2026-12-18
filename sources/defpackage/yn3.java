package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yn3 implements bo5 {
    public final ee a;
    public final bp3 b;

    public yn3(bp3 bp3Var, ee eeVar) {
        this.b = bp3Var;
        this.a = eeVar;
    }

    @Override
    public final void a(co5 co5Var, final long j) {
        final e[] eVarArr = {co5Var, null};
        yvc yvcVar = new yvc(this) {
            public final yn3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                yn3 yn3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        bp3 bp3Var = yn3Var.b;
                        Boolean bool = bp3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", bp3Var.K.has_username.booleanValue());
                            mk1 mk1Var = new mk1(bundle);
                            mk1Var.x0 = new ob2(runnable, (byte) 18);
                            bp3Var.presentFragment(mk1Var);
                            eVarArr2[1] = mk1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        bp3 bp3Var2 = yn3Var.b;
                        bp3Var2.v5(bp3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new gj3(yn3Var, eVarArr2, (byte) 5));
                        return;
                }
            }
        };
        yvc yvcVar2 = new yvc(this) {
            public final yn3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                yn3 yn3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        bp3 bp3Var = yn3Var.b;
                        Boolean bool = bp3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", bp3Var.K.has_username.booleanValue());
                            mk1 mk1Var = new mk1(bundle);
                            mk1Var.x0 = new ob2(runnable, (byte) 18);
                            bp3Var.presentFragment(mk1Var);
                            eVarArr2[1] = mk1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        bp3 bp3Var2 = yn3Var.b;
                        bp3Var2.v5(bp3Var2.getMessagesController().M0(Long.valueOf(j2)), runnable, new gj3(yn3Var, eVarArr2, (byte) 5));
                        return;
                }
            }
        };
        ee eeVar = this.a;
        Utilities.u(0, yvcVar, yvcVar2, new pnc(this, eeVar, j, (byte) 2), new yvc(this) {
            public final yn3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                yn3 yn3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        bp3 bp3Var = yn3Var.b;
                        if (bp3Var.K.bot_admin_rights != null) {
                            TLRPC.User X1 = bp3Var.getMessagesController().X1(Long.valueOf(bp3Var.L));
                            ep7 messagesController = bp3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = bp3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, bp3Var, z2, true, null, runnable, new pe(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        bp3 bp3Var2 = yn3Var.b;
                        if (bp3Var2.K.user_admin_rights != null) {
                            ep7 messagesController2 = bp3Var2.getMessagesController();
                            long j2 = j;
                            bp3Var2.getMessagesController().e5(j2, ztc.h(bp3Var2.getAccountInstance().a).f(), ah2.w0(messagesController2.M0(Long.valueOf(j2)).admin_rights, bp3Var2.K.user_admin_rights), null, false, bp3Var2, false, true, null, runnable2, new pe(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new yvc(this) {
            public final yn3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                yn3 yn3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        bp3 bp3Var = yn3Var.b;
                        if (bp3Var.K.bot_admin_rights != null) {
                            TLRPC.User X1 = bp3Var.getMessagesController().X1(Long.valueOf(bp3Var.L));
                            ep7 messagesController = bp3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = bp3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.e5(j, X1, tL_chatAdminRights, null, false, bp3Var, z2, true, null, runnable, new pe(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        bp3 bp3Var2 = yn3Var.b;
                        if (bp3Var2.K.user_admin_rights != null) {
                            ep7 messagesController2 = bp3Var2.getMessagesController();
                            long j2 = j;
                            bp3Var2.getMessagesController().e5(j2, ztc.h(bp3Var2.getAccountInstance().a).f(), ah2.w0(messagesController2.M0(Long.valueOf(j2)).admin_rights, bp3Var2.K.user_admin_rights), null, false, bp3Var2, false, true, null, runnable2, new pe(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new rnc(this, eeVar, j, eVarArr, (byte) 3));
    }
}
