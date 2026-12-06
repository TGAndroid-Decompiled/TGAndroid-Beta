package defpackage;

import android.content.Context;
import android.view.View;
public final class z7a extends yr8 {
    public final a8a N;

    public z7a(a8a a8aVar, Context context) {
        super(2, null, context);
        this.N = a8aVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        a8a a8aVar = this.N;
        if (a8aVar.getParent() instanceof View) {
            ((View) a8aVar.getParent()).invalidate();
        }
    }
}
