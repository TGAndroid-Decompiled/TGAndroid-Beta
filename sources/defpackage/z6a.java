package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class z6a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final g8a c;

    public z6a(g8a g8aVar, boolean z, byte b) {
        this.a = b;
        this.c = g8aVar;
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
        g8a g8aVar = this.c;
        switch (b) {
            case 0:
                t6a t6aVar = g8aVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                t6aVar.setVisibility(i);
                d7a d7aVar = g8aVar.i0;
                if (!z) {
                    i2 = 0;
                }
                d7aVar.setVisibility(i2);
                g8aVar.G1 = null;
                if (!z && (arrayList2 = g8aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = g8aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    g8aVar.r0.E(false);
                }
                if (!z && (arrayList = g8aVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = g8aVar.k0;
                if (z && g8aVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                g8aVar.J1 = null;
                return;
        }
    }
}
