package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class wga implements View.OnClickListener {
    public final byte a;
    public final bia b;

    public wga(bia biaVar, byte b) {
        this.a = b;
        this.b = biaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bia biaVar = this.b;
        switch (b) {
            case 0:
                biaVar.L0(true);
                return;
            case 1:
                xg2 xg2Var = biaVar.Y1;
                xg2Var.a(!xg2Var.a.q, true);
                biaVar.R0();
                return;
            case 2:
                o8 o8Var = biaVar.D2;
                if (o8Var != null && o8Var.isShowing()) {
                    biaVar.D2.d(true);
                }
                biaVar.L0(false);
                return;
            case 3:
                o8 o8Var2 = biaVar.D2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    biaVar.D2.d(true);
                }
                biaVar.L0(true);
                return;
            case 4:
                String[] strArr = biaVar.i2;
                if (biaVar.O1.m() == 0) {
                    if (biaVar.h2 || strArr[0] != null) {
                        biaVar.dismiss();
                        PhotoViewer.q0().A(true, false);
                        if (strArr[0] == null && biaVar.f2) {
                            biaVar.g2 = true;
                            Toast.makeText(biaVar.getContext(), rf6.M0(2131748415, null), 0).show();
                            return;
                        }
                        biaVar.getContext();
                        biaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = biaVar.i2;
                if (biaVar.O1.m() == 0) {
                    if (biaVar.h2 || strArr2[0] != null) {
                        biaVar.dismiss();
                        if (strArr2[0] == null && biaVar.f2) {
                            biaVar.g2 = true;
                            Toast.makeText(biaVar.getContext(), rf6.M0(2131748415, null), 0).show();
                            return;
                        }
                        biaVar.getContext();
                        biaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = biaVar.i2;
                if (biaVar.O1.m() == 0) {
                    if (biaVar.h2 || strArr3[0] != null) {
                        biaVar.dismiss();
                        if (strArr3[0] == null && biaVar.f2) {
                            biaVar.g2 = true;
                            Toast.makeText(biaVar.getContext(), rf6.M0(2131748415, null), 0).show();
                            return;
                        }
                        biaVar.getContext();
                        biaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
