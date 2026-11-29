package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class xz implements Runnable {
    public final byte a;
    public final Context b;
    public final wqb c;
    public final TL_stars.StarGift d;

    public xz(Context context, wqb wqbVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = wqbVar;
        this.d = starGift;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                e00.c1(this.c, this.b, this.d);
                return;
            default:
                e00.c1(this.c, this.b, this.d);
                return;
        }
    }
}
