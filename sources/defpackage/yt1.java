package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class yt1 extends FragmentContextView {
    public final byte a1;
    public final rx1 b1;

    public yt1(rx1 rx1Var, Context context, rx1 rx1Var2, krd krdVar, byte b) {
        super(context, rx1Var2, null, true, krdVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = rx1Var;
                super(context, rx1Var2, null, false, krdVar);
                return;
            default:
                this.b1 = rx1Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        rx1 rx1Var = this.b1;
        switch (b) {
            case 0:
                v22 v22Var = rx1Var.f1;
                FrameLayout frameLayout = rx1Var.t2;
                if (i == 0) {
                    z = true;
                }
                v22Var.j(frameLayout, z, true);
                return;
            default:
                v22 v22Var2 = rx1Var.f1;
                FrameLayout frameLayout2 = rx1Var.r2;
                if (i == 0) {
                    z = true;
                }
                v22Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
