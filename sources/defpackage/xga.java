package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class xga implements View.OnClickListener {
    public final byte a;
    public final dia b;

    public xga(dia diaVar, byte b) {
        this.a = b;
        this.b = diaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        dia diaVar = this.b;
        switch (b) {
            case 0:
                diaVar.Q0(true);
                return;
            case 1:
                yg2 yg2Var = diaVar.Z1;
                yg2Var.a(!yg2Var.a.q, true);
                diaVar.W0();
                return;
            case 2:
                m8 m8Var = diaVar.E2;
                if (m8Var != null && m8Var.isShowing()) {
                    diaVar.E2.d(true);
                }
                diaVar.Q0(false);
                return;
            case 3:
                m8 m8Var2 = diaVar.E2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    diaVar.E2.d(true);
                }
                diaVar.Q0(true);
                return;
            case 4:
                String[] strArr = diaVar.j2;
                if (diaVar.P1.m() == 0) {
                    if (diaVar.i2 || strArr[0] != null) {
                        diaVar.dismiss();
                        PhotoViewer.r0().z(true, false);
                        if (strArr[0] == null && diaVar.g2) {
                            diaVar.h2 = true;
                            Toast.makeText(diaVar.getContext(), xd6.M0(2131748525, null), 0).show();
                            return;
                        }
                        diaVar.getContext();
                        diaVar.G0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = diaVar.j2;
                if (diaVar.P1.m() == 0) {
                    if (diaVar.i2 || strArr2[0] != null) {
                        diaVar.dismiss();
                        if (strArr2[0] == null && diaVar.g2) {
                            diaVar.h2 = true;
                            Toast.makeText(diaVar.getContext(), xd6.M0(2131748525, null), 0).show();
                            return;
                        }
                        diaVar.getContext();
                        diaVar.G0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = diaVar.j2;
                if (diaVar.P1.m() == 0) {
                    if (diaVar.i2 || strArr3[0] != null) {
                        diaVar.dismiss();
                        if (strArr3[0] == null && diaVar.g2) {
                            diaVar.h2 = true;
                            Toast.makeText(diaVar.getContext(), xd6.M0(2131748525, null), 0).show();
                            return;
                        }
                        diaVar.getContext();
                        diaVar.G0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
