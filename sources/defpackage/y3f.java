package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y3f implements Runnable {
    public final kq7 a;
    public final TLRPC.User[] b;
    public final double c;
    public final double d;
    public final int[] e;
    public final ConnectionsManager f;
    public final m82 h;
    public final String n;

    public y3f(kq7 kq7Var, TLRPC.User[] userArr, double d, double d2, int[] iArr, ConnectionsManager connectionsManager, m82 m82Var, String str) {
        this.a = kq7Var;
        this.b = userArr;
        this.c = d;
        this.d = d2;
        this.e = iArr;
        this.f = connectionsManager;
        this.h = m82Var;
        this.n = str;
    }

    @Override
    public final void run() {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = this.a.u1(this.b[0]);
        tLMethod.query = "";
        tLMethod.offset = "";
        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
        tLMethod.geo_point = tL_inputGeoPoint;
        final double d = this.c;
        tL_inputGeoPoint.lat = d;
        final double d2 = this.d;
        tL_inputGeoPoint._long = d2;
        tLMethod.peer = new TLRPC.TL_inputPeerEmpty();
        final int[] iArr = this.e;
        final m82 m82Var = this.h;
        final String str = this.n;
        iArr[0] = this.f.sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final int[] iArr2 = iArr;
                final m82 m82Var2 = m82Var;
                final double d3 = d;
                final double d4 = d2;
                final String str2 = str;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        iArr2[0] = 0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TLRPC.messages_BotResults;
                        m82 m82Var3 = m82Var2;
                        if (z) {
                            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject2;
                            if (!messages_botresults.results.isEmpty()) {
                                TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(0);
                                String str3 = botInlineResult.title;
                                try {
                                    float parseFloat = Float.parseFloat(botInlineResult.description);
                                    ?? tLObject3 = new TLObject();
                                    tLObject3.a = d3;
                                    tLObject3.b = d4;
                                    tLObject3.c = str3;
                                    tLObject3.d = parseFloat;
                                    b4f.a = str2;
                                    b4f.b = tLObject3;
                                    m82Var3.a(tLObject3);
                                    return;
                                } catch (Exception unused) {
                                    m82Var3.a(null);
                                    return;
                                }
                            }
                        }
                        m82Var3.a(null);
                    }
                });
            }
        });
    }
}
