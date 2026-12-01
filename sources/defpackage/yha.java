package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class yha implements View.OnClickListener {
    public final byte a;
    public final fja b;

    public yha(fja fjaVar, byte b) {
        this.a = b;
        this.b = fjaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fja fjaVar = this.b;
        switch (b) {
            case 0:
                fjaVar.K0(true);
                return;
            case 1:
                qh2 qh2Var = fjaVar.V1;
                qh2Var.a(!qh2Var.a.q, true);
                fjaVar.Q0();
                return;
            case 2:
                m8 m8Var = fjaVar.A2;
                if (m8Var != null && m8Var.isShowing()) {
                    fjaVar.A2.d(true);
                }
                fjaVar.K0(false);
                return;
            case 3:
                m8 m8Var2 = fjaVar.A2;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    fjaVar.A2.d(true);
                }
                fjaVar.K0(true);
                return;
            case 4:
                String[] strArr = fjaVar.f2;
                if (fjaVar.L1.m() == 0) {
                    if (fjaVar.e2 || strArr[0] != null) {
                        fjaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] == null && fjaVar.c2) {
                            fjaVar.d2 = true;
                            Toast.makeText(fjaVar.getContext(), ue6.M0(2131748525, null), 0).show();
                            return;
                        }
                        fjaVar.getContext();
                        fjaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = fjaVar.f2;
                if (fjaVar.L1.m() == 0) {
                    if (fjaVar.e2 || strArr2[0] != null) {
                        fjaVar.dismiss();
                        if (strArr2[0] == null && fjaVar.c2) {
                            fjaVar.d2 = true;
                            Toast.makeText(fjaVar.getContext(), ue6.M0(2131748525, null), 0).show();
                            return;
                        }
                        fjaVar.getContext();
                        fjaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = fjaVar.f2;
                if (fjaVar.L1.m() == 0) {
                    if (fjaVar.e2 || strArr3[0] != null) {
                        fjaVar.dismiss();
                        if (strArr3[0] == null && fjaVar.c2) {
                            fjaVar.d2 = true;
                            Toast.makeText(fjaVar.getContext(), ue6.M0(2131748525, null), 0).show();
                            return;
                        }
                        fjaVar.getContext();
                        fjaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
