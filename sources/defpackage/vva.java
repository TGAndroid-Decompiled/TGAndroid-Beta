package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class vva implements View.OnClickListener {
    public final byte a;
    public final bxa b;

    public vva(bxa bxaVar, byte b) {
        this.a = b;
        this.b = bxaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bxa bxaVar = this.b;
        switch (b) {
            case 0:
                bxaVar.L0(true);
                return;
            case 1:
                wk2 wk2Var = bxaVar.Y1;
                wk2Var.a(!wk2Var.a.q, true);
                bxaVar.R0();
                return;
            case 2:
                o8 o8Var = bxaVar.D2;
                if (o8Var != null && o8Var.isShowing()) {
                    bxaVar.D2.d(true);
                }
                bxaVar.L0(false);
                return;
            case 3:
                o8 o8Var2 = bxaVar.D2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    bxaVar.D2.d(true);
                }
                bxaVar.L0(true);
                return;
            case 4:
                String[] strArr = bxaVar.i2;
                if (bxaVar.O1.m() == 0) {
                    if (bxaVar.h2 || strArr[0] != null) {
                        bxaVar.dismiss();
                        PhotoViewer.s0().B(true, false);
                        if (strArr[0] == null && bxaVar.f2) {
                            bxaVar.g2 = true;
                            Toast.makeText(bxaVar.getContext(), qo6.M0(2131748418, null), 0).show();
                            return;
                        }
                        bxaVar.getContext();
                        bxaVar.B0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = bxaVar.i2;
                if (bxaVar.O1.m() == 0) {
                    if (bxaVar.h2 || strArr2[0] != null) {
                        bxaVar.dismiss();
                        if (strArr2[0] == null && bxaVar.f2) {
                            bxaVar.g2 = true;
                            Toast.makeText(bxaVar.getContext(), qo6.M0(2131748418, null), 0).show();
                            return;
                        }
                        bxaVar.getContext();
                        bxaVar.B0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = bxaVar.i2;
                if (bxaVar.O1.m() == 0) {
                    if (bxaVar.h2 || strArr3[0] != null) {
                        bxaVar.dismiss();
                        if (strArr3[0] == null && bxaVar.f2) {
                            bxaVar.g2 = true;
                            Toast.makeText(bxaVar.getContext(), qo6.M0(2131748418, null), 0).show();
                            return;
                        }
                        bxaVar.getContext();
                        bxaVar.B0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
