package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class x66 implements gl7 {
    public final LaunchActivity a;
    public final int b;
    public final bm3 c;
    public final boolean d;
    public final ArrayList e;
    public final Uri f;
    public final de h;

    public x66(LaunchActivity launchActivity, int i, bm3 bm3Var, boolean z, ArrayList arrayList, Uri uri, de deVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = bm3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = deVar;
    }

    @Override
    public final void run(long j) {
        boolean z;
        de deVar = this.h;
        String str = LaunchActivity.C1;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        LaunchActivity launchActivity = this.a;
        boolean z2 = false;
        if (i != 0) {
            Bundle k = lu2.k("scrollToTopOnResume", true);
            if (!bm.R1()) {
                dv7.f(this.b).k(dv7.s, new Object[0]);
            }
            if (gi3.D(j)) {
                k.putLong("user_id", j);
            } else {
                k.putLong("chat_id", -j);
            }
            kw1 kw1Var = new kw1(k);
            kw1Var.Q9 = true;
            jq5 N = launchActivity.N();
            bm3 bm3Var = this.c;
            if (bm3Var == null && !this.d) {
                z = false;
            } else {
                z = true;
            }
            if (bm3Var == null) {
                z2 = true;
            }
            ((ActionBarLayout) N).U(kw1Var, z, z2);
        } else {
            ArrayList arrayList = this.e;
            launchActivity.X = arrayList;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.X = arrayList;
            }
            arrayList.add(0, this.f);
            launchActivity.j0(true);
        }
        try {
            deVar.dismiss();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
