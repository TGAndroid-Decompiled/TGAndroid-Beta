package defpackage;

import android.view.View;
public final class zbc implements View.OnClickListener {
    public final scc a;

    public zbc(scc sccVar) {
        this.a = sccVar;
    }

    @Override
    public final void onClick(View view) {
        scc sccVar = this.a;
        if (sccVar.N) {
            dk.g0(sccVar, -sccVar.a, null, sccVar.f(), null, false, sccVar.K, new jg1(this, (byte) 7), sccVar.getResourceProvider());
            return;
        }
        sccVar.getMessagesController().k(sccVar.a, sccVar.getUserConfig().f(), null, sccVar, false, new ns4(sccVar, (byte) 3), new ubc(sccVar));
        xw7.e().k(xw7.Q4, new Object[0]);
        sccVar.T0(false);
    }
}
