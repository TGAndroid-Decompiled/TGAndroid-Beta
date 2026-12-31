package defpackage;

import android.content.Context;
public final class z00 extends e6 {
    public final fwc a;
    public final Context b;
    public final wue c;

    public z00(fwc fwcVar, wue wueVar, Context context) {
        this.a = fwcVar;
        this.b = context;
        this.c = wueVar;
    }

    @Override
    public final void b(int i) {
        Context context = this.b;
        fwc fwcVar = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                a10.X0(fwcVar, this.c, context);
                return;
            }
            return;
        }
        String str = gg7.w1(zhf.w0).S2 + "/auction/" + fwcVar.auction_slug;
        if (i == 3) {
            pm.g(str);
        } else {
            bia.B0(context, null, str, false, str).show();
        }
    }
}
