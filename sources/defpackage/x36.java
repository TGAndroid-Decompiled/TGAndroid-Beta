package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class x36 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;
    public final Object w;
    public final Object x;

    public x36(nv6 nv6Var, uxb uxbVar, fl6 fl6Var, AtomicInteger atomicInteger, Runnable runnable, int i, vxb vxbVar, fl6 fl6Var2, fl6 fl6Var3, boolean z, long j) {
        this.e = nv6Var;
        this.f = uxbVar;
        this.h = fl6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = vxbVar;
        this.w = fl6Var2;
        this.x = fl6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x36.run():void");
    }

    public x36(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, atb atbVar, uwa uwaVar, p31 p31Var, vwa vwaVar, wwa wwaVar) {
        this.e = context;
        this.b = i;
        this.f = tL_starGiftUnique;
        this.d = j;
        this.h = tL_textWithEntities;
        this.c = z;
        this.n = atbVar;
        this.r = uwaVar;
        this.s = p31Var;
        this.w = vwaVar;
        this.x = wwaVar;
    }

    public x36(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, yk3 yk3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = yk3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
