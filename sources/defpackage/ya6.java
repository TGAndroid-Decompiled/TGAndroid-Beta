package defpackage;

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class ya6 extends LimitPreviewView {
    public final za6 q0;

    public ya6(za6 za6Var, Context context, int i, int i2, int i3, float f, yxb yxbVar) {
        super(context, i, i2, i3, f, yxbVar);
        this.q0 = za6Var;
    }

    @Override
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
