package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class z08 implements zkc {
    public final g0b a;
    public final long b;
    public final long c;
    public final Context d;
    public final int e;
    public final iwb f;
    public final TL_stars.TL_starGiftUnique g;
    public final long h;
    public final TLRPC.TL_textWithEntities i;
    public final boolean j;
    public final m41 k;
    public final h0b l;
    public final i0b m;

    public z08(g0b g0bVar, long j, long j2, Context context, int i, iwb iwbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, m41 m41Var, h0b h0bVar, i0b i0bVar) {
        this.a = g0bVar;
        this.b = j;
        this.c = j2;
        this.d = context;
        this.e = i;
        this.f = iwbVar;
        this.g = tL_starGiftUnique;
        this.h = j3;
        this.i = tL_textWithEntities;
        this.j = z;
        this.k = m41Var;
        this.l = h0bVar;
        this.m = i0bVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        Long l = (Long) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        Boolean bool = Boolean.FALSE;
        g0b g0bVar = this.a;
        g0bVar.a(bool);
        int i = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
        long j = this.c;
        Context context = this.d;
        int i2 = this.e;
        iwb iwbVar = this.f;
        if (i > 0 && l.longValue() + this.b >= 100000000 + j) {
            long longValue = l.longValue();
            o66 o66Var = new o66(context, i2, this.g, this.h, this.i, this.j, iwbVar, g0bVar, this.k, this.l, this.m);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
            String M0 = kh6.M0(2131749261, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.V2(kh6.a0(null, null, 2131749262, kh6.a0(null, null, 2131749564, c.s(longValue, false))));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            alertDialog$Builder.j(kh6.M0(2131746411, null), new cv0(longValue, g0bVar, i2, j, o66Var));
            alertDialog$Builder.o();
            return;
        }
        f08.T0(context, i2, iwbVar, j, 2131749559);
    }
}
