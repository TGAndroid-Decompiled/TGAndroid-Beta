package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class w4a extends d6a {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final x4a T;

    public w4a(x4a x4aVar, Context context, w5a w5aVar, View view, q5a q5aVar, ysb ysbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(x4aVar.e, context, w5aVar, view, q5aVar, ysbVar);
        this.T = x4aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
