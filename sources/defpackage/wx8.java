package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class wx8 extends ij2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public ne0 g;
    public final xx8 h;

    public wx8(xx8 xx8Var, Context context, bv8 bv8Var) {
        this.h = xx8Var;
        this.e = context;
        this.g = bv8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(lnc lncVar, Object obj) {
        ux8 ux8Var = (ux8) obj;
        View view = ux8Var.b;
        if (view != null) {
            lncVar.removeView(view);
        }
        if (ux8Var.a) {
            return;
        }
        sx8 sx8Var = ux8Var.c;
        if (sx8Var.getImageReceiver().n0 != null) {
            Drawable t = sx8Var.getImageReceiver().t();
            if (t instanceof km) {
                ((km) t).w(sx8Var);
            }
        }
        sx8Var.setRoundRadius(0);
        lncVar.removeView(sx8Var);
        sx8Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((ux8) obj);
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
    public final java.lang.Object e(defpackage.lnc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx8.e(lnc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        ux8 ux8Var = (ux8) obj;
        if (ux8Var.a) {
            if (view == ux8Var.b) {
                return true;
            }
            return false;
        } else if (view == ux8Var.c) {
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
                ((ne0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        xx8 xx8Var = this.h;
        int size2 = xx8Var.Y0.size();
        if (xx8Var.j1) {
            size2++;
        }
        of7 of7Var = xx8Var.T0;
        if (of7Var == null) {
            size = 0;
        } else {
            size = of7Var.b.size();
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
        xx8 xx8Var = this.h;
        int size = xx8Var.Y0.size();
        if (xx8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return xx8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
