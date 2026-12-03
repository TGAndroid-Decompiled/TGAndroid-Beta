package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class y91 extends FragmentContextView {
    public final byte X0 = 0;
    public final e Y0;

    public y91(q5c q5cVar, Context context, q5c q5cVar2) {
        super(context, q5cVar2, null, false, null);
        this.Y0 = q5cVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                ia1 ia1Var = (ia1) eVar;
                ul3 ul3Var = ia1Var.I;
                FrameLayout frameLayout = ia1Var.J;
                if (i == 0) {
                    z = true;
                }
                ul3Var.j(frameLayout, z, true);
                return;
            default:
                q5c q5cVar = (q5c) eVar;
                ul3 ul3Var2 = q5cVar.V0;
                FrameLayout frameLayout2 = q5cVar.G0;
                if (i == 0) {
                    z = true;
                }
                ul3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public y91(ia1 ia1Var, Context context, ia1 ia1Var2, w91 w91Var, rtb rtbVar) {
        super(context, ia1Var2, w91Var, false, rtbVar);
        this.Y0 = ia1Var;
    }
}
