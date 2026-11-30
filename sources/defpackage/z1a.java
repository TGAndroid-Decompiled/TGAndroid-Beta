package defpackage;

import android.view.View;
public final class z1a implements qu7, fd {
    public final byte a;
    public final c2a b;

    public z1a(c2a c2aVar, byte b) {
        this.a = b;
        this.b = c2aVar;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        os5 I0 = hl.I0(a7dVar, false);
        c2a c2aVar = this.b;
        c2aVar.e = I0;
        c2aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        c2aVar.b.requestLayout();
        return a7d.b;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        c2a c2aVar = this.b;
        switch (b) {
            case 1:
                id idVar2 = c2aVar.d0;
                if (idVar2 != null) {
                    idVar2.dismiss();
                    return;
                }
                return;
            default:
                id idVar3 = c2aVar.d0;
                if (idVar3 != null) {
                    idVar3.dismiss();
                    c2aVar.d0 = null;
                }
                c2aVar.dismiss();
                return;
        }
    }
}
