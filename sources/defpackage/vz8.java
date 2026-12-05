package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
public final class vz8 extends vj2 {
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final Context e;
    public final Paint f;
    public bf0 g;
    public final wz8 h;

    public vz8(wz8 wz8Var, Context context, yw8 yw8Var) {
        this.h = wz8Var;
        this.e = context;
        this.g = yw8Var;
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(-16777216);
    }

    @Override
    public final void a(vpc vpcVar, Object obj) {
        tz8 tz8Var = (tz8) obj;
        View view = tz8Var.b;
        if (view != null) {
            vpcVar.removeView(view);
        }
        if (tz8Var.a) {
            return;
        }
        rz8 rz8Var = tz8Var.c;
        if (rz8Var.getImageReceiver().n0 != null) {
            Drawable t = rz8Var.getImageReceiver().t();
            if (t instanceof tm) {
                ((tm) t).w(rz8Var);
            }
        }
        rz8Var.setRoundRadius(0);
        vpcVar.removeView(rz8Var);
        rz8Var.getImageReceiver().c();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int c(Object obj) {
        int indexOf = this.c.indexOf((tz8) obj);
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
    public final java.lang.Object e(defpackage.vpc r46, int r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz8.e(vpc, int):java.lang.Object");
    }

    @Override
    public final boolean f(View view, Object obj) {
        tz8 tz8Var = (tz8) obj;
        if (tz8Var.a) {
            if (view == tz8Var.b) {
                return true;
            }
            return false;
        } else if (view == tz8Var.c) {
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
                ((bf0) arrayList.get(i)).getImageReceiver().c();
            }
            i++;
        }
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        arrayList.clear();
        wz8 wz8Var = this.h;
        int size2 = wz8Var.Y0.size();
        if (wz8Var.j1) {
            size2++;
        }
        tg7 tg7Var = wz8Var.T0;
        if (tg7Var == null) {
            size = 0;
        } else {
            size = tg7Var.b.size();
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
        wz8 wz8Var = this.h;
        int size = wz8Var.Y0.size();
        if (wz8Var.j1) {
            size++;
        }
        if (size >= 2) {
            return wz8Var.getOffscreenPageLimit();
        }
        return 0;
    }
}
