package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class z91 extends FragmentContextView {
    public final byte X0 = 1;
    public final e Y0;

    public z91(f7c f7cVar, Context context, f7c f7cVar2) {
        super(context, f7cVar2, null, false, null);
        this.Y0 = f7cVar;
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        e eVar = this.Y0;
        switch (b) {
            case 0:
                ja1 ja1Var = (ja1) eVar;
                ul3 ul3Var = ja1Var.I;
                FrameLayout frameLayout = ja1Var.J;
                if (i == 0) {
                    z = true;
                }
                ul3Var.j(frameLayout, z, true);
                return;
            default:
                f7c f7cVar = (f7c) eVar;
                ul3 ul3Var2 = f7cVar.V0;
                FrameLayout frameLayout2 = f7cVar.G0;
                if (i == 0) {
                    z = true;
                }
                ul3Var2.j(frameLayout2, z, true);
                return;
        }
    }

    public z91(ja1 ja1Var, Context context, ja1 ja1Var2, x91 x91Var, hvb hvbVar) {
        super(context, ja1Var2, x91Var, false, hvbVar);
        this.Y0 = ja1Var;
    }
}
