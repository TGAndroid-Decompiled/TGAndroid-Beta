package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class x03 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public x03(d13 d13Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = d13Var;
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
                h13 h13Var = ((d13) obj2).a;
                if (h13Var.w != null && h13Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        h13Var.l.F(h13Var.W);
                    } else if (intValue == 1) {
                        h13Var.l.x(h13Var.W);
                    } else if (intValue == 2) {
                        h13Var.l.x(null);
                    } else if (intValue == 3) {
                        h13Var.l.K(h13Var.W);
                    } else if (intValue == 4) {
                        h13Var.l.u(h13Var.W);
                    } else if (intValue == 5) {
                        q57.e0(h13Var.r).d(2, h13Var.b0, h13Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    h13Var.d();
                    return;
                }
                return;
            case 1:
                n91 n91Var = (n91) obj2;
                Runnable runnable = (Runnable) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    if (z) {
                        str = "lastseen";
                    } else {
                        str = "readtime";
                    }
                    R.presentFragment(new PremiumPreviewFragment(0, str));
                    n91Var.dismiss();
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
                qs8 qs8Var = (qs8) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((s1b) qs8Var.b).h.p();
                }
                runnable4.run();
                return;
        }
    }

    public x03(qs8 qs8Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = qs8Var;
        this.b = z;
        this.d = runnable;
    }

    public x03(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
