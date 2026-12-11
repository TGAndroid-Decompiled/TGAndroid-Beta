package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class yeb extends ImageReceiver {
    public final Runnable[] K1;
    public final ww0 L1;

    public yeb(Runnable[] runnableArr, ww0 ww0Var) {
        super(null);
        this.K1 = runnableArr;
        this.L1 = ww0Var;
    }

    @Override
    public final boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean h0 = super.h0(drawable, str, i, z, i2);
        Runnable runnable = this.K1[0];
        if (runnable != null) {
            am.r(runnable);
            ((sdb) this.L1.d).run();
        }
        am.f3(new lab(this, (byte) 9));
        return h0;
    }
}
