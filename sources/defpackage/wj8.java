package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class wj8 extends qeb {
    public final xj8 m2;

    public wj8(xj8 xj8Var, Context context, Object obj, TLObject tLObject, ayb aybVar) {
        super(context, obj, tLObject, aybVar);
        this.m2 = xj8Var;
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
