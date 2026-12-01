package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class xla extends FragmentContextView {
    public final foa X0;

    public xla(foa foaVar, Context context, e eVar, foa foaVar2, atb atbVar) {
        super(context, eVar, foaVar2, false, atbVar);
        this.X0 = foaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        foa foaVar = this.X0;
        bl3 bl3Var = foaVar.S0;
        FrameLayout frameLayout = foaVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        bl3Var.j(frameLayout, z, true);
    }
}
