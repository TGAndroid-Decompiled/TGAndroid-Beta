package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class xa8 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ya8 ya8Var = (ya8) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) ggcVar.H;
        v25 v25Var = ya8Var.h;
        r25 r25Var = ya8Var.e;
        ya8Var.a = savedStarGift.gift.id;
        ya8Var.setPadding(0, 0, 0, 0);
        ya8Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        ya8Var.b = (TL_stars.starGiftAttributeBackdrop) o5b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        ya8Var.c = (TL_stars.starGiftAttributePattern) o5b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        r25Var.e(ya8Var.b);
        r25Var.f(ya8Var.c);
        if (v25Var != null) {
            v25Var.setBackdrop(ya8Var.b);
            String concat = "#".concat(jh6.E(savedStarGift.gift.num, ','));
            v25Var.b = concat;
            v25Var.a.h(9, concat, false);
        }
        ya8Var.b(ggcVar.e, false);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new ya8(ewbVar, context, true);
    }
}
