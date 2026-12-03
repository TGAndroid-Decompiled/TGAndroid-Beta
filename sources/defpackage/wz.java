package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class wz implements Runnable {
    public final byte a;
    public final Context b;
    public final rtb c;
    public final TL_stars.StarGift d;

    public wz(Context context, rtb rtbVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = rtbVar;
        this.d = starGift;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                d00.W0(this.c, this.b, this.d);
                return;
            default:
                d00.W0(this.c, this.b, this.d);
                return;
        }
    }
}
