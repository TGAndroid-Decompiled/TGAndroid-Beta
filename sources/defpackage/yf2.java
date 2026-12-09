package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class yf2 implements View.OnClickListener {
    public final byte a;
    public final ng2 b;

    public yf2(ng2 ng2Var, byte b) {
        this.a = b;
        this.b = ng2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ng2 ng2Var = this.b;
        switch (b) {
            case 0:
                f32 f32Var = ng2Var.N1;
                t22 t22Var = f32Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
                io ioVar = ng2Var.P1;
                if (t22Var == chatAttachAlertPhotoLayout) {
                    ioVar.setText(kh6.M0(2131752096, null));
                    f32 f32Var2 = ng2Var.N1;
                    if (f32Var2.x1 == null) {
                        t22[] t22VarArr = f32Var2.F1;
                        Context context = f32Var2.getContext();
                        iwb iwbVar = f32Var2.a;
                        ?? t22Var2 = new t22(f32Var2, iwbVar, context);
                        t22Var2.K = bm.M(80.0f);
                        t22Var2.N = (byte) 3;
                        cv cvVar = new cv(t22Var2, context, iwbVar, (byte) 7);
                        t22Var2.J = cvVar;
                        uz0 uz0Var = new uz0(t22Var2, context);
                        t22Var2.M = uz0Var;
                        cvVar.setAdapter(uz0Var);
                        cvVar.setClipToPadding(false);
                        cvVar.setItemAnimator(null);
                        cvVar.setLayoutAnimation(null);
                        cvVar.setVerticalScrollBarEnabled(false);
                        lxb.l(cvVar, 21, nwb.A5, iwbVar);
                        t22Var2.addView(cvVar, k1f.c(-1.0f, -1));
                        t22Var2.a(cvVar);
                        cvVar.setOnScrollListener(new y(t22Var2, (byte) 18));
                        is0 is0Var = new is0(t22Var2, t22Var2.K, (byte) 1);
                        t22Var2.L = is0Var;
                        is0Var.O = new ls1(t22Var2, (byte) 1);
                        cvVar.setLayoutManager(is0Var);
                        f32Var2.x1 = t22Var2;
                        t22VarArr[13] = t22Var2;
                        t22Var2.setDelegate(new dx(f32Var2, (byte) 4));
                    }
                    f32Var2.d1(f32Var2.x1);
                    d42 d42Var = ng2Var.N1.x1;
                    boolean z = ng2Var.C1;
                    uz0 uz0Var2 = d42Var.M;
                    ((ArrayList) uz0Var2.e).clear();
                    WallpapersListActivity.A0((ArrayList) uz0Var2.e, z);
                    uz0Var2.f();
                    return;
                }
                ioVar.setText(kh6.M0(2131745201, null));
                f32 f32Var3 = ng2Var.N1;
                f32Var3.d1(f32Var3.p1);
                return;
            case 1:
                if (ng2Var.E0()) {
                    ng2Var.I0(true);
                    ng2Var.P0(true);
                    return;
                }
                ng2Var.dismiss();
                return;
            case 2:
                if (ng2Var.I1 == null) {
                    ng2Var.K0(!ng2Var.C1);
                    return;
                }
                return;
            default:
                ng2Var.z0(false);
                return;
        }
    }
}
