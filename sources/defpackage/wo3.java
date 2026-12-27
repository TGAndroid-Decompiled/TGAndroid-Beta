package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wo3 implements zo5 {
    public final df a;
    public final zp3 b;

    public wo3(zp3 zp3Var, df dfVar) {
        this.b = zp3Var;
        this.a = dfVar;
    }

    @Override
    public final void a(ap5 ap5Var, final long j) {
        final e[] eVarArr = {ap5Var, null};
        qhe qheVar = new qhe(this) {
            public final wo3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                wo3 wo3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        zp3 zp3Var = wo3Var.b;
                        Boolean bool = zp3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", zp3Var.K.has_username.booleanValue());
                            fl1 fl1Var = new fl1(bundle);
                            fl1Var.x0 = new hc2(runnable, (byte) 18);
                            zp3Var.presentFragment(fl1Var);
                            eVarArr2[1] = fl1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        zp3 zp3Var2 = wo3Var.b;
                        zp3Var2.u5(zp3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new uj3(wo3Var, eVarArr2, (byte) 6));
                        return;
                }
            }
        };
        qhe qheVar2 = new qhe(this) {
            public final wo3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                wo3 wo3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        zp3 zp3Var = wo3Var.b;
                        Boolean bool = zp3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", zp3Var.K.has_username.booleanValue());
                            fl1 fl1Var = new fl1(bundle);
                            fl1Var.x0 = new hc2(runnable, (byte) 18);
                            zp3Var.presentFragment(fl1Var);
                            eVarArr2[1] = fl1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        zp3 zp3Var2 = wo3Var.b;
                        zp3Var2.u5(zp3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new uj3(wo3Var, eVarArr2, (byte) 6));
                        return;
                }
            }
        };
        df dfVar = this.a;
        Utilities.u(0, qheVar, qheVar2, new z8e(this, dfVar, j, (byte) 2), new qhe(this) {
            public final wo3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                wo3 wo3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        zp3 zp3Var = wo3Var.b;
                        if (zp3Var.K.bot_admin_rights != null) {
                            TLRPC.User b2 = zp3Var.getMessagesController().b2(Long.valueOf(zp3Var.L));
                            kq7 messagesController = zp3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = zp3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.k5(j, b2, tL_chatAdminRights, null, false, zp3Var, z2, true, null, runnable, new pf(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        zp3 zp3Var2 = wo3Var.b;
                        if (zp3Var2.K.user_admin_rights != null) {
                            kq7 messagesController2 = zp3Var2.getMessagesController();
                            long j2 = j;
                            zp3Var2.getMessagesController().k5(j2, mfe.h(zp3Var2.getAccountInstance().a).f(), uh2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, zp3Var2.K.user_admin_rights), null, false, zp3Var2, false, true, null, runnable2, new pf(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new qhe(this) {
            public final wo3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                wo3 wo3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        zp3 zp3Var = wo3Var.b;
                        if (zp3Var.K.bot_admin_rights != null) {
                            TLRPC.User b2 = zp3Var.getMessagesController().b2(Long.valueOf(zp3Var.L));
                            kq7 messagesController = zp3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = zp3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.k5(j, b2, tL_chatAdminRights, null, false, zp3Var, z2, true, null, runnable, new pf(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        zp3 zp3Var2 = wo3Var.b;
                        if (zp3Var2.K.user_admin_rights != null) {
                            kq7 messagesController2 = zp3Var2.getMessagesController();
                            long j2 = j;
                            zp3Var2.getMessagesController().k5(j2, mfe.h(zp3Var2.getAccountInstance().a).f(), uh2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, zp3Var2.K.user_admin_rights), null, false, zp3Var2, false, true, null, runnable2, new pf(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new b9e(this, dfVar, j, eVarArr, (byte) 3));
    }
}
