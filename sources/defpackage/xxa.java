package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
public final class xxa extends zw1 {
    public boolean ce;
    public final int de;
    public final m0b ee;

    public xxa(m0b m0bVar, Bundle bundle, int i) {
        super(bundle);
        this.ee = m0bVar;
        this.de = i;
        this.ce = true;
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        m0b m0bVar = this.ee;
        yza yzaVar = m0bVar.L;
        if (this.ce) {
            if (this.n0 != null) {
                Fa("");
                this.n0.P(yzaVar.x, false);
            }
            zt1 zt1Var = this.G1;
            if (zt1Var != null) {
                zt1Var.e(yzaVar.y, false);
            }
            l47 mediaDataController = m0bVar.i1.getMediaDataController();
            int classGuid = getClassGuid();
            vk9 vk9Var = yzaVar.y;
            String str = yzaVar.x;
            ArrayList arrayList = yzaVar.n;
            ArrayList arrayList2 = yzaVar.h;
            int i = yzaVar.w;
            boolean z3 = yzaVar.s;
            mediaDataController.U0 = vk9Var;
            mediaDataController.h1 = str;
            boolean[] zArr = mediaDataController.b1;
            zArr[0] = z3;
            zArr[1] = true;
            ArrayList arrayList3 = mediaDataController.d1;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            mediaDataController.e1.clear();
            mediaDataController.e1.addAll(arrayList);
            mediaDataController.n2();
            int[] iArr = mediaDataController.a1;
            iArr[0] = i;
            iArr[1] = 0;
            mediaDataController.i1 = this.de;
            mediaDataController.getNotificationCenter().k(v18.J0, Integer.valueOf(classGuid), 0, Integer.valueOf(mediaDataController.e0()), Long.valueOf(mediaDataController.getUserConfig().e()), Integer.valueOf(mediaDataController.i1), Integer.valueOf(mediaDataController.k0()), Boolean.TRUE);
            this.ce = false;
        }
        super.onTransitionAnimationStart(z, z2);
    }
}
