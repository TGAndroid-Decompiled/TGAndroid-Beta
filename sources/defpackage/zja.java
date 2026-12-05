package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class zja implements View.OnClickListener {
    public final byte a;
    public final fla b;

    public zja(fla flaVar, byte b) {
        this.a = b;
        this.b = flaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fla flaVar = this.b;
        switch (b) {
            case 0:
                flaVar.K0(true);
                return;
            case 1:
                di2 di2Var = flaVar.V1;
                di2Var.a(!di2Var.a.q, true);
                flaVar.Q0();
                return;
            case 2:
                n8 n8Var = flaVar.A2;
                if (n8Var != null && n8Var.isShowing()) {
                    flaVar.A2.d(true);
                }
                flaVar.K0(false);
                return;
            case 3:
                n8 n8Var2 = flaVar.A2;
                if (n8Var2 != null && n8Var2.isShowing()) {
                    flaVar.A2.d(true);
                }
                flaVar.K0(true);
                return;
            case 4:
                String[] strArr = flaVar.f2;
                if (flaVar.L1.m() == 0) {
                    if (flaVar.e2 || strArr[0] != null) {
                        flaVar.dismiss();
                        PhotoViewer.r0().B(true, false);
                        if (strArr[0] == null && flaVar.c2) {
                            flaVar.d2 = true;
                            Toast.makeText(flaVar.getContext(), ag6.M0(2131748522, null), 0).show();
                            return;
                        }
                        flaVar.getContext();
                        flaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = flaVar.f2;
                if (flaVar.L1.m() == 0) {
                    if (flaVar.e2 || strArr2[0] != null) {
                        flaVar.dismiss();
                        if (strArr2[0] == null && flaVar.c2) {
                            flaVar.d2 = true;
                            Toast.makeText(flaVar.getContext(), ag6.M0(2131748522, null), 0).show();
                            return;
                        }
                        flaVar.getContext();
                        flaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = flaVar.f2;
                if (flaVar.L1.m() == 0) {
                    if (flaVar.e2 || strArr3[0] != null) {
                        flaVar.dismiss();
                        if (strArr3[0] == null && flaVar.c2) {
                            flaVar.d2 = true;
                            Toast.makeText(flaVar.getContext(), ag6.M0(2131748522, null), 0).show();
                            return;
                        }
                        flaVar.getContext();
                        flaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
