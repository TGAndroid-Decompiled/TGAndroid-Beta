package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class zc3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final fd3 c;

    public zc3(fd3 fd3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = fd3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        fd3 fd3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ed3 ed3Var = (ed3) obj;
                    fd3Var.C(ed3Var.a, ed3Var);
                    fd3Var.w.add(ed3Var);
                }
                arrayList.clear();
                fd3Var.u.remove(arrayList);
                return;
            default:
                int i2 = Integer.MAX_VALUE;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((zc9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    zc9 zc9Var = (zc9) arrayList.get(size3);
                    View view = zc9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    fd3Var.y.add(zc9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(fd3Var.h()).setStartDelay((zc9Var.b() - i2) * fd3Var.D).setInterpolator(fd3Var.h);
                    animate.setUpdateListener(new xc3(fd3Var, zc9Var, (byte) 1));
                    animate.setListener(new ad3(fd3Var, zc9Var, view, animate)).start();
                }
                arrayList.clear();
                fd3Var.t.remove(arrayList);
                return;
        }
    }
}
