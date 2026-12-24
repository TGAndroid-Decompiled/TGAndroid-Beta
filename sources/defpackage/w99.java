package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class w99 implements b06 {
    public final Runnable[] a;

    public w99(Runnable[] runnableArr) {
        this.a = runnableArr;
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (imageReceiver.A()) {
            Runnable[] runnableArr = this.a;
            if (runnableArr[0] != null) {
                vj9 x = imageReceiver.x();
                if (x == null) {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                } else if (x.u()) {
                    x.C0 = new h99(runnableArr, (byte) 3);
                } else {
                    runnableArr[0].run();
                    runnableArr[0] = null;
                }
            }
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
