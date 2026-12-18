package defpackage;

import android.view.View;
public final class wea implements i68, wd {
    public final byte a;
    public final zea b;

    public wea(zea zeaVar, byte b) {
        this.a = b;
        this.b = zeaVar;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        u16 I0 = cm.I0(codVar, false);
        zea zeaVar = this.b;
        zeaVar.e = I0;
        zeaVar.c.setPadding(I0.a, I0.b, I0.c, I0.d);
        zeaVar.b.requestLayout();
        return cod.b;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        zea zeaVar = this.b;
        switch (b) {
            case 1:
                ee eeVar2 = zeaVar.h0;
                if (eeVar2 != null) {
                    eeVar2.dismiss();
                    return;
                }
                return;
            default:
                ee eeVar3 = zeaVar.h0;
                if (eeVar3 != null) {
                    eeVar3.dismiss();
                    zeaVar.h0 = null;
                }
                zeaVar.dismiss();
                return;
        }
    }
}
