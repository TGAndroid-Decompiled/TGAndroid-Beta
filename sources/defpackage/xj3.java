package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class xj3 extends FragmentContextView {
    public final byte X0;
    public final rl3 Y0;

    public xj3(rl3 rl3Var, Context context, rl3 rl3Var2, byte b) {
        super(context, rl3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = rl3Var;
                super(context, rl3Var2, false);
                return;
            default:
                this.Y0 = rl3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        rl3 rl3Var = this.Y0;
        switch (b) {
            case 0:
                ul3 ul3Var = rl3Var.L1;
                FrameLayout frameLayout = rl3Var.I1;
                if (i == 0) {
                    z = true;
                }
                ul3Var.j(frameLayout, z, true);
                return;
            default:
                ul3 ul3Var2 = rl3Var.L1;
                FrameLayout frameLayout2 = rl3Var.K1;
                if (i == 0) {
                    z = true;
                }
                ul3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
