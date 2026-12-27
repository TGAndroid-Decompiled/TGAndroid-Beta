package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class xr8 extends bob {
    public final yr8 p2;

    public xr8(yr8 yr8Var, Context context, Object obj, TLObject tLObject, krd krdVar) {
        super(context, obj, tLObject, krdVar);
        this.p2 = yr8Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.p2.b;
        if (photoViewer.X3 == this) {
            photoViewer.X3 = null;
        }
    }
}
