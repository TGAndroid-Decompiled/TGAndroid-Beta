package defpackage;

import android.view.View;
import android.widget.Toast;
import org.telegram.ui.PhotoViewer;
public final class zka implements View.OnClickListener {
    public final byte a;
    public final gma b;

    public zka(gma gmaVar, byte b) {
        this.a = b;
        this.b = gmaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        gma gmaVar = this.b;
        switch (b) {
            case 0:
                gmaVar.K0(true);
                return;
            case 1:
                mi2 mi2Var = gmaVar.V1;
                mi2Var.a(!mi2Var.a.q, true);
                gmaVar.Q0();
                return;
            case 2:
                o8 o8Var = gmaVar.A2;
                if (o8Var != null && o8Var.isShowing()) {
                    gmaVar.A2.d(true);
                }
                gmaVar.K0(false);
                return;
            case 3:
                o8 o8Var2 = gmaVar.A2;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    gmaVar.A2.d(true);
                }
                gmaVar.K0(true);
                return;
            case 4:
                String[] strArr = gmaVar.f2;
                if (gmaVar.L1.m() == 0) {
                    if (gmaVar.e2 || strArr[0] != null) {
                        gmaVar.dismiss();
                        PhotoViewer.r0().A(true, false);
                        if (strArr[0] == null && gmaVar.c2) {
                            gmaVar.d2 = true;
                            Toast.makeText(gmaVar.getContext(), jh6.M0(2131748506, null), 0).show();
                            return;
                        }
                        gmaVar.getContext();
                        gmaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                String[] strArr2 = gmaVar.f2;
                if (gmaVar.L1.m() == 0) {
                    if (gmaVar.e2 || strArr2[0] != null) {
                        gmaVar.dismiss();
                        if (strArr2[0] == null && gmaVar.c2) {
                            gmaVar.d2 = true;
                            Toast.makeText(gmaVar.getContext(), jh6.M0(2131748506, null), 0).show();
                            return;
                        }
                        gmaVar.getContext();
                        gmaVar.A0();
                        return;
                    }
                    return;
                }
                return;
            default:
                String[] strArr3 = gmaVar.f2;
                if (gmaVar.L1.m() == 0) {
                    if (gmaVar.e2 || strArr3[0] != null) {
                        gmaVar.dismiss();
                        if (strArr3[0] == null && gmaVar.c2) {
                            gmaVar.d2 = true;
                            Toast.makeText(gmaVar.getContext(), jh6.M0(2131748506, null), 0).show();
                            return;
                        }
                        gmaVar.getContext();
                        gmaVar.A0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
