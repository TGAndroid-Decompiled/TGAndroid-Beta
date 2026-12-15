package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class z15 extends ChatActivityEnterView {
    public final d25 V7;

    public z15(d25 d25Var, Activity activity, y15 y15Var) {
        super(activity, y15Var, null, false, null);
        this.V7 = d25Var;
    }

    @Override
    public final void E0(Menu menu) {
        gw1.D6(menu, null, false, false, false, false);
    }

    @Override
    public final void e1(float f) {
        d25 d25Var = this.V7;
        d25Var.l1.setInputBubbleHeight(f);
        d25Var.y0();
    }
}
