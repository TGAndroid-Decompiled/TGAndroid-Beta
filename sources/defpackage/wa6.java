package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class wa6 extends LimitPreviewView {
    public final xa6 q0;

    public wa6(xa6 xa6Var, Context context, int i, int i2, int i3, float f, rxb rxbVar) {
        super(context, i, i2, i3, f, rxbVar);
        this.q0 = xa6Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
