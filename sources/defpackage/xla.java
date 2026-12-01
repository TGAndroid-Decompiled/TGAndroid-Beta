package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class xla extends FragmentContextView {
    public final eoa X0;

    public xla(eoa eoaVar, Context context, e eVar, eoa eoaVar2, ysb ysbVar) {
        super(context, eVar, eoaVar2, false, ysbVar);
        this.X0 = eoaVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        eoa eoaVar = this.X0;
        bl3 bl3Var = eoaVar.S0;
        FrameLayout frameLayout = eoaVar.T0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        bl3Var.j(frameLayout, z, true);
    }
}
