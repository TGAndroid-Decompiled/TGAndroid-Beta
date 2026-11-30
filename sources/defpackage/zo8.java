package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;
public final class zo8 extends f5a {
    public final sc7 f2;
    public final v4a[] g2;
    public final PremiumPreviewFragment h2;

    public zo8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, trb trbVar, int i2, sc7 sc7Var, v4a[] v4aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, trbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = sc7Var;
        this.g2 = v4aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        v4a v4aVar = this.g2[0];
        if (v4aVar != null) {
            this.h2.v0 = null;
            v4aVar.dismiss();
        }
    }
}
