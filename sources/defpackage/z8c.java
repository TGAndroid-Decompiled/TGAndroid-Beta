package defpackage;

import android.view.View;
public final class z8c implements View.OnClickListener {
    public final s9c a;

    public z8c(s9c s9cVar) {
        this.a = s9cVar;
    }

    @Override
    public final void onClick(View view) {
        s9c s9cVar = this.a;
        if (s9cVar.N) {
            dk.g0(s9cVar, -s9cVar.a, null, s9cVar.f(), null, false, s9cVar.K, new mg1(this, (byte) 7), s9cVar.getResourceProvider());
            return;
        }
        s9cVar.getMessagesController().k(s9cVar.a, s9cVar.getUserConfig().f(), null, s9cVar, false, new ks4(s9cVar, (byte) 3), new u8c(s9cVar));
        ov7.e().k(ov7.N4, new Object[0]);
        s9cVar.T0(false);
    }
}
