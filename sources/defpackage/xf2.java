package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.WallpapersListActivity;
public final class xf2 implements View.OnClickListener {
    public final byte a;
    public final mg2 b;

    public xf2(mg2 mg2Var, byte b) {
        this.a = b;
        this.b = mg2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        mg2 mg2Var = this.b;
        switch (b) {
            case 0:
                b32 b32Var = mg2Var.N1;
                p22 p22Var = b32Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                io ioVar = mg2Var.P1;
                if (p22Var == chatAttachAlertPhotoLayout) {
                    ioVar.setText(jh6.M0(2131752097, null));
                    b32 b32Var2 = mg2Var.N1;
                    if (b32Var2.x1 == null) {
                        p22[] p22VarArr = b32Var2.F1;
                        Context context = b32Var2.getContext();
                        ewb ewbVar = b32Var2.a;
                        ?? p22Var2 = new p22(b32Var2, ewbVar, context);
                        p22Var2.K = am.M(80.0f);
                        p22Var2.N = (byte) 3;
                        bv bvVar = new bv(p22Var2, context, ewbVar, (byte) 7);
                        p22Var2.J = bvVar;
                        uz0 uz0Var = new uz0(p22Var2, context);
                        p22Var2.M = uz0Var;
                        bvVar.setAdapter(uz0Var);
                        bvVar.setClipToPadding(false);
                        bvVar.setItemAnimator(null);
                        bvVar.setLayoutAnimation(null);
                        bvVar.setVerticalScrollBarEnabled(false);
                        hxb.l(bvVar, 21, jwb.A5, ewbVar);
                        p22Var2.addView(bvVar, b1f.c(-1.0f, -1));
                        p22Var2.a(bvVar);
                        bvVar.setOnScrollListener(new y(p22Var2, (byte) 18));
                        js0 js0Var = new js0(p22Var2, p22Var2.K, (byte) 1);
                        p22Var2.L = js0Var;
                        js0Var.O = new js1(p22Var2, (byte) 1);
                        bvVar.setLayoutManager(js0Var);
                        b32Var2.x1 = p22Var2;
                        p22VarArr[13] = p22Var2;
                        p22Var2.setDelegate(new cx(b32Var2, (byte) 4));
                    }
                    b32Var2.d1(b32Var2.x1);
                    z32 z32Var = mg2Var.N1.x1;
                    boolean z = mg2Var.C1;
                    uz0 uz0Var2 = z32Var.M;
                    ((ArrayList) uz0Var2.e).clear();
                    WallpapersListActivity.B0((ArrayList) uz0Var2.e, z);
                    uz0Var2.f();
                    return;
                }
                ioVar.setText(jh6.M0(2131745187, null));
                b32 b32Var3 = mg2Var.N1;
                b32Var3.d1(b32Var3.p1);
                return;
            case 1:
                if (mg2Var.E0()) {
                    mg2Var.I0(true);
                    mg2Var.P0(true);
                    return;
                }
                mg2Var.dismiss();
                return;
            case 2:
                if (mg2Var.I1 == null) {
                    mg2Var.K0(!mg2Var.C1);
                    return;
                }
                return;
            default:
                mg2Var.z0(false);
                return;
        }
    }
}
