package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w26 implements rd7 {
    public final sh5 a;
    public final String b;
    public final e c;
    public final long d;
    public final Integer e;
    public final Bundle f;
    public final LaunchActivity h;

    public w26(LaunchActivity launchActivity, sh5 sh5Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = sh5Var;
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
            ij.r0((e) b00.g(1, launchActivity.e0), null, sc6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void l(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            String str = this.b;
            long j = this.d;
            e eVar = this.c;
            if (str == null || !(eVar instanceof cv1) || ((cv1) eVar).a() != j) {
                if (eVar instanceof cv1) {
                    cv1 cv1Var = (cv1) eVar;
                    if (cv1Var.a() == j && this.e == null) {
                        gl.B3(5.0f, cv1Var.A0, null);
                        yw0.APP_ERROR.a();
                        pr1 pr1Var = cv1Var.a0;
                        for (int i = 0; i < pr1Var.getChildCount(); i++) {
                            gl.B3(5.0f, pr1Var.getChildAt(i), null);
                        }
                        a actionBar = cv1Var.getActionBar();
                        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                            gl.B3(5.0f, actionBar.getChildAt(i2), null);
                        }
                    }
                }
                eVar = new cv1(this.f);
                ((ActionBarLayout) launchActivity.N()).S(eVar);
            }
            gl.e3(new jb7(this, this.b, this.d, eVar, (byte) 13), 150L);
        }
    }
}
