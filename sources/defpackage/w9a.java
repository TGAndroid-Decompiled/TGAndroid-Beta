package defpackage;

import android.content.Context;
import android.view.View;
public final class w9a extends zt8 {
    public final x9a N;

    public w9a(x9a x9aVar, Context context) {
        super(2, null, context);
        this.N = x9aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        x9a x9aVar = this.N;
        if (x9aVar.getParent() instanceof View) {
            ((View) x9aVar.getParent()).invalidate();
        }
    }
}
