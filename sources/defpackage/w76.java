package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class w76 extends LimitPreviewView {
    public final x76 t0;

    public w76(x76 x76Var, Context context, int i, int i2, int i3, float f, wue wueVar) {
        super(context, i, i2, i3, f, wueVar);
        this.t0 = x76Var;
    }

    @Override
    public final void invalidate() {
        if (this.t0.e.Z1) {
            return;
        }
        super.invalidate();
    }
}
