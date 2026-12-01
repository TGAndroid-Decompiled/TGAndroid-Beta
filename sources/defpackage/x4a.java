package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class x4a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final e6a c;

    public x4a(e6a e6aVar, boolean z, byte b) {
        this.a = b;
        this.c = e6aVar;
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
        e6a e6aVar = this.c;
        switch (b) {
            case 0:
                r4a r4aVar = e6aVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                r4aVar.setVisibility(i);
                b5a b5aVar = e6aVar.i0;
                if (!z) {
                    i2 = 0;
                }
                b5aVar.setVisibility(i2);
                e6aVar.G1 = null;
                if (!z && (arrayList2 = e6aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = e6aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    e6aVar.r0.E(false);
                }
                if (!z && (arrayList = e6aVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = e6aVar.k0;
                if (z && e6aVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                e6aVar.J1 = null;
                return;
        }
    }
}
