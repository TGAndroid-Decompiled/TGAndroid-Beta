package defpackage;

import android.content.Context;
import org.telegram.ui.Components.RadioButton;
public final class wa2 extends RadioButton {
    public final xa2 y;

    public wa2(xa2 xa2Var, Context context) {
        super(context);
        this.y = xa2Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }
}
