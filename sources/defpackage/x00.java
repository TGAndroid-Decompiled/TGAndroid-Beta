package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class x00 implements Runnable {
    public final byte a;
    public final Context b;
    public final ule c;
    public final TL_stars.StarGift d;

    public x00(Context context, ule uleVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = uleVar;
        this.d = starGift;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                e10.X0(this.c, this.b, this.d);
                return;
            default:
                e10.X0(this.c, this.b, this.d);
                return;
        }
    }
}
