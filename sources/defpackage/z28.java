package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class z28 implements Runnable {
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final TLRPC.TL_textWithEntities e;
    public final boolean f;
    public final k0c h;
    public final cqc n;
    public final j41 r;
    public final Runnable s;
    public final Runnable w;
    public final j69 x;
    public final f3b y;

    public z28(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, k0c k0cVar, cqc cqcVar, j41 j41Var, Runnable runnable, Runnable runnable2, j69 j69Var, f3b f3bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = k0cVar;
        this.n = cqcVar;
        this.r = j41Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = j69Var;
        this.y = f3bVar;
    }

    @Override
    public final void run() {
        l38.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
