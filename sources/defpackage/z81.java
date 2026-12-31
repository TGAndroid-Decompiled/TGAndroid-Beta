package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class z81 extends r81 {
    public er2 n;
    public final ArrayList r;
    public in2 s;
    public final e91 w;

    public z81(e91 e91Var) {
        super(e91Var, 1);
        this.w = e91Var;
        this.r = new ArrayList();
    }

    @Override
    public final void F() {
        boolean z;
        super.F();
        ArrayList arrayList = this.r;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i < arrayList2.size()) {
                String path = ((x81) arrayList2.get(i)).d.a.getPath();
                if (((x81) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new ds6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        if (this.s == null) {
            in2 in2Var = new in2(new ColorDrawable(ave.v0(null, ave.R9, false)), ave.L4);
            this.s = in2Var;
            in2Var.x = true;
        }
        wla wlaVar = (wla) rc9Var.a;
        k81 k81Var = ((x81) this.e.get(i)).d;
        Object tag = wlaVar.getTag();
        ImageReceiver imageReceiver = wlaVar.c;
        if (k81Var == tag) {
            z = true;
        } else {
            z = false;
        }
        wlaVar.setTag(k81Var);
        int max = (int) Math.max(100.0f, pm.f1().x / pm.p);
        byte b = k81Var.d;
        File file = k81Var.a;
        if (b == 1) {
            imageReceiver.b0(tq5.g("vthumb://0:" + file.getAbsolutePath()), of4.p(max, max, "_"), this.s, null, null, 0);
            wlaVar.m(pm.j0(k81Var.c, false, false), true);
        } else {
            imageReceiver.b0(tq5.g("thumb://0:" + file.getAbsolutePath()), of4.p(max, max, "_"), this.s, null, null, 0);
            wlaVar.m(pm.j0(k81Var.c, false, false), false);
        }
        wlaVar.j(this.w.h.j.contains(k81Var), z);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new er2(viewGroup.getContext(), (wue) null);
        }
        y81 y81Var = new y81(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        y81Var.setStyle(1);
        return new rc9(y81Var);
    }
}
