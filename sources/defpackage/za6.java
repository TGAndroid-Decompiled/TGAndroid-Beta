package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class za6 extends LimitPreviewView {
    public final ab6 q0;

    public za6(ab6 ab6Var, Context context, int i, int i2, int i3, float f, ayb aybVar) {
        super(context, i, i2, i3, f, aybVar);
        this.q0 = ab6Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
