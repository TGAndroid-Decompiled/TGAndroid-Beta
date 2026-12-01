package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w46 implements uf7 {
    public final tj5 a;
    public final String b;
    public final e c;
    public final long d;
    public final Integer e;
    public final Bundle f;
    public final LaunchActivity h;

    public w46(LaunchActivity launchActivity, tj5 tj5Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = tj5Var;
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
            ij.r0((e) m00.g(1, launchActivity.e0), null, ue6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void l(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            zd4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            String str = this.b;
            long j = this.d;
            e eVar = this.c;
            if (str == null || !(eVar instanceof ov1) || ((ov1) eVar).a() != j) {
                if (eVar instanceof ov1) {
                    ov1 ov1Var = (ov1) eVar;
                    if (ov1Var.a() == j && this.e == null) {
                        gl.B3(5.0f, ov1Var.A0, null);
                        jx0.APP_ERROR.a();
                        as1 as1Var = ov1Var.a0;
                        for (int i = 0; i < as1Var.getChildCount(); i++) {
                            gl.B3(5.0f, as1Var.getChildAt(i), null);
                        }
                        a actionBar = ov1Var.getActionBar();
                        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                            gl.B3(5.0f, actionBar.getChildAt(i2), null);
                        }
                    }
                }
                eVar = new ov1(this.f);
                ((ActionBarLayout) launchActivity.N()).S(eVar);
            }
            gl.e3(new md7(this, this.b, this.d, eVar, (byte) 13), 150L);
        }
    }
}
