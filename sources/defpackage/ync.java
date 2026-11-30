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
public final class ync implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ync(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        n3d n3dVar;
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
                if (!zVar.A && (n3dVar = zVar.R) != null) {
                    if (i == 19) {
                        if (n3dVar.d != null) {
                            e3d g = h3d.g(n3dVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = ce7.s1(g.b).X1(Long.valueOf(j2));
                                    e S = LaunchActivity.S();
                                    if (g == null && h3d.G(g) && user != null && user.bot) {
                                        if (S != null && S.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = S.getContext();
                                            int i2 = g.b;
                                            kqb resourceProvider = S.getResourceProvider();
                                            d3d d3dVar = new d3d(g, n3dVar, j, bytes);
                                            ArrayList arrayList = l65.a;
                                            i65 i65Var = new i65(new boolean[]{false}, d3dVar);
                                            c C = c.C(i2);
                                            boolean[] zArr = {false};
                                            rt rtVar = new rt(zArr, context, i2, user, jSONObject, resourceProvider, i65Var, (byte) 7);
                                            if (C.M()) {
                                                rtVar.run();
                                                return;
                                            }
                                            l65.a.add(rtVar);
                                            C.A0(rtVar);
                                            gl.e3(new of4(rtVar, zArr, i65Var, (byte) 20), 10000L);
                                            return;
                                        }
                                        n3dVar.b(3, null, j);
                                        return;
                                    }
                                    n3dVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e S2 = LaunchActivity.S();
                            if (g == null) {
                            }
                            n3dVar.b(5, null, j);
                            return;
                        }
                        n3dVar.b(3, null, j);
                        return;
                    }
                    w6f w6fVar = n3dVar.d;
                    if (w6fVar != null) {
                        w6fVar.getClass();
                        e3d g2 = h3d.g(n3dVar);
                        if (g2 != null && g2.i && (!z || h3d.G(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            h3d.x(g2, n3dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        n3dVar.b(3, null, j);
                        return;
                    }
                    n3dVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public ync(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
