package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ze6 implements eq7 {
    public final pc6 a;
    public final String b;
    public final e c;
    public final long d;
    public final Integer e;
    public final Bundle f;
    public final LaunchActivity h;

    public ze6(LaunchActivity launchActivity, pc6 pc6Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = pc6Var;
        this.b = str;
        this.c = eVar;
        this.d = j;
        this.e = num;
        this.f = bundle;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            el.r0((e) y50.g(1, launchActivity.h0), null, xo6.M0(2131748714, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void f(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            String str = this.b;
            long j = this.d;
            e eVar = this.c;
            if (str == null || !(eVar instanceof yx1) || ((yx1) eVar).a() != j) {
                if (eVar instanceof yx1) {
                    yx1 yx1Var = (yx1) eVar;
                    if (yx1Var.a() == j && this.e == null) {
                        cn.E3(5.0f, yx1Var.E0, null);
                        tz0.APP_ERROR.a();
                        lu1 lu1Var = yx1Var.e0;
                        for (int i = 0; i < lu1Var.getChildCount(); i++) {
                            cn.E3(5.0f, lu1Var.getChildAt(i), null);
                        }
                        a actionBar = yx1Var.getActionBar();
                        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                            cn.E3(5.0f, actionBar.getChildAt(i2), null);
                        }
                    }
                }
                eVar = new yx1(this.f);
                ((ActionBarLayout) launchActivity.O()).S(eVar);
            }
            cn.h3(new qn7(this, this.b, this.d, eVar, (byte) 13), 150L);
        }
    }
}
