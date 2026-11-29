package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class wx4 extends ChatActivityEnterView {
    public final ay4 g8;

    public wx4(ay4 ay4Var, Activity activity, vx4 vx4Var) {
        super(activity, vx4Var, null, false, null);
        this.g8 = ay4Var;
    }

    @Override
    public final void F0(Menu menu) {
        zv1.E6(menu, null, false, false, false, false);
    }

    @Override
    public final void h1(float f) {
        ay4 ay4Var = this.g8;
        ay4Var.p1.setInputBubbleHeight(f);
        ay4Var.E0();
    }
}
