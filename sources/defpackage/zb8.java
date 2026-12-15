package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class zb8 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ac8 ac8Var = (ac8) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) zhcVar.H;
        i35 i35Var = ac8Var.h;
        e35 e35Var = ac8Var.e;
        ac8Var.a = savedStarGift.gift.id;
        ac8Var.setPadding(0, 0, 0, 0);
        ac8Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        ac8Var.b = (TL_stars.starGiftAttributeBackdrop) a7b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        ac8Var.c = (TL_stars.starGiftAttributePattern) a7b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        e35Var.e(ac8Var.b);
        e35Var.f(ac8Var.c);
        if (i35Var != null) {
            i35Var.setBackdrop(ac8Var.b);
            String concat = "#".concat(fi6.E(savedStarGift.gift.num, ','));
            i35Var.b = concat;
            i35Var.a.h(9, concat, false);
        }
        ac8Var.b(zhcVar.e, false);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new ac8(rxbVar, context, true);
    }
}
