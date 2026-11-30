package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class x16 implements Runnable {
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

    public x16(ot6 ot6Var, fvb fvbVar, ej6 ej6Var, AtomicInteger atomicInteger, Runnable runnable, int i, gvb gvbVar, ej6 ej6Var2, ej6 ej6Var3, boolean z, long j) {
        this.e = ot6Var;
        this.f = fvbVar;
        this.h = ej6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = gvbVar;
        this.w = ej6Var2;
        this.x = ej6Var3;
        this.c = z;
        this.d = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x16.run():void");
    }

    public x16(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, kqb kqbVar, hua huaVar, e31 e31Var, iua iuaVar, jua juaVar) {
        this.e = context;
        this.b = i;
        this.f = tL_starGiftUnique;
        this.d = j;
        this.h = tL_textWithEntities;
        this.c = z;
        this.n = kqbVar;
        this.r = huaVar;
        this.s = e31Var;
        this.w = iuaVar;
        this.x = juaVar;
    }

    public x16(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, dk3 dk3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = dk3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
