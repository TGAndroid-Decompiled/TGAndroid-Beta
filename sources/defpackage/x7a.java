package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class x7a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final e9a c;

    public x7a(e9a e9aVar, boolean z, byte b) {
        this.a = b;
        this.c = e9aVar;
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
        e9a e9aVar = this.c;
        switch (b) {
            case 0:
                r7a r7aVar = e9aVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                r7aVar.setVisibility(i);
                b8a b8aVar = e9aVar.i0;
                if (!z) {
                    i2 = 0;
                }
                b8aVar.setVisibility(i2);
                e9aVar.G1 = null;
                if (!z && (arrayList2 = e9aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = e9aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    e9aVar.r0.E(false);
                }
                if (!z && (arrayList = e9aVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = e9aVar.k0;
                if (z && e9aVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                e9aVar.J1 = null;
                return;
        }
    }
}
