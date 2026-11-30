package defpackage;

import android.view.View;
public final class w2c implements View.OnClickListener {
    public final r3c a;

    public w2c(r3c r3cVar) {
        this.a = r3cVar;
    }

    @Override
    public final void onClick(View view) {
        r3c r3cVar = this.a;
        if (r3cVar.N) {
            jj.g0(r3cVar, -r3cVar.a, null, r3cVar.e(), null, false, r3cVar.K, new bf1(this, (byte) 7), r3cVar.getResourceProvider());
            return;
        }
        r3cVar.getMessagesController().k(r3cVar.a, r3cVar.getUserConfig().f(), null, r3cVar, false, new sp4(r3cVar, (byte) 3), new r2c(r3cVar));
        lq7.e().k(lq7.L4, new Object[0]);
        r3cVar.R0(false);
    }
}
