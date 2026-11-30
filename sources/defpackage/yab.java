package defpackage;

import android.content.Context;
public final class yab extends k76 {
    public final abb u0;

    public yab(abb abbVar, Context context, float f) {
        super(context, f);
        this.u0 = abbVar;
    }

    @Override
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
