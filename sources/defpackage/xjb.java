package defpackage;

import android.content.Context;
import android.view.View;
public final class xjb extends xh6 {
    public final yjb S;

    public xjb(yjb yjbVar, Context context, float f) {
        super(context, f);
        this.S = yjbVar;
    }

    @Override
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
