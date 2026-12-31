package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.q;
public final class vwe implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final kxe c;

    public vwe(kxe kxeVar, byte b) {
        this.a = b;
        this.c = kxeVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        kxe kxeVar = this.c;
        switch (b) {
            case 0:
                kxeVar.K0.setRotation(this.b);
                this.b -= 45;
                kxeVar.K0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(t43.g).start();
                exe[] exeVarArr = kxeVar.B0;
                exe exeVar = exeVarArr[0];
                if (exeVar != null) {
                    Drawable background = exeVar.getBackground();
                    if (background instanceof vk7) {
                        ((vk7) background).y(false);
                    } else {
                        yue yueVar = kxeVar.w;
                        if (kxeVar.b == 2) {
                            kxeVar.m1 += 45;
                            while (true) {
                                int i = kxeVar.m1;
                                if (i >= 360) {
                                    kxeVar.m1 = i - 360;
                                } else {
                                    kxeVar.n1(kxeVar.e1, 0, true);
                                }
                            }
                        } else if (yueVar != null) {
                            yueVar.n += 45;
                            while (true) {
                                int i2 = yueVar.n;
                                if (i2 >= 360) {
                                    yueVar.n = i2 - 360;
                                } else {
                                    ave.s1(false, false);
                                }
                            }
                        }
                    }
                }
                exe exeVar2 = exeVarArr[1];
                if (exeVar2 != null) {
                    Drawable background2 = exeVar2.getBackground();
                    if (background2 instanceof vk7) {
                        ((vk7) background2).y(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                oue oueVar = kxeVar.W;
                kxeVar.L0.setRotation(this.b);
                this.b -= 45;
                kxeVar.L0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(t43.g).start();
                yue yueVar2 = kxeVar.w;
                if (yueVar2.i) {
                    if (oueVar.j() != null) {
                        oueVar.j().y(false);
                        return;
                    }
                    return;
                }
                int i3 = yueVar2.h;
                int i4 = yueVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = yueVar2.c;
                    }
                    yueVar2.e = yueVar2.f;
                    yueVar2.f = yueVar2.g;
                    yueVar2.g = i3;
                    yueVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = yueVar2.c;
                    }
                    yueVar2.e = yueVar2.f;
                    yueVar2.f = yueVar2.g;
                    yueVar2.g = i4;
                }
                kxeVar.a0.e(i3, 3);
                kxeVar.a0.e(yueVar2.g, 2);
                kxeVar.a0.e(yueVar2.f, 1);
                q qVar = kxeVar.a0;
                int i5 = yueVar2.e;
                if (i5 == 0) {
                    i5 = yueVar2.c;
                }
                qVar.e(i5, 0);
                kxeVar.P0[1].b(0, yueVar2.e);
                kxeVar.P0[1].b(1, yueVar2.f);
                kxeVar.P0[1].b(2, yueVar2.g);
                kxeVar.P0[1].b(3, yueVar2.h);
                ave.s1(true, true);
                kxeVar.z0.n1();
                return;
        }
    }
}
