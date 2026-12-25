package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class z75 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        qka qkaVar = (qka) view;
        qkaVar.setUser((TLRPC.User) yrcVar.H);
        qkaVar.c(yrcVar.e, false);
        qkaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        qka qkaVar = new qka(context, false, true, z6cVar, false);
        qkaVar.setCellBackgroundVisible(false);
        return qkaVar;
    }
}
