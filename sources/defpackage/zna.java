package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class zna extends gw1 {
    public boolean Vd;
    public final int Wd;
    public final oqa Xd;

    public zna(oqa oqaVar, Bundle bundle, int i) {
        super(bundle);
        this.Xd = oqaVar;
        this.Wd = i;
        this.Vd = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        oqa oqaVar = this.Xd;
        aqa aqaVar = oqaVar.V;
        if (this.Vd) {
            if (this.k0 != null) {
                Ba("");
                this.k0.P(aqaVar.x, false);
            }
            ft1 ft1Var = this.D1;
            if (ft1Var != null) {
                ft1Var.e(aqaVar.y, false);
            }
            yw6 mediaDataController = oqaVar.y1.getMediaDataController();
            int classGuid = getClassGuid();
            wb9 wb9Var = aqaVar.y;
            String str = aqaVar.x;
            ArrayList arrayList = aqaVar.n;
            ArrayList arrayList2 = aqaVar.h;
            int i = aqaVar.w;
            boolean z3 = aqaVar.s;
            mediaDataController.R0 = wb9Var;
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
            mediaDataController.f1 = this.Wd;
            mediaDataController.getNotificationCenter().k(yt7.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.f1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.Vd = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
