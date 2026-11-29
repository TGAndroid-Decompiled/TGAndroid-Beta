package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class z2a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final g4a c;

    public z2a(g4a g4aVar, boolean z, byte b) {
        this.a = b;
        this.c = g4aVar;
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
        g4a g4aVar = this.c;
        switch (b) {
            case 0:
                t2a t2aVar = g4aVar.j0;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                t2aVar.setVisibility(i);
                d3a d3aVar = g4aVar.i0;
                if (!z) {
                    i2 = 0;
                }
                d3aVar.setVisibility(i2);
                g4aVar.G1 = null;
                if (!z && (arrayList2 = g4aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = g4aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    g4aVar.r0.E(false);
                }
                if (!z && (arrayList = g4aVar.D1) != null) {
                    arrayList.clear();
                    return;
                }
                return;
            default:
                FrameLayout frameLayout = g4aVar.k0;
                if (z && g4aVar.j0.getVisibility() == 0) {
                    i2 = 0;
                }
                frameLayout.setVisibility(i2);
                g4aVar.J1 = null;
                return;
        }
    }
}
