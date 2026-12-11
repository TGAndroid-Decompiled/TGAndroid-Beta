package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class x0d extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        y0d y0dVar = (y0d) view;
        k1d k1dVar = y0dVar.z0;
        if (k1dVar != null) {
            k1dVar.h.remove(y0dVar);
        }
        ValueAnimator valueAnimator = y0dVar.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        y0dVar.A0 = 1.0f;
        y0dVar.E.setAlpha(1.0f);
        y0dVar.y0 = (TL_wallet.nftItem) ggcVar.H;
        y0dVar.z0 = (k1d) ggcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = y0dVar.y0.gift;
        y0dVar.k(false, true, 0.0f);
        y0dVar.i(savedStarGift, true, false);
        k1d k1dVar2 = y0dVar.z0;
        if (k1dVar2 != null) {
            k1dVar2.i(y0dVar);
        }
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        ?? u25Var = new u25(i, ewbVar, context);
        u25Var.A0 = 1.0f;
        u25Var.setStateListAnimator(null);
        u25Var.setWillNotDraw(false);
        return u25Var;
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) ggcVar.H).address, ((TL_wallet.nftItem) ggcVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
