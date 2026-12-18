package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class zc6 implements mr7 {
    public final LaunchActivity a;
    public final int b;
    public final bp3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final ee h;

    public zc6(LaunchActivity launchActivity, int i, bp3 bp3Var, boolean z, ArrayList arrayList, Uri uri, ee eeVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = bp3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = eeVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        ee eeVar = this.h;
        String str = LaunchActivity.G1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle m = xv2.m("scrollToTopOnResume", true);
            if (!cm.R1()) {
                v18.f(this.b).k(v18.s, new Object[0]);
            }
            if (gl3.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            zw1 zw1Var = new zw1(m);
            zw1Var.U9 = true;
            aw5 N = launchActivity.N();
            bp3 bp3Var = this.c;
            if (bp3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (bp3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) N).T(zw1Var, z, z2);
        } else {
            ArrayList arrayList = this.e;
            launchActivity.a0 = arrayList;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.a0 = arrayList;
            }
            arrayList.add(0, this.f);
            launchActivity.j0(true);
        }
        try {
            eeVar.dismiss();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
