package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vz4 extends ChatActivityEnterView {
    public final zz4 Z7;

    public vz4(zz4 zz4Var, Activity activity, uz4 uz4Var) {
        super(activity, uz4Var, null, false, null);
        this.Z7 = zz4Var;
    }

    @Override
    public final void E0(Menu menu) {
        bw1.E6(menu, null, false, false, false, false);
    }

    @Override
    public final void e1(float f) {
        zz4 zz4Var = this.Z7;
        zz4Var.l1.setInputBubbleHeight(f);
        zz4Var.y0();
    }
}
