package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class yd3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final ee3 c;

    public yd3(ee3 ee3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = ee3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        ee3 ee3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    de3 de3Var = (de3) obj;
                    ee3Var.C(de3Var.a, de3Var);
                    ee3Var.w.add(de3Var);
                }
                arrayList.clear();
                ee3Var.u.remove(arrayList);
                return;
            default:
                int i2 = Integer.MAX_VALUE;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((ef9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    ef9 ef9Var = (ef9) arrayList.get(size3);
                    View view = ef9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    ee3Var.y.add(ef9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ee3Var.h()).setStartDelay((ef9Var.b() - i2) * ee3Var.D).setInterpolator(ee3Var.h);
                    animate.setUpdateListener(new wd3(ee3Var, ef9Var, (byte) 1));
                    animate.setListener(new zd3(ee3Var, ef9Var, view, animate)).start();
                }
                arrayList.clear();
                ee3Var.t.remove(arrayList);
                return;
        }
    }
}
