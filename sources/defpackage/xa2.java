package defpackage;

import android.content.Context;
import org.telegram.ui.Components.RadioButton;
public final class xa2 extends RadioButton {
    public final ya2 y;

    public xa2(ya2 ya2Var, Context context) {
        super(context);
        this.y = ya2Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
