package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zya implements Runnable {
    public final byte a;
    public final d2b b;
    public final String c;

    public zya(d2b d2bVar, String str, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                d2b d2bVar = this.b;
                String str = this.c;
                Context context = d2bVar.getContext();
                l11.w(context, kh7.s1(d2bVar.a).n4.R1.f + str, false);
                return;
            case 1:
                d2b d2bVar2 = this.b;
                String str2 = this.c;
                Context context2 = d2bVar2.getContext();
                l11.w(context2, kh7.s1(d2bVar2.a).n4.R1.f + str2, false);
                return;
            case 2:
                d2b d2bVar3 = this.b;
                String str3 = this.c;
                Context context3 = d2bVar3.getContext();
                l11.w(context3, kh7.s1(d2bVar3.a).n4.R1.f + str3, false);
                return;
            case 3:
                d2b d2bVar4 = this.b;
                String str4 = this.c;
                Context context4 = d2bVar4.getContext();
                l11.w(context4, kh7.s1(d2bVar4.a).n4.R1.f + str4, false);
                return;
            case 4:
                d2b d2bVar5 = this.b;
                String str5 = this.c;
                long j = d2bVar5.O1;
                d2bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    d2bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof bw1) {
                            bw1 bw1Var = (bw1) Q;
                            if (bw1Var.a() == j) {
                                c41.b0(bw1Var).I(2131624034, ag6.M0(2131744694, null), pl.U2(ag6.a0(null, null, 2131744692, uh3.s(j)))).k(true);
                                return;
                            }
                        }
                        rt7 f = rt7.f(d2bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        rt7.f(d2bVar5.a).k(5, Long.valueOf(j), bool);
                        bw1 ga = bw1.ga(j);
                        ga.whenFullyVisible(new pza(d2bVar5, ga, (byte) 3));
                        Q.presentFragment(ga);
                        return;
                    }
                    return;
                }
                d2bVar5.u2(0, true, null);
                return;
            case 5:
                d2b d2bVar6 = this.b;
                pl.g(this.c);
                u31 k = d2bVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                d2b d2bVar7 = this.b;
                String str6 = this.c;
                d2bVar7.dismiss();
                Context context5 = d2bVar7.getContext();
                l11.u(context5, "https://" + kh7.s1(d2bVar7.a).P2 + "/" + str6);
                return;
            case 7:
                d2b d2bVar8 = this.b;
                String str7 = this.c;
                Context context6 = d2bVar8.getContext();
                l11.w(context6, kh7.s1(d2bVar8.a).n4.R1.f + str7, false);
                return;
            default:
                d2b d2bVar9 = this.b;
                String str8 = this.c;
                Context context7 = d2bVar9.getContext();
                l11.w(context7, kh7.s1(d2bVar9.a).n4.R1.f + str8, false);
                return;
        }
    }
}
