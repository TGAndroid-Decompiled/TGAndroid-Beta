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
public final class xtc implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;
    public final Object h;

    public xtc(Intent intent, TL_phone.PhoneCall phoneCall, Context context, int i, long j, boolean z) {
        this.e = intent;
        this.f = phoneCall;
        this.h = context;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        y9d y9dVar;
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
                if (!zVar.A && (y9dVar = zVar.R) != null) {
                    if (i == 19) {
                        if (y9dVar.d != null) {
                            p9d g = s9d.g(y9dVar);
                            if (g != null) {
                                long j2 = g.n;
                                if (j2 != 0) {
                                    user = xi7.s1(g.b).X1(Long.valueOf(j2));
                                    e S = LaunchActivity.S();
                                    if (g == null && s9d.G(g) && user != null && user.bot) {
                                        if (S != null && S.getContext() != null) {
                                            byte[] bytes = jSONObject.optString("data").getBytes(StandardCharsets.UTF_8);
                                            Context context = S.getContext();
                                            int i2 = g.b;
                                            iwb resourceProvider = S.getResourceProvider();
                                            o9d o9dVar = new o9d(g, y9dVar, j, bytes);
                                            ArrayList arrayList = ab5.a;
                                            xa5 xa5Var = new xa5(new boolean[]{false}, o9dVar);
                                            c D = c.D(i2);
                                            boolean[] zArr = {false};
                                            ou ouVar = new ou(zArr, context, i2, user, jSONObject, resourceProvider, xa5Var, (byte) 7);
                                            if (D.P()) {
                                                ouVar.run();
                                                return;
                                            }
                                            ab5.a.add(ouVar);
                                            D.D0(ouVar);
                                            bm.g3(new ii4(ouVar, zArr, xa5Var, (byte) 18), 10000L);
                                            return;
                                        }
                                        y9dVar.b(3, null, j);
                                        return;
                                    }
                                    y9dVar.b(5, null, j);
                                    return;
                                }
                            }
                            user = null;
                            e S2 = LaunchActivity.S();
                            if (g == null) {
                            }
                            y9dVar.b(5, null, j);
                            return;
                        }
                        y9dVar.b(3, null, j);
                        return;
                    }
                    edf edfVar = y9dVar.d;
                    if (edfVar != null) {
                        edfVar.getClass();
                        p9d g2 = s9d.g(y9dVar);
                        if (g2 != null && g2.i && (!z || s9d.G(g2))) {
                            TLRPC.TL_widgetQueryTypeData tL_widgetQueryTypeData = new TLRPC.TL_widgetQueryTypeData();
                            tL_widgetQueryTypeData.with_wallet = z;
                            s9d.x(g2, y9dVar, j, tL_widgetQueryTypeData, str.getBytes(StandardCharsets.UTF_8));
                            return;
                        }
                        y9dVar.b(3, null, j);
                        return;
                    }
                    y9dVar.b(3, null, j);
                    return;
                }
                return;
        }
    }

    public xtc(z zVar, int i, long j, JSONObject jSONObject, String str, boolean z) {
        this.e = zVar;
        this.b = i;
        this.c = j;
        this.f = jSONObject;
        this.h = str;
        this.d = z;
    }
}
