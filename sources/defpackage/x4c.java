package defpackage;

import android.view.View;
public final class x4c implements View.OnClickListener {
    public final r5c a;

    public x4c(r5c r5cVar) {
        this.a = r5cVar;
    }

    @Override
    public final void onClick(View view) {
        r5c r5cVar = this.a;
        if (r5cVar.N) {
            qj.g0(r5cVar, -r5cVar.a, null, r5cVar.f(), null, false, r5cVar.K, new ag1(this, (byte) 7), r5cVar.getResourceProvider());
            return;
        }
        r5cVar.getMessagesController().k(r5cVar.a, r5cVar.getUserConfig().f(), null, r5cVar, false, new ir4(r5cVar, (byte) 3), new s4c(r5cVar));
        es7.e().k(es7.L4, new Object[0]);
        r5cVar.S0(false);
    }
}
