package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class y66 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Serializable n;
    public final Object r;
    public final Object s;
    public final Object w;
    public final Object x;

    public y66(my6 my6Var, p2c p2cVar, ro6 ro6Var, AtomicInteger atomicInteger, Runnable runnable, int i, q2c q2cVar, ro6 ro6Var2, ro6 ro6Var3, boolean z, long j) {
        this.e = my6Var;
        this.f = p2cVar;
        this.h = ro6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = q2cVar;
        this.w = ro6Var2;
        this.x = ro6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y66.run():void");
    }

    public y66(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, nm3 nm3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = nm3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
