package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class w78 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        x78 x78Var = (x78) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) hdcVar.H;
        h05 h05Var = x78Var.h;
        d05 d05Var = x78Var.e;
        x78Var.a = savedStarGift.gift.id;
        x78Var.setPadding(0, 0, 0, 0);
        x78Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        x78Var.b = (TL_stars.starGiftAttributeBackdrop) j2b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        x78Var.c = (TL_stars.starGiftAttributePattern) j2b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        d05Var.d(x78Var.b);
        d05Var.e(x78Var.c);
        if (h05Var != null) {
            h05Var.setBackdrop(x78Var.b);
            String concat = "#".concat(ue6.E(savedStarGift.gift.num, ','));
            h05Var.b = concat;
            h05Var.a.h(9, concat, false);
        }
        x78Var.b(hdcVar.e, false);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new x78(atbVar, context, true);
    }
}
