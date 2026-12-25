package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yd6 implements Runnable {
    public final LaunchActivity a;
    public final e b;
    public final int c;
    public final TLRPC.User d;
    public final TLRPC.TL_messages_botApp e;
    public final AtomicBoolean f;
    public final String h;
    public final boolean n;
    public final boolean r;
    public final boolean s;
    public final boolean w;

    public yd6(LaunchActivity launchActivity, e eVar, int i, TLRPC.User user, TLRPC.TL_messages_botApp tL_messages_botApp, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = launchActivity;
        this.b = eVar;
        this.c = i;
        this.d = user;
        this.e = tL_messages_botApp;
        this.f = atomicBoolean;
        this.h = str;
        this.n = z;
        this.r = z2;
        this.s = z3;
        this.w = z4;
    }

    @Override
    public final void run() {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        String a0;
        String str = LaunchActivity.I1;
        e eVar = this.b;
        if (eVar != null && LaunchActivity.K1) {
            LaunchActivity launchActivity = this.a;
            if (!launchActivity.isFinishing() && !launchActivity.isDestroyed()) {
                TLRPC.User user = this.d;
                long j = user.id;
                TLRPC.TL_messages_botApp tL_messages_botApp = this.e;
                TLRPC.BotApp botApp = tL_messages_botApp.app;
                boolean z = this.f.get();
                int i = this.c;
                String str2 = this.h;
                boolean z2 = this.n;
                boolean z3 = this.r;
                amd b = amd.b(i, j, j, null, null, 3, 0, 0L, botApp, z, str2, user, 0, z2, z3);
                if (launchActivity.P() == null || launchActivity.P().l(b) == null) {
                    fmf.c(launchActivity.S, user.id);
                    rz0 rz0Var = new rz0(launchActivity, eVar.getResourceProvider());
                    jz0 jz0Var = rz0Var.H;
                    if (jz0Var != null) {
                        jz0Var.setWasOpenedByLinkIntent(this.s);
                    }
                    rz0Var.B(!z2);
                    if (z3) {
                        rz0Var.C(true, false, rz0Var.j0);
                    }
                    rz0Var.F0 = false;
                    rz0Var.p0 = launchActivity;
                    rz0Var.x(eVar, b);
                    rz0Var.show();
                    if (tL_messages_botApp.inactive || this.w) {
                        TLRPC.User b2 = cq7.w1(rz0Var.L).b2(Long.valueOf(rz0Var.M));
                        ArrayList<TLRPC.TL_attachMenuBot> arrayList = i57.e0(rz0Var.L).b.bots;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                                i2++;
                                tL_attachMenuBot = tL_attachMenuBot2;
                                if (tL_attachMenuBot.bot_id == rz0Var.M) {
                                    break;
                                }
                            } else {
                                tL_attachMenuBot = null;
                                break;
                            }
                        }
                        if (tL_attachMenuBot != null) {
                            if (tL_attachMenuBot.show_in_side_menu) {
                                if (tL_attachMenuBot.show_in_attach_menu) {
                                    a0 = uo6.a0(null, null, 2131753093, b2.first_name);
                                } else {
                                    a0 = uo6.a0(null, null, 2131753092, b2.first_name);
                                }
                            } else {
                                a0 = uo6.a0(null, null, 2131753094, b2.first_name);
                            }
                            cn.h3(new a30(rz0Var, a0, (byte) 25), 200L);
                        }
                    }
                }
            }
        }
    }
}
