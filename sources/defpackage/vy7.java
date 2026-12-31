package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class vy7 implements rjf {
    public final byte a = 0;
    public final yjf b;
    public final long c;
    public final long d;
    public final Context e;
    public final int f;
    public final wue g;
    public final nxc h;
    public final long i;
    public final TLRPC.TL_textWithEntities j;
    public final boolean k;
    public final j41 l;
    public final Object m;
    public final Object n;
    public final Runnable o;
    public final Object p;

    public vy7(yjf yjfVar, long j, long j2, Context context, int i, wue wueVar, nxc nxcVar, long j3, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, j41 j41Var, Runnable runnable, Runnable runnable2, nv8 nv8Var, yua yuaVar) {
        this.b = yjfVar;
        this.c = j;
        this.d = j2;
        this.e = context;
        this.f = i;
        this.g = wueVar;
        this.h = nxcVar;
        this.i = j3;
        this.j = tL_textWithEntities;
        this.k = z;
        this.l = j41Var;
        this.m = runnable;
        this.n = runnable2;
        this.o = nv8Var;
        this.p = yuaVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.p;
        Runnable runnable = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        long j = this.c;
        switch (b) {
            case 0:
                ly7 ly7Var = (ly7) obj5;
                gva gvaVar = (gva) obj4;
                hva hvaVar = (hva) runnable;
                iva ivaVar = (iva) obj3;
                t75 t75Var = (t75) obj;
                jxb jxbVar = (jxb) obj2;
                yjf yjfVar = this.b;
                if (t75Var != null && t75Var.b == j) {
                    yjfVar.a(t75Var);
                    return;
                }
                yjfVar.a(null);
                Context context = this.e;
                int i = this.f;
                wue wueVar = this.g;
                if (t75Var == null && (jxbVar == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(jxbVar.text))) {
                    mz7.y(context, i, wueVar, ly7Var.j(), jxbVar, this.i);
                    return;
                }
                ly7Var.dismiss();
                String M0 = rf6.M0(2131749287, null);
                nxc nxcVar = this.h;
                mz7.x(nxcVar, M0, null);
                mz7.e(context, i, nxcVar, this.d, this.j, this.k, wueVar, gvaVar, this.l, hvaVar, ivaVar);
                return;
            default:
                Runnable runnable2 = (Runnable) obj5;
                Runnable runnable3 = (Runnable) obj4;
                nv8 nv8Var = (nv8) runnable;
                yua yuaVar = (yua) obj3;
                Long l = (Long) obj;
                jxb jxbVar2 = (jxb) obj2;
                Boolean bool = Boolean.FALSE;
                yjf yjfVar2 = this.b;
                yjfVar2.a(bool);
                int i2 = (l.longValue() > 0L ? 1 : (l.longValue() == 0L ? 0 : -1));
                long j2 = this.d;
                Context context2 = this.e;
                int i3 = this.f;
                wue wueVar2 = this.g;
                if (i2 > 0 && l.longValue() + j >= 100000000 + j2) {
                    long longValue = l.longValue();
                    az7 az7Var = new az7(context2, i3, this.h, this.i, this.j, this.k, wueVar2, yjfVar2, this.l, runnable2, runnable3, nv8Var, yuaVar);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, context2);
                    String M02 = rf6.M0(2131749165, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M02;
                    bfVar.X = pm.X2(rf6.a0(null, null, 2131749166, rf6.a0(null, null, 2131749483, c.u(longValue, false))));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    alertDialog$Builder.j(rf6.M0(2131746276, null), new zu0(longValue, yjfVar2, i3, j2, az7Var));
                    alertDialog$Builder.o();
                    return;
                }
                ly7.U0(context2, i3, wueVar2, j2, 2131749475);
                return;
        }
    }

    public vy7(long j, yjf yjfVar, ly7 ly7Var, nxc nxcVar, Context context, int i, long j2, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, wue wueVar, gva gvaVar, j41 j41Var, hva hvaVar, iva ivaVar, long j3) {
        this.c = j;
        this.b = yjfVar;
        this.m = ly7Var;
        this.h = nxcVar;
        this.e = context;
        this.f = i;
        this.d = j2;
        this.j = tL_textWithEntities;
        this.k = z;
        this.g = wueVar;
        this.n = gvaVar;
        this.l = j41Var;
        this.o = hvaVar;
        this.p = ivaVar;
        this.i = j3;
    }
}
