package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zl3 implements oj5 {
    public final ze a;
    public final an3 b;

    public zl3(an3 an3Var, ze zeVar) {
        this.b = an3Var;
        this.a = zeVar;
    }

    @Override
    public final void d(pj5 pj5Var, final long j) {
        final e[] eVarArr = {pj5Var, null};
        ubf ubfVar = new ubf(this) {
            public final zl3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                zl3 zl3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        an3 an3Var = zl3Var.b;
                        Boolean bool = an3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", an3Var.K.has_username.booleanValue());
                            vj1 vj1Var = new vj1(bundle);
                            vj1Var.x0 = new ga2(runnable, (byte) 18);
                            an3Var.presentFragment(vj1Var);
                            eVarArr2[1] = vj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        an3 an3Var2 = zl3Var.b;
                        an3Var2.u5(an3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new ah3(zl3Var, eVarArr2, (byte) 6));
                        return;
                }
            }
        };
        ubf ubfVar2 = new ubf(this) {
            public final zl3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r5;
                e[] eVarArr2 = eVarArr;
                long j2 = j;
                zl3 zl3Var = this.b;
                Runnable runnable = (Runnable) obj;
                switch (b) {
                    case 0:
                        an3 an3Var = zl3Var.b;
                        Boolean bool = an3Var.K.has_username;
                        if (bool != null && bool.booleanValue()) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 1);
                            bundle.putLong("chat_id", j2);
                            bundle.putBoolean("forcePublic", an3Var.K.has_username.booleanValue());
                            vj1 vj1Var = new vj1(bundle);
                            vj1Var.x0 = new ga2(runnable, (byte) 18);
                            an3Var.presentFragment(vj1Var);
                            eVarArr2[1] = vj1Var;
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        an3 an3Var2 = zl3Var.b;
                        an3Var2.u5(an3Var2.getMessagesController().O0(Long.valueOf(j2)), runnable, new ah3(zl3Var, eVarArr2, (byte) 6));
                        return;
                }
            }
        };
        ze zeVar = this.a;
        Utilities.v(0, ubfVar, ubfVar2, new i3f(this, zeVar, j, (byte) 2), new ubf(this) {
            public final zl3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                zl3 zl3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        an3 an3Var = zl3Var.b;
                        if (an3Var.K.bot_admin_rights != null) {
                            k2d b2 = an3Var.getMessagesController().b2(Long.valueOf(an3Var.L));
                            mk7 messagesController = an3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = an3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.i5(j, b2, tL_chatAdminRights, null, false, an3Var, z2, true, null, runnable, new cg(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        an3 an3Var2 = zl3Var.b;
                        if (an3Var2.K.user_admin_rights != null) {
                            mk7 messagesController2 = an3Var2.getMessagesController();
                            long j2 = j;
                            an3Var2.getMessagesController().i5(j2, t9f.h(an3Var2.getAccountInstance().a).f(), mf2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, an3Var2.K.user_admin_rights), null, false, an3Var2, false, true, null, runnable2, new cg(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new ubf(this) {
            public final zl3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                boolean z;
                byte b = r4;
                zl3 zl3Var = this.b;
                switch (b) {
                    case 0:
                        Runnable runnable = (Runnable) obj;
                        an3 an3Var = zl3Var.b;
                        if (an3Var.K.bot_admin_rights != null) {
                            k2d b2 = an3Var.getMessagesController().b2(Long.valueOf(an3Var.L));
                            mk7 messagesController = an3Var.getMessagesController();
                            TLRPC.RequestPeerType requestPeerType = an3Var.K;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.bot_admin_rights;
                            Boolean bool = requestPeerType.bot_participant;
                            if (bool != null && bool.booleanValue()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            boolean z2 = z;
                            messagesController.i5(j, b2, tL_chatAdminRights, null, false, an3Var, z2, true, null, runnable, new cg(runnable, (byte) 14));
                            return;
                        }
                        runnable.run();
                        return;
                    default:
                        Runnable runnable2 = (Runnable) obj;
                        an3 an3Var2 = zl3Var.b;
                        if (an3Var2.K.user_admin_rights != null) {
                            mk7 messagesController2 = an3Var2.getMessagesController();
                            long j2 = j;
                            an3Var2.getMessagesController().i5(j2, t9f.h(an3Var2.getAccountInstance().a).f(), mf2.x0(messagesController2.O0(Long.valueOf(j2)).admin_rights, an3Var2.K.user_admin_rights), null, false, an3Var2, false, true, null, runnable2, new cg(runnable2, (byte) 13));
                            return;
                        }
                        runnable2.run();
                        return;
                }
            }
        }, new k3f(this, zeVar, j, eVarArr, (byte) 3));
    }
}
