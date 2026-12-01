package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class vx8 extends ij2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public ne0 g;
    public final wx8 h;

    public vx8(wx8 wx8Var, Context context, av8 av8Var) {
        this.h = wx8Var;
        this.e = context;
        this.g = av8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(hnc hncVar, Object obj) {
        tx8 tx8Var = (tx8) obj;
        View view = tx8Var.b;
        if (view != null) {
            hncVar.removeView(view);
        }
        if (tx8Var.a) {
            return;
        }
        rx8 rx8Var = tx8Var.c;
        if (rx8Var.getImageReceiver().n0 != null) {
            Drawable t = rx8Var.getImageReceiver().t();
            if (t instanceof km) {
                ((km) t).w(rx8Var);
            }
        }
        rx8Var.setRoundRadius(0);
        hncVar.removeView(rx8Var);
        rx8Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((tx8) obj);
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
    public final java.lang.Object e(defpackage.hnc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vx8.e(hnc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        tx8 tx8Var = (tx8) obj;
        if (tx8Var.a) {
            if (view == tx8Var.b) {
                return true;
            }
            return false;
        } else if (view == tx8Var.c) {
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
        wx8 wx8Var = this.h;
        int size2 = wx8Var.Y0.size();
        if (wx8Var.j1) {
            size2++;
        }
        of7 of7Var = wx8Var.T0;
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
        wx8 wx8Var = this.h;
        int size = wx8Var.Y0.size();
        if (wx8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return wx8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
