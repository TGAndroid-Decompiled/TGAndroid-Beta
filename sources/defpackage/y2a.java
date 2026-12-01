package defpackage;

import android.view.View;
public final class y2a implements rv7, ed {
    public final byte a;
    public final b3a b;

    public y2a(b3a b3aVar, byte b) {
        this.a = b;
        this.b = b3aVar;
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        kt5 I0 = gl.I0(b8dVar, false);
        b3a b3aVar = this.b;
        b3aVar.e = I0;
        b3aVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        b3aVar.b.requestLayout();
        return b8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        b3a b3aVar = this.b;
        switch (b) {
            case 1:
                hd hdVar2 = b3aVar.d0;
                if (hdVar2 != null) {
                    hdVar2.dismiss();
                    return;
                }
                return;
            default:
                hd hdVar3 = b3aVar.d0;
                if (hdVar3 != null) {
                    hdVar3.dismiss();
                    b3aVar.d0 = null;
                }
                b3aVar.dismiss();
                return;
        }
    }
}
