package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class we6 implements rp7 {
    public final mc6 a;
    public final String b;
    public final e c;
    public final long d;
    public final Integer e;
    public final Bundle f;
    public final LaunchActivity h;

    public we6(LaunchActivity launchActivity, mc6 mc6Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = mc6Var;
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
            el.r0((e) y50.g(1, launchActivity.h0), null, uo6.M0(2131748717, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void f(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            String str = this.b;
            long j = this.d;
            e eVar = this.c;
            if (str == null || !(eVar instanceof wx1) || ((wx1) eVar).a() != j) {
                if (eVar instanceof wx1) {
                    wx1 wx1Var = (wx1) eVar;
                    if (wx1Var.a() == j && this.e == null) {
                        cn.E3(5.0f, wx1Var.E0, null);
                        sz0.APP_ERROR.a();
                        ju1 ju1Var = wx1Var.e0;
                        for (int i = 0; i < ju1Var.getChildCount(); i++) {
                            cn.E3(5.0f, ju1Var.getChildAt(i), null);
                        }
                        a actionBar = wx1Var.getActionBar();
                        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                            cn.E3(5.0f, actionBar.getChildAt(i2), null);
                        }
                    }
                }
                eVar = new wx1(this.f);
                ((ActionBarLayout) launchActivity.O()).S(eVar);
            }
            cn.h3(new bn7(this, this.b, this.d, eVar, (byte) 13), 150L);
        }
    }
}
