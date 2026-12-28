package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yl3 implements mj5 {
    public final ze a;
    public final zm3 b;

    public yl3(zm3 zm3Var, ze zeVar) {
        this.b = zm3Var;
        this.a = zeVar;
    }

    @Override
    public final void d(nj5 nj5Var, final long j) {
        final e[] eVarArr = {nj5Var, null};
        d8f d8fVar = new d8f(this) {
            public final yl3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                yl3 yl3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        zm3 zm3Var = yl3Var.b;
                        Boolean bool = zm3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", zm3Var.K.has_username.booleanValue());
                            uj1 uj1Var = new uj1(bundle);
                            uj1Var.x0 = new fa2(runnable, (byte) 18);
                            zm3Var.presentFragment(uj1Var);
                            eVarArr2[1] = uj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        zm3 zm3Var2 = yl3Var.b;
                        zm3Var2.u5(zm3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new zg3(yl3Var, eVarArr2, (byte) 6));
                        return;
                }
            }
        };
        d8f d8fVar2 = new d8f(this) {
            public final yl3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                yl3 yl3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        zm3 zm3Var = yl3Var.b;
                        Boolean bool = zm3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", zm3Var.K.has_username.booleanValue());
                            uj1 uj1Var = new uj1(bundle);
                            uj1Var.x0 = new fa2(runnable, (byte) 18);
                            zm3Var.presentFragment(uj1Var);
                            eVarArr2[1] = uj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        zm3 zm3Var2 = yl3Var.b;
                        zm3Var2.u5(zm3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new zg3(yl3Var, eVarArr2, (byte) 6));
                        return;
                }
            }
        };
        ze zeVar = this.a;
        Utilities.v(0, d8fVar, d8fVar2, new wze(this, zeVar, j, (byte) 2), new d8f(this) {
            public final yl3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                yl3 yl3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        zm3 zm3Var = yl3Var.b;
                        if (zm3Var.K.bot_admin_rights != null) {
                            qzc b2 = zm3Var.getMessagesController().b2(Long.valueOf(zm3Var.L));
                            gj7 messagesController = zm3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = zm3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.k5(j, b2, tL_chatAdminRights, null, false, zm3Var, z2, true, null, runnable, new cg(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        zm3 zm3Var2 = yl3Var.b;
                        if (zm3Var2.K.user_admin_rights != null) {
                            gj7 messagesController2 = zm3Var2.getMessagesController();
                            long j2 = j;
                            zm3Var2.getMessagesController().k5(j2, b6f.h(zm3Var2.getAccountInstance().a).f(), lf2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, zm3Var2.K.user_admin_rights), null, false, zm3Var2, false, true, null, runnable2, new cg(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new d8f(this) {
            public final yl3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                yl3 yl3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        zm3 zm3Var = yl3Var.b;
                        if (zm3Var.K.bot_admin_rights != null) {
                            qzc b2 = zm3Var.getMessagesController().b2(Long.valueOf(zm3Var.L));
                            gj7 messagesController = zm3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = zm3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.k5(j, b2, tL_chatAdminRights, null, false, zm3Var, z2, true, null, runnable, new cg(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        zm3 zm3Var2 = yl3Var.b;
                        if (zm3Var2.K.user_admin_rights != null) {
                            gj7 messagesController2 = zm3Var2.getMessagesController();
                            long j2 = j;
                            zm3Var2.getMessagesController().k5(j2, b6f.h(zm3Var2.getAccountInstance().a).f(), lf2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, zm3Var2.K.user_admin_rights), null, false, zm3Var2, false, true, null, runnable2, new cg(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new yze(this, zeVar, j, eVarArr, (byte) 3));
    }
}
