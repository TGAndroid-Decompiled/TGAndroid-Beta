package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class zn8 extends g4a {
    public final yb7 f2;
    public final w3a[] g2;
    public final PremiumPreviewFragment h2;

    public zn8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, wqb wqbVar, int i2, yb7 yb7Var, w3a[] w3aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, wqbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = yb7Var;
        this.g2 = w3aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        w3a w3aVar = this.g2[0];
        if (w3aVar != null) {
            this.h2.v0 = null;
            w3aVar.dismiss();
        }
    }
}
