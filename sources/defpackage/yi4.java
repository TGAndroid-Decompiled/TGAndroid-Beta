package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class yi4 extends sb9 {
    public final Context c;
    public final aj4 d;

    public yi4(aj4 aj4Var, Context context) {
        this.d = aj4Var;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override
    public final int b() {
        aj4 aj4Var = this.d;
        ArrayList arrayList = aj4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / aj4Var.s)) + (!aj4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        aj4 aj4Var = this.d;
        if (i < ((int) Math.ceil(aj4Var.f.size() / aj4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        boolean z2;
        aj4 aj4Var = this.d;
        si4 si4Var = aj4Var.T;
        ArrayList arrayList = aj4Var.f;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            joa joaVar = (joa) view;
            joaVar.setItemsCount(aj4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            joaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = aj4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        a87 a87Var = (a87) arrayList.get(i4);
                        joaVar.c(i3, arrayList.indexOf(a87Var), a87Var);
                        if (aj4Var.p0.j0()) {
                            int e1 = a87Var.e1();
                            si4Var.a = a87.B0(a87Var.k);
                            si4Var.b = e1;
                            joaVar.b(i3, aj4Var.p0.f(si4Var), true);
                        } else {
                            joaVar.b(i3, false, true);
                        }
                    } else {
                        joaVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    joaVar.requestLayout();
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
            a87 a87Var2 = (a87) arrayList.get(i);
            if (tg3Var.getMessage() == null || tg3Var.getMessage().e1() != a87Var2.e1()) {
                z3 = false;
            }
            tg3Var.P = aj4Var.q0;
            tg3Var.e0(a87.B0(a87Var2.k), a87Var2, a87Var2.k.date, false, false);
            if (aj4Var.p0.j0()) {
                int e12 = a87Var2.e1();
                si4Var.a = a87.B0(a87Var2.k);
                si4Var.b = e12;
                tg3Var.d0(aj4Var.p0.f(si4Var), z3);
                return;
            }
            tg3Var.d0(false, z3);
        } else if (i2 == 1) {
            byte b2 = aj4Var.s;
            ((sm4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / aj4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        ni4 ni4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                ni4Var = new ni4((byte) 1, context, this);
                ni4Var.setIsSingleCell(true);
                ni4Var.setViewType(2);
            } else {
                ?? n85Var = new n85(context, null);
                n85Var.setBackgroundColor(ctb.w0(null, ctb.e7, false) & (-218103809));
                ni4Var = n85Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = bgc.t0;
            frameLayout.r = true;
            paint.setColor(ctb.w0(null, ctb.Ci, false));
            frameLayout.b = new a87[6];
            frameLayout.a = new foa[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new foa(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new gs8(frameLayout, (byte) 27));
                frameLayout.a[i2].setOnLongClickListener(new xs(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new fo3(this, (byte) 3));
            ni4Var = frameLayout;
        }
        return sw6.h(ni4Var, ni4Var, -1, -2);
    }
}
