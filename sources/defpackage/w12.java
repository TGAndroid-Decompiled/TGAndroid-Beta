package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class w12 extends xk8 {
    public final hu6 a;
    public final f32 b;

    public w12(f32 f32Var, hu6 hu6Var) {
        this.b = f32Var;
        this.a = hu6Var;
    }

    @Override
    public final void L(int i, gnc gncVar, final boolean z, final int i2, int i3, final boolean z2) {
        f32 f32Var = this.b;
        f32Var.u4 = true;
        if (f32Var.d3 == null) {
            return;
        }
        final hu6 hu6Var = this.a;
        hu6Var.s = gncVar;
        dk.X(f32Var.N2, 0L, f32Var.f0() + 1, new glc() {
            @Override
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, hu6Var);
                w12.this.b.d3.x0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
