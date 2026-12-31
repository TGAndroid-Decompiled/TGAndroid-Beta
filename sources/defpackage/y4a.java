package defpackage;

import android.content.Context;
import android.view.View;
public final class y4a extends lq8 {
    public final z4a Q;

    public y4a(z4a z4aVar, Context context) {
        super(2, null, context);
        this.Q = z4aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        z4a z4aVar = this.Q;
        if (z4aVar.getParent() instanceof View) {
            ((View) z4aVar.getParent()).invalidate();
        }
    }
}
