package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class yy2 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public yy2(ez2 ez2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = ez2Var;
        this.d = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                iz2 iz2Var = ((ez2) obj2).a;
                if (iz2Var.w != null && iz2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        iz2Var.l.z(iz2Var.W);
                    } else if (intValue == 1) {
                        iz2Var.l.s(iz2Var.W);
                    } else if (intValue == 2) {
                        iz2Var.l.s(null);
                    } else if (intValue == 3) {
                        iz2Var.l.E(iz2Var.W);
                    } else if (intValue == 4) {
                        iz2Var.l.p(iz2Var.W);
                    } else if (intValue == 5) {
                        py6.d0(iz2Var.r).d(2, iz2Var.b0, iz2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    iz2Var.d();
                    return;
                }
                return;
            case 1:
                c81 c81Var = (c81) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    if (z) {
                        str = "lastseen";
                    } else {
                        str = "readtime";
                    }
                    Q.presentFragment(new PremiumPreviewFragment(0, str));
                    c81Var.dismiss();
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                Runnable runnable2 = (Runnable) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (!z) {
                    runnable2 = runnable3;
                }
                runnable2.run();
                return;
            default:
                r89 r89Var = (r89) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((qsa) r89Var.b).J.p();
                }
                runnable4.run();
                return;
        }
    }

    public yy2(r89 r89Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = r89Var;
        this.b = z;
        this.d = runnable;
    }

    public yy2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
