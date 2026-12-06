package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class w86 extends LimitPreviewView {
    public final x86 q0;

    public w86(x86 x86Var, Context context, int i, int i2, int i3, float f, nvb nvbVar) {
        super(context, i, i2, i3, f, nvbVar);
        this.q0 = x86Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
