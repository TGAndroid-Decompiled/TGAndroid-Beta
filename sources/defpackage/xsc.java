package defpackage;

import android.content.Context;
public final class xsc extends gtc {
    public final htc v0;

    public xsc(htc htcVar, Context context, boolean z, int i, cyb cybVar) {
        super(i, cybVar, context, z);
        this.v0 = htcVar;
    }

    @Override
    public final void g(float f, int i, int i2) {
        int i3;
        boolean z;
        super.g(f, i, i2);
        if (f <= 0.5f) {
            i3 = i;
        } else {
            i3 = i2;
        }
        if (i < i2) {
            z = true;
        } else {
            z = false;
        }
        this.v0.z(i3, z);
    }
}
