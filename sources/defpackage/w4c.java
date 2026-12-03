package defpackage;

import android.view.View;
public final class w4c implements View.OnClickListener {
    public final q5c a;

    public w4c(q5c q5cVar) {
        this.a = q5cVar;
    }

    @Override
    public final void onClick(View view) {
        q5c q5cVar = this.a;
        if (q5cVar.N) {
            qj.g0(q5cVar, -q5cVar.a, null, q5cVar.f(), null, false, q5cVar.K, new ag1(this, (byte) 7), q5cVar.getResourceProvider());
            return;
        }
        q5cVar.getMessagesController().k(q5cVar.a, q5cVar.getUserConfig().f(), null, q5cVar, false, new hr4(q5cVar, (byte) 3), new r4c(q5cVar));
        ds7.e().k(ds7.L4, new Object[0]);
        q5cVar.S0(false);
    }
}
