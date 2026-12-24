package defpackage;

import java.util.ArrayList;
public final class vwc implements Runnable {
    public final byte a;
    public final bxc b;

    public vwc(bxc bxcVar, byte b) {
        this.a = b;
        this.b = bxcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bxc bxcVar = this.b;
        switch (b) {
            case 0:
                bxcVar.Y0(true);
                return;
            case 1:
                bxcVar.X1.setVisibility(8);
                return;
            case 2:
                bxcVar.U0();
                bxcVar.c1(true, false);
                return;
            case 3:
                hw7 hw7Var = bxcVar.T1;
                hw7Var.b.s(xo6.M0(2131745395, null), true);
                return;
            case 4:
                hw7 hw7Var2 = bxcVar.T1;
                hw7Var2.b.s(xo6.M0(2131749336, null), true);
                return;
            case 5:
                bxcVar.U0();
                bxcVar.c1(true, false);
                return;
            case 6:
                bxcVar.X1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = bxcVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(x57.e0(bxcVar.a).m1);
                    bxcVar.b1(true, true);
                    return;
                }
                return;
            case 8:
                bxcVar.U0();
                bxcVar.c1(true, false);
                return;
            case 9:
                bxcVar.b1(true, true);
                return;
            case 10:
                bxcVar.dismiss();
                return;
            default:
                bxcVar.U0();
                bxcVar.c1(true, false);
                return;
        }
    }
}
