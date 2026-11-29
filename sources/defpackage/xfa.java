package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class xfa implements View.OnClickListener {
    public final byte a;
    public final dha b;

    public xfa(dha dhaVar, byte b) {
        this.a = b;
        this.b = dhaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        dha dhaVar = this.b;
        switch (b) {
            case 0:
                dhaVar.Q0(true);
                return;
            case 1:
                vh2 vh2Var = dhaVar.Z1;
                vh2Var.a(!vh2Var.a.q, true);
                dhaVar.W0();
                return;
            case 2:
                m8 m8Var = dhaVar.E2;
                if (m8Var != null && m8Var.isShowing()) {
                    dhaVar.E2.d(true);
                }
                dhaVar.Q0(false);
                return;
            case 3:
                m8 m8Var2 = dhaVar.E2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    dhaVar.E2.d(true);
                }
                dhaVar.Q0(true);
                return;
            case 4:
                String[] strArr = dhaVar.j2;
                if (dhaVar.P1.m() == 0) {
                    if (dhaVar.i2 || strArr[0] != null) {
                        dhaVar.dismiss();
                        PhotoViewer.r0().z(true, false);
                        if (strArr[0] == null && dhaVar.g2) {
                            dhaVar.h2 = true;
                            Toast.makeText(dhaVar.getContext(), nd6.M0(2131748501, null), 0).show();
                            return;
                        }
                        dhaVar.getContext();
                        dhaVar.G0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = dhaVar.j2;
                if (dhaVar.P1.m() == 0) {
                    if (dhaVar.i2 || strArr2[0] != null) {
                        dhaVar.dismiss();
                        if (strArr2[0] == null && dhaVar.g2) {
                            dhaVar.h2 = true;
                            Toast.makeText(dhaVar.getContext(), nd6.M0(2131748501, null), 0).show();
                            return;
                        }
                        dhaVar.getContext();
                        dhaVar.G0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = dhaVar.j2;
                if (dhaVar.P1.m() == 0) {
                    if (dhaVar.i2 || strArr3[0] != null) {
                        dhaVar.dismiss();
                        if (strArr3[0] == null && dhaVar.g2) {
                            dhaVar.h2 = true;
                            Toast.makeText(dhaVar.getContext(), nd6.M0(2131748501, null), 0).show();
                            return;
                        }
                        dhaVar.getContext();
                        dhaVar.G0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
