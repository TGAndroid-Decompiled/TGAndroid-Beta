package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zc7 implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public zc7(gg7 gg7Var, Context context, bf bfVar, qi7 qi7Var, long j, sa2 sa2Var, e eVar, yce yceVar) {
        this.d = gg7Var;
        this.c = context;
        this.e = bfVar;
        this.f = qi7Var;
        this.b = j;
        this.g = sa2Var;
        this.h = eVar;
        this.i = yceVar;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj6;
                bf bfVar = (bf) obj5;
                qi7 qi7Var = (qi7) obj4;
                sa2 sa2Var = (sa2) obj3;
                e eVar = (e) obj2;
                yce yceVar = (yce) obj;
                Context context = this.c;
                if (jxbVar == null) {
                    if (context != null) {
                        pm.h3(new gg(bfVar, context));
                    }
                    g8d g8dVar = (g8d) tLObject;
                    gg7Var.d4(g8dVar, false);
                    pm.h3(new ag6(qi7Var, g8dVar, this.b, (byte) 6));
                    return;
                }
                if (sa2Var != null) {
                    sa2Var.run();
                }
                pm.h3(new yd7(gg7Var, qi7Var, context, bfVar, jxbVar, eVar, yceVar, (byte) 0));
                return;
            default:
                final l0b l0bVar = (l0b) obj6;
                final rjf rjfVar = (rjf) obj5;
                final String str = (String) obj4;
                final wue wueVar = (wue) obj3;
                final bsb bsbVar = (bsb) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        j41 Y;
                        String str3;
                        long j2;
                        m56 m56Var;
                        l0b l0bVar2 = l0b.this;
                        TLObject tLObject2 = tLObject;
                        rjf rjfVar2 = rjfVar;
                        long j3 = j;
                        String str4 = str;
                        jxb jxbVar2 = jxbVar;
                        Context context3 = context2;
                        wue wueVar2 = wueVar;
                        bsb bsbVar2 = bsbVar;
                        String str5 = str2;
                        e R = LaunchActivity.R();
                        if (!pm.w1(R)) {
                            Y = j41.b0(R);
                        } else {
                            Y = j41.Y();
                        }
                        if (tLObject2 instanceof pqd) {
                            pqd pqdVar = (pqd) tLObject2;
                            Utilities.d.b(new bza(l0bVar2, pqdVar, (byte) 1));
                            g8d g8dVar2 = pqdVar.updates;
                            a2d a2dVar = g8dVar2.update;
                            if (a2dVar instanceof m2d) {
                                j2 = -((m2d) a2dVar).channel_id;
                            } else {
                                j2 = 0;
                            }
                            if (g8dVar2.updates != null) {
                                for (int i = 0; i < pqdVar.updates.updates.size(); i++) {
                                    if (pqdVar.updates.updates.get(i) instanceof m2d) {
                                        j2 = -((m2d) pqdVar.updates.updates.get(i)).channel_id;
                                    }
                                }
                            }
                            rjfVar2.a(Long.valueOf(j2), Boolean.TRUE);
                            if (j2 == 0) {
                                Y.I(2131624237, rf6.M0(2131744412, null), pm.X2(rf6.G((int) j3, "StarsSubscriptionCompletedText", str4))).j();
                            }
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null && (m56Var = launchActivity.z0) != null) {
                                m56Var.c(true);
                            }
                            l0bVar2.Q(true);
                            l0bVar2.P();
                        } else if (jxbVar2 != null && "BALANCE_TOO_LOW".equals(jxbVar2.text)) {
                            if (!gg7.w1(l0bVar2.a).n5()) {
                                rjfVar2.a(0L, Boolean.FALSE);
                                l0b.d0(context3, wueVar2);
                                return;
                            }
                            boolean[] zArr = {false};
                            c2b c2bVar = new c2b(context3, wueVar2, j3, 1, bsbVar2.title, new iza(l0bVar2, zArr, str5, bsbVar2, rjfVar2, (byte) 0), 0L);
                            c2bVar.setOnDismissListener(new wya((byte) 1, rjfVar2, zArr));
                            c2bVar.show();
                        } else {
                            rjfVar2.a(0L, Boolean.FALSE);
                            if (jxbVar2 != null) {
                                str3 = jxbVar2.text;
                            } else {
                                str3 = "FAILED_SEND_STARS";
                            }
                            Y.Q(2131624012, 36, rf6.a0(null, null, 2131743291, str3)).j();
                        }
                    }
                });
                return;
        }
    }

    public zc7(l0b l0bVar, rjf rjfVar, long j, String str, Context context, wue wueVar, bsb bsbVar, String str2) {
        this.d = l0bVar;
        this.e = rjfVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = wueVar;
        this.h = bsbVar;
        this.i = str2;
    }
}
