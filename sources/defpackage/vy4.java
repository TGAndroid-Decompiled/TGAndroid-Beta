package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_fragment;
public final class vy4 implements Runnable {
    public final byte a;
    public final Context b;
    public final TL_fragment.TL_collectibleInfo c;

    public vy4(Context context, TL_fragment.TL_collectibleInfo tL_collectibleInfo, byte b) {
        this.a = b;
        this.b = context;
        this.c = tL_collectibleInfo;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                l21.u(this.b, this.c.url);
                return;
            default:
                l21.u(this.b, this.c.url);
                return;
        }
    }
}
