package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class wwa implements Runnable {
    public final byte a;
    public final b2b b;
    public final TL_stars.TL_starGiftUnique c;

    public wwa(b2b b2bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = b2bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        b2b b2bVar = this.b;
        switch (b) {
            case 0:
                if (b2bVar instanceof zh9) {
                    ((zh9) b2bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (b2bVar instanceof zh9) {
                    ((zh9) b2bVar).q(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
