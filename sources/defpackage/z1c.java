package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class z1c implements ku5, qh9, z9d, vd {
    public final byte a;
    public final k3c b;

    public z1c(k3c k3cVar, byte b) {
        this.a = b;
        this.b = k3cVar;
    }

    @Override
    public final void e(int i, int i2) {
        k3c k3cVar = this.b;
        if (!k3cVar.G1) {
            return;
        }
        k3cVar.z0.getBackground();
        float f = 1.0f;
        if (k3cVar.D0 != null) {
            f = (k3cVar.z0.getScaleX() - 1.0f) / (k3cVar.A1 - 1.0f);
        }
        k3cVar.z0.setTranslationX(i * f);
        k3cVar.z0.setTranslationY(i2 * f);
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            boolean N2 = yd2Var.N2(f);
            k3c k3cVar = this.b;
            if (N2) {
                if (yd2Var.getMessageObject().Y3()) {
                    k3cVar.e1(3, true);
                    return;
                } else {
                    k3cVar.e1(1, true);
                    return;
                }
            }
            k3cVar.e1(2, true);
        }
    }

    @Override
    public final void u(de deVar, int i) {
        boolean z;
        byte b = this.a;
        k3c k3cVar = this.b;
        switch (b) {
            case 3:
                k3cVar.u0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                k3cVar.Q0(false);
                return;
            case 5:
                n0c n0cVar = k3cVar.w;
                if (n0cVar.j == 4294967296L) {
                    n0cVar.j = 0L;
                    n0cVar.k = 0L;
                    n0cVar.l = 0L;
                    n0cVar.m = 0L;
                    k3cVar.s1(false);
                    p0c.r1(false, false);
                }
                k3cVar.x = true;
                p0c.t1(true);
                k3cVar.e1(2, false);
                return;
            case 6:
                n0c n0cVar2 = k3cVar.w;
                if (p0c.b1() && p0c.I.j0.d != 0) {
                    j0c j0cVar = n0cVar2.y;
                    n0cVar2.j = j0cVar.d;
                    n0cVar2.k = j0cVar.e;
                    n0cVar2.l = j0cVar.f;
                    n0cVar2.m = j0cVar.g;
                    n0cVar2.n = j0cVar.h;
                    String str = j0cVar.c;
                    n0cVar2.o = str;
                    float f = j0cVar.k;
                    n0cVar2.p = f;
                    k3cVar.n1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = k3cVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) k3cVar.W0.get(i2);
                                if (tL_wallPaper.pattern && n0cVar2.o.equals(tL_wallPaper.slug)) {
                                    k3cVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        k3cVar.Y0 = null;
                    }
                    k3cVar.x = true;
                    n9d n9dVar = k3cVar.L0[1];
                    if (k3cVar.Y0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    n9dVar.a(z, true);
                    k3cVar.s1(false);
                    p0c.r1(false, false);
                }
                Drawable background = k3cVar.z0.getBackground();
                if (background instanceof cp7) {
                    cp7 cp7Var = (cp7) background;
                    cp7Var.v(100, null);
                    boolean o = p0c.I.o();
                    float f2 = k3cVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            k3cVar.z0.getImageReceiver().U(cp7Var.h);
                        }
                        h01 h01Var = k3cVar.V0;
                        if (h01Var != null) {
                            h01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        k3cVar.n1 = -f2;
                    }
                }
                h01 h01Var2 = k3cVar.V0;
                if (h01Var2 != null) {
                    h01Var2.setProgress(k3cVar.n1);
                }
                p0c.t1(true);
                k3cVar.e1(2, false);
                return;
            default:
                n0c n0cVar3 = k3cVar.w;
                if (n0cVar3.j == 4294967296L) {
                    n0cVar3.j = 0L;
                    n0cVar3.k = 0L;
                    n0cVar3.l = 0L;
                    n0cVar3.m = 0L;
                    k3cVar.s1(false);
                    p0c.r1(false, false);
                }
                k3cVar.x = true;
                p0c.t1(true);
                k3cVar.e1(2, false);
                return;
        }
    }

    @Override
    public final boolean v(View view) {
        return false;
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        k3c k3cVar = this.b;
        if (!(k3cVar.D1 instanceof kad)) {
            Drawable s = imageReceiver.s();
            if (z && s != null) {
                l2c l2cVar = k3cVar.a;
                bm.q(s);
                l2cVar.k(k3cVar.R0(s), s, Float.valueOf(k3cVar.n1));
                if (!z2 && k3cVar.H1 && k3cVar.y1 == null) {
                    k3cVar.z0.getImageReceiver().B0 = false;
                    k3cVar.o1();
                    k3cVar.z0.getImageReceiver().B0 = true;
                }
                k3cVar.Y0();
            }
        }
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void s(View view, float f, float f2) {
    }
}
