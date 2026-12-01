package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class y36 implements Runnable {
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

    public y36(LaunchActivity launchActivity, e eVar, int i, TLRPC.User user, TLRPC.TL_messages_botApp tL_messages_botApp, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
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
        String str = LaunchActivity.C1;
        e eVar = this.b;
        if (eVar != null && LaunchActivity.E1) {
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
                z4d b = z4d.b(i, j, j, null, null, 3, 0, 0L, botApp, z, str2, user, 0, z2, z3);
                if (launchActivity.O() == null || launchActivity.O().l(b) == null) {
                    s4f.c(launchActivity.P, user.id);
                    ix0 ix0Var = new ix0(launchActivity, eVar.getResourceProvider());
                    ax0 ax0Var = ix0Var.E;
                    if (ax0Var != null) {
                        ax0Var.setWasOpenedByLinkIntent(this.s);
                    }
                    ix0Var.B(!z2);
                    if (z3) {
                        ix0Var.C(true, false, ix0Var.g0);
                    }
                    ix0Var.C0 = false;
                    ix0Var.m0 = launchActivity;
                    ix0Var.x(eVar, b);
                    ix0Var.show();
                    if (tL_messages_botApp.inactive || this.w) {
                        TLRPC.User X1 = fg7.s1(ix0Var.I).X1(Long.valueOf(ix0Var.J));
                        ArrayList<TLRPC.TL_attachMenuBot> arrayList = nv6.d0(ix0Var.I).b.bots;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                                i2++;
                                tL_attachMenuBot = tL_attachMenuBot2;
                                if (tL_attachMenuBot.bot_id == ix0Var.J) {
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
                                    a0 = ue6.a0(null, null, 2131753123, X1.first_name);
                                } else {
                                    a0 = ue6.a0(null, null, 2131753122, X1.first_name);
                                }
                            } else {
                                a0 = ue6.a0(null, null, 2131753124, X1.first_name);
                            }
                            gl.e3(new j30(ix0Var, a0, (byte) 22), 200L);
                        }
                    }
                }
            }
        }
    }
}
