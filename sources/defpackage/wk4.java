package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class wk4 extends cg9 {
    public final Context c;
    public final yk4 d;

    public wk4(yk4 yk4Var, Context context) {
        this.d = yk4Var;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    @Override
    public final int b() {
        yk4 yk4Var = this.d;
        ArrayList arrayList = yk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / yk4Var.s)) + (!yk4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        yk4 yk4Var = this.d;
        if (i < ((int) Math.ceil(yk4Var.f.size() / yk4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        boolean z2;
        yk4 yk4Var = this.d;
        qk4 qk4Var = yk4Var.T;
        ArrayList arrayList = yk4Var.f;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            usa usaVar = (usa) view;
            usaVar.setItemsCount(yk4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            usaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = yk4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        ab7 ab7Var = (ab7) arrayList.get(i4);
                        usaVar.c(i3, arrayList.indexOf(ab7Var), ab7Var);
                        if (yk4Var.p0.u()) {
                            int f1 = ab7Var.f1();
                            qk4Var.a = ab7.B0(ab7Var.k);
                            qk4Var.b = f1;
                            usaVar.b(i3, yk4Var.p0.b(qk4Var), true);
                        } else {
                            usaVar.b(i3, false, true);
                        }
                    } else {
                        usaVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    usaVar.requestLayout();
                    return;
                }
            }
        } else if (i2 == 3) {
            ki3 ki3Var = (ki3) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            ki3Var.s2 = z;
            ab7 ab7Var2 = (ab7) arrayList.get(i);
            if (ki3Var.getMessage() == null || ki3Var.getMessage().f1() != ab7Var2.f1()) {
                z3 = false;
            }
            ki3Var.O = yk4Var.q0;
            ki3Var.d0(ab7.B0(ab7Var2.k), ab7Var2, ab7Var2.k.date, false, false);
            if (yk4Var.p0.u()) {
                int f12 = ab7Var2.f1();
                qk4Var.a = ab7.B0(ab7Var2.k);
                qk4Var.b = f12;
                ki3Var.c0(yk4Var.p0.b(qk4Var), z3);
                return;
            }
            ki3Var.c0(false, z3);
        } else if (i2 == 1) {
            byte b2 = yk4Var.s;
            ((qo4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / yk4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        lk4 lk4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                lk4Var = new lk4((byte) 1, context, this);
                lk4Var.setIsSingleCell(true);
                lk4Var.setViewType(2);
            } else {
                ?? ub5Var = new ub5(context, null);
                ub5Var.setBackgroundColor(cyb.v0(null, cyb.Y6, false) & (-218103809));
                lk4Var = ub5Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = dlc.t0;
            frameLayout.r = true;
            paint.setColor(cyb.v0(null, cyb.ui, false));
            frameLayout.b = new ab7[6];
            frameLayout.a = new rsa[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new rsa(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new mra(frameLayout, (byte) 1));
                frameLayout.a[i2].setOnLongClickListener(new yt(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new pd3(this, (byte) 5));
            lk4Var = frameLayout;
        }
        return d37.h(lk4Var, lk4Var, -1, -2);
    }
}
