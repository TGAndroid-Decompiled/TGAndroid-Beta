package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class xk4 extends fg9 {
    public final Context c;
    public final zk4 d;

    public xk4(zk4 zk4Var, Context context) {
        this.d = zk4Var;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override
    public final int b() {
        zk4 zk4Var = this.d;
        ArrayList arrayList = zk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return ((int) Math.ceil(arrayList.size() / zk4Var.s)) + (!zk4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        zk4 zk4Var = this.d;
        if (i < ((int) Math.ceil(zk4Var.f.size() / zk4Var.s))) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        boolean z2;
        zk4 zk4Var = this.d;
        rk4 rk4Var = zk4Var.T;
        ArrayList arrayList = zk4Var.f;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        boolean z3 = true;
        if (i2 == 0) {
            xsa xsaVar = (xsa) view;
            xsaVar.setItemsCount(zk4Var.s);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            xsaVar.setIsFirst(z2);
            int i3 = 0;
            while (true) {
                byte b = zk4Var.s;
                if (i3 < b) {
                    int i4 = (b * i) + i3;
                    if (i4 < arrayList.size()) {
                        db7 db7Var = (db7) arrayList.get(i4);
                        xsaVar.c(i3, arrayList.indexOf(db7Var), db7Var);
                        if (zk4Var.p0.u()) {
                            int f1 = db7Var.f1();
                            rk4Var.a = db7.B0(db7Var.k);
                            rk4Var.b = f1;
                            xsaVar.b(i3, zk4Var.p0.b(rk4Var), true);
                        } else {
                            xsaVar.b(i3, false, true);
                        }
                    } else {
                        xsaVar.c(i3, i4, null);
                    }
                    i3++;
                } else {
                    xsaVar.requestLayout();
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
            db7 db7Var2 = (db7) arrayList.get(i);
            if (ki3Var.getMessage() == null || ki3Var.getMessage().f1() != db7Var2.f1()) {
                z3 = false;
            }
            ki3Var.O = zk4Var.q0;
            ki3Var.d0(db7.B0(db7Var2.k), db7Var2, db7Var2.k.date, false, false);
            if (zk4Var.p0.u()) {
                int f12 = db7Var2.f1();
                rk4Var.a = db7.B0(db7Var2.k);
                rk4Var.b = f12;
                ki3Var.c0(zk4Var.p0.b(rk4Var), z3);
                return;
            }
            ki3Var.c0(false, z3);
        } else if (i2 == 1) {
            byte b2 = zk4Var.s;
            ((ro4) view).w = b2 - ((((int) Math.ceil(arrayList.size() / zk4Var.s)) * b2) - arrayList.size());
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        mk4 mk4Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 2) {
                mk4Var = new mk4((byte) 1, context, this);
                mk4Var.setIsSingleCell(true);
                mk4Var.setViewType(2);
            } else {
                ?? yb5Var = new yb5(context, null);
                yb5Var.setBackgroundColor(gyb.v0(null, gyb.Y6, false) & (-218103809));
                mk4Var = yb5Var;
            }
        } else {
            ?? frameLayout = new FrameLayout(context);
            Paint paint = new Paint();
            frameLayout.n = paint;
            frameLayout.s = ilc.t0;
            frameLayout.r = true;
            paint.setColor(gyb.v0(null, gyb.ui, false));
            frameLayout.b = new db7[6];
            frameLayout.a = new usa[6];
            frameLayout.c = new int[6];
            for (int i2 = 0; i2 < 6; i2++) {
                frameLayout.a[i2] = new usa(frameLayout, context);
                frameLayout.addView(frameLayout.a[i2]);
                frameLayout.a[i2].setVisibility(4);
                frameLayout.a[i2].setTag(Integer.valueOf(i2));
                frameLayout.a[i2].setOnClickListener(new pra(frameLayout, (byte) 1));
                frameLayout.a[i2].setOnLongClickListener(new yt(frameLayout, (byte) 17));
            }
            frameLayout.setDelegate(new pd3(this, (byte) 5));
            mk4Var = frameLayout;
        }
        return g37.h(mk4Var, mk4Var, -1, -2);
    }
}
