package defpackage;

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;
public final class xz implements Runnable {
    public final byte a;
    public final Context b;
    public final stb c;
    public final TL_stars.StarGift d;

    public xz(Context context, stb stbVar, TL_stars.StarGift starGift, byte b) {
        this.a = b;
        this.b = context;
        this.c = stbVar;
        this.d = starGift;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                e00.W0(this.c, this.b, this.d);
                return;
            default:
                e00.W0(this.c, this.b, this.d);
                return;
        }
    }
}
