package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class x39 extends qk2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public mf0 g;
    public final y39 h;

    public x39(y39 y39Var, Context context, z09 z09Var) {
        this.h = y39Var;
        this.e = context;
        this.g = z09Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(yvc yvcVar, Object obj) {
        v39 v39Var = (v39) obj;
        View view = v39Var.b;
        if (view != null) {
            yvcVar.removeView(view);
        }
        if (v39Var.a) {
            return;
        }
        t39 t39Var = v39Var.c;
        if (t39Var.getImageReceiver().n0 != null) {
            Drawable s = t39Var.getImageReceiver().s();
            if (s instanceof fn) {
                ((fn) s).w(t39Var);
            }
        }
        t39Var.setRoundRadius(0);
        yvcVar.removeView(t39Var);
        t39Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((v39) obj);
        if (indexOf == -1) {
            return -2;
        }
        return indexOf;
    }

    @Override
    public final CharSequence d(int i) {
        return (k(i) + 1) + "/" + this.h.getRealCount();
    }

    @Override
    public final java.lang.Object e(defpackage.yvc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x39.e(yvc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        v39 v39Var = (v39) obj;
        if (v39Var.a) {
            if (view == v39Var.b) {
                return true;
            }
            return false;
        } else if (view == v39Var.c) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void g() {
        ArrayList arrayList;
        int size;
        int i = 0;
        while (true) {
            arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((mf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        y39 y39Var = this.h;
        int size2 = y39Var.Y0.size();
        if (y39Var.j1) {
            size2++;
        }
        yj7 yj7Var = y39Var.T0;
        if (yj7Var == null) {
            size = 0;
        } else {
            size = yj7Var.b.size();
        }
        int max = Math.max(size, size2) + (j() << 1);
        for (int i2 = 0; i2 < max; i2++) {
            arrayList2.add(new Object());
            arrayList.add(null);
        }
        super.g();
    }

    @Override
    public final int j() {
        y39 y39Var = this.h;
        int size = y39Var.Y0.size();
        if (y39Var.j1) {
            size++;
        }
        if (size >= 2) {
            return y39Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
