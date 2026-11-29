package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class zh1 implements mfc {
    public final wi1 a;
    public final int b;
    public final View c;

    public zh1(wi1 wi1Var, int i, View view) {
        this.a = wi1Var;
        this.b = i;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
        wi1 wi1Var = this.a;
        int i = wi1Var.V;
        int i2 = this.b;
        if (i2 == i) {
            wi1Var.n = l.longValue();
            wi1Var.h1(true);
        } else if (i2 == wi1Var.d0) {
            wi1Var.x = l.longValue();
            wi1Var.i1();
        } else if (i2 == wi1Var.g0) {
            if (l.longValue() == 0) {
                wi1Var.E = null;
            } else if (tL_starGiftUnique != null) {
                TLRPC.TL_emojiStatusCollectible p0 = ye7.p0(tL_starGiftUnique);
                if (num != null) {
                    p0.flags |= 1;
                    p0.until = num.intValue();
                }
                wi1Var.E = p0;
                wi1Var.s = -1;
                wi1Var.x = 0L;
            } else {
                TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                tL_emojiStatus.document_id = l.longValue();
                if (num != null) {
                    tL_emojiStatus.flags |= 1;
                    tL_emojiStatus.until = num.intValue();
                }
                wi1Var.E = tL_emojiStatus;
            }
            wi1Var.i1();
        }
        wi1Var.e1(true);
        ki1 ki1Var = (ki1) this.c;
        long longValue = l.longValue();
        if (tL_starGiftUnique != null) {
            z = true;
        } else {
            z = false;
        }
        ki1Var.c(longValue, z, true);
        wi1Var.g1(true);
    }
}
