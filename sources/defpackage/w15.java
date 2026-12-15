package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class w15 extends ChatActivityEnterView {
    public final a25 V7;

    public w15(a25 a25Var, Activity activity, v15 v15Var) {
        super(activity, v15Var, null, false, null);
        this.V7 = a25Var;
    }

    @Override
    public final void E0(Menu menu) {
        gw1.D6(menu, null, false, false, false, false);
    }

    @Override
    public final void e1(float f) {
        a25 a25Var = this.V7;
        a25Var.l1.setInputBubbleHeight(f);
        a25Var.y0();
    }
}
