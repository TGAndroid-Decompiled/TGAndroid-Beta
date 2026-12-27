package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class z42 extends FragmentContextView {
    public final FrameLayout a1;
    public final d52 b1;

    public z42(d52 d52Var, Context context, e eVar, FrameLayout frameLayout, krd krdVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, krdVar);
        this.b1 = d52Var;
        this.a1 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        cq3 cq3Var = this.b1.R;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        cq3Var.j(this.a1, z, true);
    }
}
