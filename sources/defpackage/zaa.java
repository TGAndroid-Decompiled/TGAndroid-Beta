package defpackage;

import android.content.Context;
import android.view.View;
public final class zaa extends iv8 {
    public final aba Q;

    public zaa(aba abaVar, Context context) {
        super(2, null, context);
        this.Q = abaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        aba abaVar = this.Q;
        if (abaVar.getParent() instanceof View) {
            ((View) abaVar.getParent()).invalidate();
        }
    }
}
