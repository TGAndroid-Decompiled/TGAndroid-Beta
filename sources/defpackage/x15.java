package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class x15 extends ChatActivityEnterView {
    public final b25 V7;

    public x15(b25 b25Var, Activity activity, w15 w15Var) {
        super(activity, w15Var, null, false, null);
        this.V7 = b25Var;
    }

    @Override
    public final void E0(Menu menu) {
        gw1.D6(menu, null, false, false, false, false);
    }

    @Override
    public final void e1(float f) {
        b25 b25Var = this.V7;
        b25Var.l1.setInputBubbleHeight(f);
        b25Var.y0();
    }
}
