package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class vy2 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public vy2(bz2 bz2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = bz2Var;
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
                fz2 fz2Var = ((bz2) obj2).a;
                if (fz2Var.w != null && fz2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        fz2Var.l.A(fz2Var.W);
                    } else if (intValue == 1) {
                        fz2Var.l.s(fz2Var.W);
                    } else if (intValue == 2) {
                        fz2Var.l.s(null);
                    } else if (intValue == 3) {
                        fz2Var.l.G(fz2Var.W);
                    } else if (intValue == 4) {
                        fz2Var.l.p(fz2Var.W);
                    } else if (intValue == 5) {
                        uz6.e0(fz2Var.r).d(2, fz2Var.b0, fz2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    fz2Var.d();
                    return;
                }
                return;
            case 1:
                z71 z71Var = (z71) obj2;
                Runnable runnable = (Runnable) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    if (z) {
                        str = "lastseen";
                    } else {
                        str = "readtime";
                    }
                    R.presentFragment(new PremiumPreviewFragment(0, str));
                    z71Var.dismiss();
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
                k59 k59Var = (k59) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((kua) k59Var.b).h.p();
                }
                runnable4.run();
                return;
        }
    }

    public vy2(k59 k59Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = k59Var;
        this.b = z;
        this.d = runnable;
    }

    public vy2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
