package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class x78 implements Runnable {
    public final Context a;
    public final int b;
    public final TL_stars.TL_starGiftUnique c;
    public final long d;
    public final TLRPC.TL_textWithEntities e;
    public final boolean f;
    public final f6c h;
    public final yvc n;
    public final d51 r;
    public final Runnable s;
    public final Runnable w;
    public final bb9 x;
    public final h9b y;

    public x78(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, f6c f6cVar, yvc yvcVar, d51 d51Var, Runnable runnable, Runnable runnable2, bb9 bb9Var, h9b h9bVar) {
        this.a = context;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = j;
        this.e = tL_textWithEntities;
        this.f = z;
        this.h = f6cVar;
        this.n = yvcVar;
        this.r = d51Var;
        this.s = runnable;
        this.w = runnable2;
        this.x = bb9Var;
        this.y = h9bVar;
    }

    @Override
    public final void run() {
        j88.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y);
    }
}
