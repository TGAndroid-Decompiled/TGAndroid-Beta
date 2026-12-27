package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class wb1 extends FragmentContextView {
    public final byte a1 = 0;
    public final e b1;

    public wb1(u3e u3eVar, Context context, u3e u3eVar2) {
        super(context, u3eVar2, null, false, null);
        this.b1 = u3eVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        e eVar = this.b1;
        switch (b) {
            case 0:
                gc1 gc1Var = (gc1) eVar;
                cq3 cq3Var = gc1Var.L;
                FrameLayout frameLayout = gc1Var.M;
                if (i == 0) {
                    z = true;
                }
                cq3Var.j(frameLayout, z, true);
                return;
            default:
                u3e u3eVar = (u3e) eVar;
                cq3 cq3Var2 = u3eVar.Y0;
                FrameLayout frameLayout2 = u3eVar.J0;
                if (i == 0) {
                    z = true;
                }
                cq3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public wb1(gc1 gc1Var, Context context, gc1 gc1Var2, ub1 ub1Var, krd krdVar) {
        super(context, gc1Var2, ub1Var, false, krdVar);
        this.b1 = gc1Var;
    }
}
