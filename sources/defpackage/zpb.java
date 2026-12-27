package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class zpb extends ImageReceiver {
    public final Runnable[] Q1;
    public final ey0 R1;

    public zpb(Runnable[] runnableArr, ey0 ey0Var) {
        super(null);
        this.Q1 = runnableArr;
        this.R1 = ey0Var;
    }

    @Override
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        boolean g0 = super.g0(drawable, str, i, z, i2);
        Runnable runnable = this.Q1[0];
        if (runnable != null) {
            an.r(runnable);
            ((lpb) this.R1.d).run();
        }
        an.h3(new tcb(this, (byte) 21));
        return g0;
    }
}
