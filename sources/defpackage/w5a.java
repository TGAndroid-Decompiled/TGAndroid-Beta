package defpackage;

import android.view.View;
public final class w5a implements ty7, ud {
    public final byte a;
    public final z5a b;

    public w5a(z5a z5aVar, byte b) {
        this.a = b;
        this.b = z5aVar;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        xv5 I0 = am.I0(kbdVar, false);
        z5a z5aVar = this.b;
        z5aVar.e = I0;
        z5aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        z5aVar.b.requestLayout();
        return kbd.b;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        z5a z5aVar = this.b;
        switch (b) {
            case 1:
                ce ceVar2 = z5aVar.d0;
                if (ceVar2 != null) {
                    ceVar2.dismiss();
                    return;
                }
                return;
            default:
                ce ceVar3 = z5aVar.d0;
                if (ceVar3 != null) {
                    ceVar3.dismiss();
                    z5aVar.d0 = null;
                }
                z5aVar.dismiss();
                return;
        }
    }
}
