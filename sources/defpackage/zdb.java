package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class zdb extends ImageReceiver {
    public final Runnable[] K1;
    public final nw0 L1;

    public zdb(Runnable[] runnableArr, nw0 nw0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = nw0Var;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            pl.r(runnable);
            ((xdb) this.L1.d).run();
        }
        pl.e3(new icb(this, (byte) 5));
        return h0;
    }
}
