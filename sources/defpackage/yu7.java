package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class yu7 implements gfc {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final hu7 g;
    public final Context h;
    public final long i;
    public final kqb j;
    public final hua k;
    public final e31 l;
    public final iua m;
    public final jua n;
    public final long o;

    public yu7(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, hu7 hu7Var, Context context, long j2, kqb kqbVar, hua huaVar, e31 e31Var, iua iuaVar, jua juaVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = hu7Var;
        this.h = context;
        this.i = j2;
        this.j = kqbVar;
        this.k = huaVar;
        this.l = e31Var;
        this.m = iuaVar;
        this.n = juaVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        final gfc gfcVar = (gfc) obj;
        final long j = this.f;
        final hu7 hu7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final kqb kqbVar = this.j;
        final hua huaVar = this.k;
        final e31 e31Var = this.l;
        final iua iuaVar = this.m;
        final jua juaVar = this.n;
        final long j3 = this.o;
        ev7.r(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new zec() {
            @Override
            public final void a(Object obj2, Object obj3) {
                x35 x35Var = (x35) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                gfc gfcVar2 = gfcVar;
                if (x35Var != null && x35Var.b == j) {
                    gfcVar2.a(x35Var);
                    return;
                }
                gfcVar2.a(null);
                hu7 hu7Var2 = hu7Var;
                Context context2 = context;
                int i2 = i;
                kqb kqbVar2 = kqbVar;
                if (x35Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    ev7.w(context2, i2, kqbVar2, hu7Var2.j(), tL_error, j3);
                    return;
                }
                hu7Var2.dismiss();
                String M0 = sc6.M0(2131749379, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                ev7.v(tL_starGiftUnique2, M0);
                ev7.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, kqbVar2, huaVar, e31Var, iuaVar, juaVar);
            }
        });
    }
}
