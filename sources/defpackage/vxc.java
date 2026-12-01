package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
public final class vxc extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        wxc wxcVar = (wxc) view;
        iyc iycVar = wxcVar.y0;
        if (iycVar != null) {
            iycVar.h.remove(wxcVar);
        }
        ValueAnimator valueAnimator = wxcVar.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        wxcVar.z0 = 1.0f;
        wxcVar.E.setAlpha(1.0f);
        wxcVar.x0 = (TL_wallet.nftItem) hdcVar.H;
        wxcVar.y0 = (iyc) hdcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = wxcVar.x0.gift;
        wxcVar.k(false, true, 0.0f);
        wxcVar.i(savedStarGift, true, false);
        iyc iycVar2 = wxcVar.y0;
        if (iycVar2 != null) {
            iycVar2.i(wxcVar);
        }
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        ?? g05Var = new g05(i, atbVar, context);
        g05Var.z0 = 1.0f;
        g05Var.setStateListAnimator(null);
        g05Var.setWillNotDraw(false);
        return g05Var;
    }

    @Override
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) hdcVar.H).address, ((TL_wallet.nftItem) hdcVar2.H).address);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
