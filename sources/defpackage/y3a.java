package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class y3a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final f5a c;

    public y3a(f5a f5aVar, boolean z, byte b) {
        this.a = b;
        this.c = f5aVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        int i2 = 8;
        boolean z = this.b;
        f5a f5aVar = this.c;
        switch (b) {
            case 0:
                s3a s3aVar = f5aVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                s3aVar.setVisibility(i);
                c4a c4aVar = f5aVar.i0;
                if (!z) {
                    i2 = 0;
                }
                c4aVar.setVisibility(i2);
                f5aVar.G1 = null;
                if (!z && (arrayList2 = f5aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = f5aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    f5aVar.r0.E(false);
                }
                if (!z && (arrayList = f5aVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = f5aVar.k0;
                if (z && f5aVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                f5aVar.J1 = null;
                return;
        }
    }
}
