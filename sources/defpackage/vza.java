package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class vza extends FragmentContextView {
    public final a2b a1;

    public vza(a2b a2bVar, Context context, e eVar, a2b a2bVar2, h8c h8cVar) {
        super(context, eVar, a2bVar2, false, h8cVar);
        this.a1 = a2bVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        a2b a2bVar = this.a1;
        jq3 jq3Var = a2bVar.G0;
        FrameLayout frameLayout = a2bVar.H0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        jq3Var.j(frameLayout, z, true);
    }
}
