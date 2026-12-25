package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class vya extends FragmentContextView {
    public final a1b a1;

    public vya(a1b a1bVar, Context context, e eVar, a1b a1bVar2, z6c z6cVar) {
        super(context, eVar, a1bVar2, false, z6cVar);
        this.a1 = a1bVar;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        a1b a1bVar = this.a1;
        hq3 hq3Var = a1bVar.G0;
        FrameLayout frameLayout = a1bVar.H0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        hq3Var.j(frameLayout, z, true);
    }
}
