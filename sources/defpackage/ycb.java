package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class ycb implements View.OnClickListener {
    public final byte a;
    public final ldb b;

    public ycb(ldb ldbVar, byte b) {
        this.a = b;
        this.b = ldbVar;
    }

    @Override
    public final void onClick(View view) {
        jdb jdbVar;
        byte b = this.a;
        ldb ldbVar = this.b;
        switch (b) {
            case 0:
                if (ldbVar.T.getAlpha() >= 1.0f) {
                    ldbVar.k0.run();
                    return;
                }
                return;
            case 1:
                if (ldbVar.T.getAlpha() >= 1.0f) {
                    ldbVar.k0.run();
                    return;
                }
                return;
            case 2:
                ldbVar.c((bdb) view);
                return;
            case 3:
                ldbVar.c((bdb) view);
                return;
            default:
                jdb jdbVar2 = (jdb) view;
                if (jdbVar2.n) {
                    Runnable runnable = ldbVar.l0;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                TL_stars.StarGift starGift = jdbVar2.r;
                if (starGift == null) {
                    starGift = null;
                }
                boolean z = true;
                if (starGift != null && !jdbVar2.s) {
                    jdbVar2.a(null, true);
                    ldbVar.e(true);
                    return;
                }
                int i = 0;
                while (true) {
                    jdb[] jdbVarArr = ldbVar.n;
                    if (i < jdbVarArr.length && (jdbVar = jdbVarArr[i]) != view) {
                        if (jdbVar != null) {
                            TL_stars.StarGift starGift2 = jdbVar.r;
                            if (starGift2 == null) {
                                starGift2 = null;
                            }
                            if (starGift2 != null) {
                                z = false;
                            }
                        }
                        i++;
                    }
                }
                ldbVar.j0.a(new vh9(ldbVar, jdbVar2, (byte) 19), Boolean.valueOf(z));
                return;
        }
    }
}
