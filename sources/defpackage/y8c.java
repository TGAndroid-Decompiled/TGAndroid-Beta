package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.q;
public final class y8c implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final y9c c;

    public y8c(y9c y9cVar, byte b) {
        this.a = b;
        this.c = y9cVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        y9c y9cVar = this.c;
        switch (b) {
            case 0:
                y9cVar.K0.setRotation(this.b);
                this.b -= 45;
                y9cVar.K0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(k93.g).start();
                o9c[] o9cVarArr = y9cVar.B0;
                o9c o9cVar = o9cVarArr[0];
                if (o9cVar != null) {
                    Drawable background = o9cVar.getBackground();
                    if (background instanceof pu7) {
                        ((pu7) background).y(false);
                    } else {
                        b7c b7cVar = y9cVar.w;
                        if (y9cVar.b == 2) {
                            y9cVar.m1 += 45;
                            while (true) {
                                int i = y9cVar.m1;
                                if (i >= 360) {
                                    y9cVar.m1 = i - 360;
                                } else {
                                    y9cVar.n1(y9cVar.e1, 0, true);
                                }
                            }
                        } else if (b7cVar != null) {
                            b7cVar.n += 45;
                            while (true) {
                                int i2 = b7cVar.n;
                                if (i2 >= 360) {
                                    b7cVar.n = i2 - 360;
                                } else {
                                    d7c.s1(false, false);
                                }
                            }
                        }
                    }
                }
                o9c o9cVar2 = o9cVarArr[1];
                if (o9cVar2 != null) {
                    Drawable background2 = o9cVar2.getBackground();
                    if (background2 instanceof pu7) {
                        ((pu7) background2).y(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                r6c r6cVar = y9cVar.W;
                y9cVar.L0.setRotation(this.b);
                this.b -= 45;
                y9cVar.L0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(k93.g).start();
                b7c b7cVar2 = y9cVar.w;
                if (b7cVar2.i) {
                    if (r6cVar.j() != null) {
                        r6cVar.j().y(false);
                        return;
                    }
                    return;
                }
                int i3 = b7cVar2.h;
                int i4 = b7cVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = b7cVar2.c;
                    }
                    b7cVar2.e = b7cVar2.f;
                    b7cVar2.f = b7cVar2.g;
                    b7cVar2.g = i3;
                    b7cVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = b7cVar2.c;
                    }
                    b7cVar2.e = b7cVar2.f;
                    b7cVar2.f = b7cVar2.g;
                    b7cVar2.g = i4;
                }
                y9cVar.a0.e(i3, 3);
                y9cVar.a0.e(b7cVar2.g, 2);
                y9cVar.a0.e(b7cVar2.f, 1);
                q qVar = y9cVar.a0;
                int i5 = b7cVar2.e;
                if (i5 == 0) {
                    i5 = b7cVar2.c;
                }
                qVar.e(i5, 0);
                y9cVar.P0[1].b(0, b7cVar2.e);
                y9cVar.P0[1].b(1, b7cVar2.f);
                y9cVar.P0[1].b(2, b7cVar2.g);
                y9cVar.P0[1].b(3, b7cVar2.h);
                d7c.s1(true, true);
                y9cVar.z0.n1();
                return;
        }
    }
}
