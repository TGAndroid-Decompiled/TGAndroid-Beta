package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class y12 extends FragmentContextView {
    public final FrameLayout a1;
    public final c22 b1;

    public y12(c22 c22Var, Context context, e eVar, FrameLayout frameLayout, wue wueVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, wueVar);
        this.b1 = c22Var;
        this.a1 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        ml3 ml3Var = this.b1.R;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        ml3Var.j(this.a1, z, true);
    }
}
