package defpackage;

import android.content.Context;
public final class wf6 extends d09 {
    public final ig6 a0;

    public wf6(ig6 ig6Var, Context context, f6c f6cVar) {
        super(f6cVar, context, true);
        this.a0 = ig6Var;
    }

    @Override
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
