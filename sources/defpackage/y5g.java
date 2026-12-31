package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class y5g implements Runnable {
    public final gg7 a;
    public final s8d[] b;
    public final double c;
    public final double d;
    public final int[] e;
    public final ConnectionsManager f;
    public final j52 h;
    public final String n;

    public y5g(gg7 gg7Var, s8d[] s8dVarArr, double d, double d2, int[] iArr, ConnectionsManager connectionsManager, j52 j52Var, String str) {
        this.a = gg7Var;
        this.b = s8dVarArr;
        this.c = d;
        this.d = d2;
        this.e = iArr;
        this.f = connectionsManager;
        this.h = j52Var;
        this.n = str;
    }

    @Override
    public final void run() {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = this.a.u1(this.b[0]);
        tLMethod.query = "";
        tLMethod.offset = "";
        b2c b2cVar = new b2c((byte) 0);
        tLMethod.geo_point = b2cVar;
        final double d = this.c;
        b2cVar.lat = d;
        final double d2 = this.d;
        b2cVar._long = d2;
        tLMethod.peer = new TLObject();
        final int[] iArr = this.e;
        final j52 j52Var = this.h;
        final String str = this.n;
        iArr[0] = this.f.sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, jxb jxbVar) {
                final int[] iArr2 = iArr;
                final j52 j52Var2 = j52Var;
                final double d3 = d;
                final double d4 = d2;
                final String str2 = str;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        iArr2[0] = 0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof kld;
                        j52 j52Var3 = j52Var2;
                        if (z) {
                            kld kldVar = (kld) tLObject2;
                            if (!kldVar.results.isEmpty()) {
                                pmb pmbVar = kldVar.results.get(0);
                                String str3 = pmbVar.title;
                                try {
                                    float parseFloat = Float.parseFloat(pmbVar.description);
                                    ?? tLObject3 = new TLObject();
                                    tLObject3.a = d3;
                                    tLObject3.b = d4;
                                    tLObject3.c = str3;
                                    tLObject3.d = parseFloat;
                                    xei.a = str2;
                                    xei.b = tLObject3;
                                    j52Var3.a(tLObject3);
                                    return;
                                } catch (Exception unused) {
                                    j52Var3.a(null);
                                    return;
                                }
                            }
                        }
                        j52Var3.a(null);
                    }
                });
            }
        });
    }
}
