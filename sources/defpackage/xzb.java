package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class xzb implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final w0c c;

    public xzb(w0c w0cVar, byte b) {
        this.a = b;
        this.c = w0cVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        w0c w0cVar = this.c;
        switch (b) {
            case 0:
                w0cVar.H0.setRotation(this.b);
                this.b -= 45;
                w0cVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(f73.g).start();
                m0c[] m0cVarArr = w0cVar.y0;
                m0c m0cVar = m0cVarArr[0];
                if (m0cVar != null) {
                    Drawable background = m0cVar.getBackground();
                    if (background instanceof xn7) {
                        ((xn7) background).y(false);
                    } else {
                        ayb aybVar = w0cVar.w;
                        if (w0cVar.b == 2) {
                            w0cVar.j1 += 45;
                            while (true) {
                                int i = w0cVar.j1;
                                if (i >= 360) {
                                    w0cVar.j1 = i - 360;
                                } else {
                                    w0cVar.g1(w0cVar.b1, 0, true);
                                }
                            }
                        } else if (aybVar != null) {
                            aybVar.n += 45;
                            while (true) {
                                int i2 = aybVar.n;
                                if (i2 >= 360) {
                                    aybVar.n = i2 - 360;
                                } else {
                                    cyb.r1(false, false);
                                }
                            }
                        }
                    }
                }
                m0c m0cVar2 = m0cVarArr[1];
                if (m0cVar2 != null) {
                    Drawable background2 = m0cVar2.getBackground();
                    if (background2 instanceof xn7) {
                        ((xn7) background2).y(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                qxb qxbVar = w0cVar.T;
                w0cVar.I0.setRotation(this.b);
                this.b -= 45;
                w0cVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(f73.g).start();
                ayb aybVar2 = w0cVar.w;
                if (aybVar2.i) {
                    if (qxbVar.k() != null) {
                        qxbVar.k().y(false);
                        return;
                    }
                    return;
                }
                int i3 = aybVar2.h;
                int i4 = aybVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = aybVar2.c;
                    }
                    aybVar2.e = aybVar2.f;
                    aybVar2.f = aybVar2.g;
                    aybVar2.g = i3;
                    aybVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = aybVar2.c;
                    }
                    aybVar2.e = aybVar2.f;
                    aybVar2.f = aybVar2.g;
                    aybVar2.g = i4;
                }
                w0cVar.X.e(i3, 3);
                w0cVar.X.e(aybVar2.g, 2);
                w0cVar.X.e(aybVar2.f, 1);
                p pVar = w0cVar.X;
                int i5 = aybVar2.e;
                if (i5 == 0) {
                    i5 = aybVar2.c;
                }
                pVar.e(i5, 0);
                w0cVar.M0[1].b(0, aybVar2.e);
                w0cVar.M0[1].b(1, aybVar2.f);
                w0cVar.M0[1].b(2, aybVar2.g);
                w0cVar.M0[1].b(3, aybVar2.h);
                cyb.r1(true, true);
                w0cVar.w0.m1();
                return;
        }
    }
}
