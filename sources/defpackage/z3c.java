package defpackage;

import android.view.View;
public final class z3c implements View.OnClickListener {
    public final t4c a;

    public z3c(t4c t4cVar) {
        this.a = t4cVar;
    }

    @Override
    public final void onClick(View view) {
        t4c t4cVar = this.a;
        if (t4cVar.N) {
            ij.g0(t4cVar, -t4cVar.a, null, t4cVar.f(), null, false, t4cVar.K, new nf1(this, (byte) 7), t4cVar.getResourceProvider());
            return;
        }
        t4cVar.getMessagesController().k(t4cVar.a, t4cVar.getUserConfig().f(), null, t4cVar, false, new oq4(t4cVar, (byte) 3), new u3c(t4cVar));
        kr7.e().k(kr7.L4, new Object[0]);
        t4cVar.R0(false);
    }
}
