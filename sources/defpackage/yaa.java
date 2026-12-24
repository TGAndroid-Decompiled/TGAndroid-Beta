package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class yaa extends fca {
    public final View R;
    public final TL_stars.TL_starGiftUnique S;
    public final zaa T;

    public yaa(zaa zaaVar, Context context, yba ybaVar, View view, sba sbaVar, k0c k0cVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(zaaVar.e, context, ybaVar, view, sbaVar, k0cVar);
        this.T = zaaVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}
