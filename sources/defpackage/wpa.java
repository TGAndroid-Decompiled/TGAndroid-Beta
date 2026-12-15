package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class wpa extends gw1 {
    public boolean Yd;
    public final int Zd;
    public final nsa ae;

    public wpa(nsa nsaVar, Bundle bundle, int i) {
        super(bundle);
        this.ae = nsaVar;
        this.Zd = i;
        this.Yd = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        nsa nsaVar = this.ae;
        zra zraVar = nsaVar.V;
        if (this.Yd) {
            if (this.k0 != null) {
                ya("");
                this.k0.P(zraVar.x, false);
            }
            ht1 ht1Var = this.D1;
            if (ht1Var != null) {
                ht1Var.e(zraVar.y, false);
            }
            my6 mediaDataController = nsaVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            ud9 ud9Var = zraVar.y;
            String str = zraVar.x;
            ArrayList arrayList = zraVar.n;
            ArrayList arrayList2 = zraVar.h;
            int i = zraVar.w;
            boolean z3 = zraVar.s;
            mediaDataController.R0 = ud9Var;
            mediaDataController.e1 = str;
            boolean[] zArr = mediaDataController.Y0;
            zArr[0] = z3;
            zArr[1] = true;
            ArrayList arrayList3 = mediaDataController.a1;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            mediaDataController.b1.clear();
            mediaDataController.b1.addAll(arrayList);
            mediaDataController.n2();
            int[] iArr = mediaDataController.X0;
            iArr[0] = i;
            iArr[1] = 0;
            mediaDataController.f1 = this.Zd;
            mediaDataController.getNotificationCenter().k(ov7.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Yd = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
