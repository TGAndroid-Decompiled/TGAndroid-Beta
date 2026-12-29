package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class w1b implements Runnable {
    public final byte a;
    public final z6b b;
    public final TL_stars.TL_starGiftUnique c;

    public w1b(z6b z6bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = z6bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        z6b z6bVar = this.b;
        switch (b) {
            case 0:
                if (z6bVar instanceof xm9) {
                    ((xm9) z6bVar).t(tL_starGiftUnique);
                    return;
                }
                return;
            default:
                if (z6bVar instanceof xm9) {
                    ((xm9) z6bVar).t(tL_starGiftUnique);
                    return;
                }
                return;
        }
    }
}
