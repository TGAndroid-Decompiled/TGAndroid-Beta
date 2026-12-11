package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xza implements Runnable {
    public final byte a;
    public final d3b b;
    public final String c;

    public xza(d3b d3bVar, String str, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                d3b d3bVar = this.b;
                String str = this.c;
                Context context = d3bVar.getContext();
                v11.w(context, li7.s1(d3bVar.a).n4.Q1.f + str, false);
                return;
            case 1:
                d3b d3bVar2 = this.b;
                String str2 = this.c;
                Context context2 = d3bVar2.getContext();
                v11.w(context2, li7.s1(d3bVar2.a).n4.Q1.f + str2, false);
                return;
            case 2:
                d3b d3bVar3 = this.b;
                String str3 = this.c;
                Context context3 = d3bVar3.getContext();
                v11.w(context3, li7.s1(d3bVar3.a).n4.Q1.f + str3, false);
                return;
            case 3:
                d3b d3bVar4 = this.b;
                String str4 = this.c;
                Context context4 = d3bVar4.getContext();
                v11.w(context4, li7.s1(d3bVar4.a).n4.Q1.f + str4, false);
                return;
            case 4:
                d3b d3bVar5 = this.b;
                String str5 = this.c;
                long j = d3bVar5.O1;
                d3bVar5.b2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    d3bVar5.dismiss();
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        if (Q instanceof hw1) {
                            hw1 hw1Var = (hw1) Q;
                            if (hw1Var.a() == j) {
                                m41.b0(hw1Var).I(2131624034, jh6.M0(2131744672, null), am.V2(jh6.a0(null, null, 2131744670, fi3.s(j)))).k(true);
                                return;
                            }
                        }
                        ru7 f = ru7.f(d3bVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        ru7.f(d3bVar5.a).k(5, Long.valueOf(j), bool);
                        hw1 ha = hw1.ha(j);
                        ha.whenFullyVisible(new zpa(d3bVar5, ha, (byte) 13));
                        Q.presentFragment(ha);
                        return;
                    }
                    return;
                }
                d3bVar5.x2(0, true, null);
                return;
            case 5:
                d3b d3bVar6 = this.b;
                am.g(this.c);
                e41 k = d3bVar6.j().k(false);
                k.u = true;
                k.j();
                return;
            case 6:
                d3b d3bVar7 = this.b;
                String str6 = this.c;
                d3bVar7.dismiss();
                Context context5 = d3bVar7.getContext();
                v11.u(context5, "https://" + li7.s1(d3bVar7.a).P2 + "/" + str6);
                return;
            case 7:
                d3b d3bVar8 = this.b;
                String str7 = this.c;
                Context context6 = d3bVar8.getContext();
                v11.w(context6, li7.s1(d3bVar8.a).n4.Q1.f + str7, false);
                return;
            default:
                d3b d3bVar9 = this.b;
                String str8 = this.c;
                Context context7 = d3bVar9.getContext();
                v11.w(context7, li7.s1(d3bVar9.a).n4.Q1.f + str8, false);
                return;
        }
    }
}
