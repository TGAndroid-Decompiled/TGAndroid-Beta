package defpackage;

import android.app.Activity;
import android.view.Menu;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vx4 extends ChatActivityEnterView {
    public final zx4 Y7;

    public vx4(zx4 zx4Var, Activity activity, ux4 ux4Var) {
        super(activity, ux4Var, null, false, null);
        this.Y7 = zx4Var;
    }

    @Override
    public final void F0(Menu menu) {
        cv1.D6(menu, null, false, false, false, false);
    }

    @Override
    public final void f1(float f) {
        zx4 zx4Var = this.Y7;
        zx4Var.p1.setInputBubbleHeight(f);
        zx4Var.E0();
    }
}
