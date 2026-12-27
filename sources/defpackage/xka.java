package defpackage;

import android.content.Context;
public final class xka extends gla {
    public final yka O;

    public xka(yka ykaVar, Context context, krd krdVar) {
        super(context, krdVar);
        this.O = ykaVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        yka ykaVar = this.O;
        ykaVar.j2 = an.M(78.0f) + measuredHeight;
        ykaVar.i2.G();
    }
}
