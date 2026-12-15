package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class x8a extends faa {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final y8a T;

    public x8a(y8a y8aVar, Context context, x9a x9aVar, View view, r9a r9aVar, rxb rxbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(y8aVar.e, context, x9aVar, view, r9aVar, rxbVar);
        this.T = y8aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
