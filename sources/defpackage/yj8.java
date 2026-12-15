package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class yj8 extends seb {
    public final zj8 m2;

    public yj8(zj8 zj8Var, Context context, Object obj, TLObject tLObject, cyb cybVar) {
        super(context, obj, tLObject, cybVar);
        this.m2 = zj8Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
