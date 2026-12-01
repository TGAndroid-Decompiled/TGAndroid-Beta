package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class vwa implements Runnable {
    public final byte a;
    public final a2b b;
    public final TL_stars.TL_starGiftUnique c;

    public vwa(a2b a2bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = a2bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        a2b a2bVar = this.b;
        switch (b) {
            case 0:
                if (a2bVar instanceof zh9) {
                    ((zh9) a2bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (a2bVar instanceof zh9) {
                    ((zh9) a2bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
