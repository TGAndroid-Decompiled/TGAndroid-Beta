package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class wi8 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        xi8 xi8Var = (xi8) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) zqcVar.H;
        p75 p75Var = xi8Var.h;
        l75 l75Var = xi8Var.e;
        xi8Var.a = savedStarGift.gift.id;
        xi8Var.setPadding(0, 0, 0, 0);
        xi8Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        xi8Var.b = (TL_stars.starGiftAttributeBackdrop) afb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        xi8Var.c = (TL_stars.starGiftAttributePattern) afb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        l75Var.e(xi8Var.b);
        l75Var.f(xi8Var.c);
        if (p75Var != null) {
            p75Var.setBackdrop(xi8Var.b);
            String concat = "#".concat(on6.E(savedStarGift.gift.num, ','));
            p75Var.b = concat;
            p75Var.a.h(9, concat, false);
        }
        xi8Var.b(zqcVar.e, false);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new xi8(f6cVar, context, true);
    }
}
