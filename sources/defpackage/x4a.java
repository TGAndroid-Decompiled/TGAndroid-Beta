package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class x4a extends e6a {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final y4a T;

    public x4a(y4a y4aVar, Context context, x5a x5aVar, View view, r5a r5aVar, atb atbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(y4aVar.e, context, x5aVar, view, r5aVar, atbVar);
        this.T = y4aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
