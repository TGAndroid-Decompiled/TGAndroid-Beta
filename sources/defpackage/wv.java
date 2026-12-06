package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;
public final class wv extends HorizontalScrollView {
    public final gn5 a;
    public final yv b;

    public wv(yv yvVar, Activity activity, gn5 gn5Var) {
        super(activity);
        this.b = yvVar;
        this.a = gn5Var;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        yv yvVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        gn5 gn5Var = this.a;
        if (gn5Var.d != null) {
            gn5Var.d = null;
            gn5Var.f = null;
        }
        yv yvVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = yvVar2.f;
        if (pageblockpreformatted2 != null && pageblockpreformatted2.diff && !yvVar2.n) {
            vx vxVar = yvVar2.b;
            if (vxVar != null) {
                vxVar.I = i;
            }
            if (yvVar2.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) yvVar2.getParent();
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    View childAt = viewGroup.getChildAt(i5);
                    if (childAt != yvVar2 && (childAt instanceof yv) && (pageblockpreformatted = (yvVar = (yv) childAt).f) != null && pageblockpreformatted.diff) {
                        yvVar.n = true;
                        yvVar.d.scrollTo(i, 0);
                        yvVar.n = false;
                    }
                }
            }
        }
    }
}
