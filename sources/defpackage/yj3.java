package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class yj3 extends FragmentContextView {
    public final byte X0;
    public final sl3 Y0;

    public yj3(sl3 sl3Var, Context context, sl3 sl3Var2, byte b) {
        super(context, sl3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = sl3Var;
                super(context, sl3Var2, false);
                return;
            default:
                this.Y0 = sl3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        sl3 sl3Var = this.Y0;
        switch (b) {
            case 0:
                vl3 vl3Var = sl3Var.L1;
                FrameLayout frameLayout = sl3Var.I1;
                if (i == 0) {
                    z = true;
                }
                vl3Var.j(frameLayout, z, true);
                return;
            default:
                vl3 vl3Var2 = sl3Var.L1;
                FrameLayout frameLayout2 = sl3Var.K1;
                if (i == 0) {
                    z = true;
                }
                vl3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
