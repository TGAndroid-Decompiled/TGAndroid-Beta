package defpackage;

import android.content.Context;
import android.content.Intent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.z;
public final class xsc implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public xsc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        z8d z8dVar;
        TLRPC.User user;
        switch (this.a) {
            case 0:
                VoIPPreNotificationService.lambda$show$1((Intent) this.e, (TL_phone.PhoneCall) this.f, (Context) this.h, this.b, this.c, this.d);
                return;
            default:
                z zVar = (z) this.e;
                int i = this.b;
                long j = this.c;
                JSONObject jSONObject = (JSONObject) this.f;
                String str = (String) this.h;
                boolean z = this.d;
                if (!zVar.A && (z8dVar = zVar.R) != null) {
                    if (i == 19) {
                        if (z8dVar.d != null) {
                            q8d g = t8d.g(z8dVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = kh7.s1(g.b).X1(Long.valueOf(j2));
                                    e S = LaunchActivity.S();
                                    if (g == null && t8d.G(g) && user != null && user.bot) {
                                        if (S != null && S.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = S.getContext();
                                            int i2 = g.b;
                                            hvb resourceProvider = S.getResourceProvider();
                                            p8d p8dVar = new p8d(g, z8dVar, j, bytes);
                                            ArrayList arrayList = p95.a;
                                            m95 m95Var = new m95(new boolean[]{false}, p8dVar);
                                            c D = c.D(i2);
                                            boolean[] zArr = {false};
                                            eu euVar = new eu(zArr, context, i2, user, jSONObject, resourceProvider, m95Var, (byte) 7);
                                            if (D.P()) {
                                                euVar.run();
                                                return;
                                            }
                                            p95.a.add(euVar);
                                            D.D0(euVar);
                                            pl.f3(new ai4(euVar, zArr, m95Var, (byte) 19), 10000L);
                                            return;
                                        }
                                        z8dVar.b(3, null, j);
                                        return;
                                    }
                                    z8dVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e S2 = LaunchActivity.S();
                            if (g == null) {
                            }
                            z8dVar.b(5, null, j);
                            return;
                        }
                        z8dVar.b(3, null, j);
                        return;
                    }
                    fcf fcfVar = z8dVar.d;
                    if (fcfVar != null) {
                        fcfVar.getClass();
                        q8d g2 = t8d.g(z8dVar);
                        if (g2 != null && g2.i && (!z || t8d.G(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            t8d.x(g2, z8dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        z8dVar.b(3, null, j);
                        return;
                    }
                    z8dVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public xsc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
