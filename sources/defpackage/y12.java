package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class y12 extends FragmentContextView {
    public final FrameLayout X0;
    public final c22 Y0;

    public y12(c22 c22Var, Context context, e eVar, FrameLayout frameLayout, trb trbVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, trbVar);
        this.Y0 = c22Var;
        this.X0 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        jk3 jk3Var = this.Y0.y;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        jk3Var.j(this.X0, z, true);
    }
}
