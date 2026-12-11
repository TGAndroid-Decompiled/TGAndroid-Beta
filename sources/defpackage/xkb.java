package defpackage;

import android.content.Context;
import android.view.View;
public final class xkb extends gj6 {
    public final ykb S;

    public xkb(ykb ykbVar, Context context, float f) {
        super(context, f);
        this.S = ykbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
