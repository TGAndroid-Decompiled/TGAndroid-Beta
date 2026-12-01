package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class xi4 extends tb9 {
    public final Context c;
    public final zi4 d;

    public xi4(zi4 zi4Var, Context context) {
        this.d = zi4Var;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override
    public final int b() {
        zi4 zi4Var = this.d;
        ArrayList arrayList = zi4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / zi4Var.s)) + (!zi4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        zi4 zi4Var = this.d;
        if (i < ((int) Math.ceil(zi4Var.f.size() / zi4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        boolean z2;
        zi4 zi4Var = this.d;
        ri4 ri4Var = zi4Var.T;
        ArrayList arrayList = zi4Var.f;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            koa koaVar = (koa) view;
            koaVar.setItemsCount(zi4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            koaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = zi4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        z77 z77Var = (z77) arrayList.get(i4);
                        koaVar.c(i3, arrayList.indexOf(z77Var), z77Var);
                        if (zi4Var.p0.j0()) {
                            int e1 = z77Var.e1();
                            ri4Var.a = z77.B0(z77Var.k);
                            ri4Var.b = e1;
                            koaVar.b(i3, zi4Var.p0.f(ri4Var), true);
                        } else {
                            koaVar.b(i3, false, true);
                        }
                    } else {
                        koaVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    koaVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            tg3 tg3Var = (tg3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            tg3Var.t2 = z;
            z77 z77Var2 = (z77) arrayList.get(i);
            if (tg3Var.getMessage() == null || tg3Var.getMessage().e1() != z77Var2.e1()) {
                z3 = false;
            }
            tg3Var.P = zi4Var.q0;
            tg3Var.e0(z77.B0(z77Var2.k), z77Var2, z77Var2.k.date, false, false);
            if (zi4Var.p0.j0()) {
                int e12 = z77Var2.e1();
                ri4Var.a = z77.B0(z77Var2.k);
                ri4Var.b = e12;
                tg3Var.d0(zi4Var.p0.f(ri4Var), z3);
                return;
            }
            tg3Var.d0(false, z3);
        } else if (i2 == 1) {
            byte b2 = zi4Var.s;
            ((rm4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / zi4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        mi4 mi4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                mi4Var = new mi4((byte) 1, context, this);
                mi4Var.setIsSingleCell(true);
                mi4Var.setViewType(2);
            } else {
                ?? m85Var = new m85(context, null);
                m85Var.setBackgroundColor(etb.w0(null, etb.e7, false) & (-218103809));
                mi4Var = m85Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = dgc.t0;
            frameLayout.r = true;
            paint.setColor(etb.w0(null, etb.Ci, false));
            frameLayout.b = new z77[6];
            frameLayout.a = new goa[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new goa(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new is8(frameLayout, (byte) 27));
                frameLayout.a[i2].setOnLongClickListener(new xs(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new eo3(this, (byte) 3));
            mi4Var = frameLayout;
        }
        return rw6.h(mi4Var, mi4Var, -1, -2);
    }
}
