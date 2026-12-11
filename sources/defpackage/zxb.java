package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class zxb implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final zyb c;

    public zxb(zyb zybVar, byte b) {
        this.a = b;
        this.c = zybVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zyb zybVar = this.c;
        switch (b) {
            case 0:
                zybVar.H0.setRotation(this.b);
                this.b -= 45;
                zybVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(r63.g).start();
                pyb[] pybVarArr = zybVar.y0;
                pyb pybVar = pybVarArr[0];
                if (pybVar != null) {
                    Drawable background = pybVar.getBackground();
                    if (background instanceof xm7) {
                        ((xm7) background).x(false);
                    } else {
                        hwb hwbVar = zybVar.w;
                        if (zybVar.b == 2) {
                            zybVar.j1 += 45;
                            while (true) {
                                int i = zybVar.j1;
                                if (i >= 360) {
                                    zybVar.j1 = i - 360;
                                } else {
                                    zybVar.g1(zybVar.b1, 0, true);
                                }
                            }
                        } else if (hwbVar != null) {
                            hwbVar.n += 45;
                            while (true) {
                                int i2 = hwbVar.n;
                                if (i2 >= 360) {
                                    hwbVar.n = i2 - 360;
                                } else {
                                    jwb.t1(false, false);
                                }
                            }
                        }
                    }
                }
                pyb pybVar2 = pybVarArr[1];
                if (pybVar2 != null) {
                    Drawable background2 = pybVar2.getBackground();
                    if (background2 instanceof xm7) {
                        ((xm7) background2).x(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                wvb wvbVar = zybVar.T;
                zybVar.I0.setRotation(this.b);
                this.b -= 45;
                zybVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(r63.g).start();
                hwb hwbVar2 = zybVar.w;
                if (hwbVar2.i) {
                    if (wvbVar.j() != null) {
                        wvbVar.j().x(false);
                        return;
                    }
                    return;
                }
                int i3 = hwbVar2.h;
                int i4 = hwbVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = hwbVar2.c;
                    }
                    hwbVar2.e = hwbVar2.f;
                    hwbVar2.f = hwbVar2.g;
                    hwbVar2.g = i3;
                    hwbVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = hwbVar2.c;
                    }
                    hwbVar2.e = hwbVar2.f;
                    hwbVar2.f = hwbVar2.g;
                    hwbVar2.g = i4;
                }
                zybVar.X.e(i3, 3);
                zybVar.X.e(hwbVar2.g, 2);
                zybVar.X.e(hwbVar2.f, 1);
                p pVar = zybVar.X;
                int i5 = hwbVar2.e;
                if (i5 == 0) {
                    i5 = hwbVar2.c;
                }
                pVar.e(i5, 0);
                zybVar.M0[1].b(0, hwbVar2.e);
                zybVar.M0[1].b(1, hwbVar2.f);
                zybVar.M0[1].b(2, hwbVar2.g);
                zybVar.M0[1].b(3, hwbVar2.h);
                jwb.t1(true, true);
                zybVar.w0.m1();
                return;
        }
    }
}
