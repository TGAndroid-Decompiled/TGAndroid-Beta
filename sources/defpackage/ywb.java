package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ywb implements xr5, rd9, a4d, td {
    public final byte a;
    public final jyb b;

    public ywb(jyb jybVar, byte b) {
        this.a = b;
        this.b = jybVar;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        if (view instanceof qd2) {
            qd2 qd2Var = (qd2) view;
            boolean C2 = qd2Var.C2(f);
            jyb jybVar = this.b;
            if (C2) {
                if (qd2Var.getMessageObject().P3()) {
                    jybVar.d1(3, true);
                    return;
                } else {
                    jybVar.d1(1, true);
                    return;
                }
            }
            jybVar.d1(2, true);
        }
    }

    @Override
    public final void h(int i, int i2) {
        jyb jybVar = this.b;
        if (!jybVar.G1) {
            return;
        }
        jybVar.z0.getBackground();
        float f = 1.0f;
        if (jybVar.D0 != null) {
            f = (jybVar.z0.getScaleX() - 1.0f) / (jybVar.A1 - 1.0f);
        }
        jybVar.z0.setTranslationX(i * f);
        jybVar.z0.setTranslationY(i2 * f);
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void r(wd wdVar, int i) {
        boolean z;
        byte b = this.a;
        jyb jybVar = this.b;
        switch (b) {
            case 3:
                jybVar.u0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                jybVar.P0(false);
                return;
            case 5:
                qvb qvbVar = jybVar.w;
                if (qvbVar.j == 4294967296L) {
                    qvbVar.j = 0L;
                    qvbVar.k = 0L;
                    qvbVar.l = 0L;
                    qvbVar.m = 0L;
                    jybVar.r1(false);
                    svb.t1(false, false);
                }
                jybVar.x = true;
                svb.v1(true);
                jybVar.d1(2, false);
                return;
            case 6:
                qvb qvbVar2 = jybVar.w;
                if (svb.c1() && svb.I.j0.d != 0) {
                    mvb mvbVar = qvbVar2.y;
                    qvbVar2.j = mvbVar.d;
                    qvbVar2.k = mvbVar.e;
                    qvbVar2.l = mvbVar.f;
                    qvbVar2.m = mvbVar.g;
                    qvbVar2.n = mvbVar.h;
                    String str = mvbVar.c;
                    qvbVar2.o = str;
                    float f = mvbVar.k;
                    qvbVar2.p = f;
                    jybVar.n1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = jybVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) jybVar.W0.get(i2);
                                if (tL_wallPaper.pattern && qvbVar2.o.equals(tL_wallPaper.slug)) {
                                    jybVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        jybVar.Y0 = null;
                    }
                    jybVar.x = true;
                    o3d o3dVar = jybVar.L0[1];
                    if (jybVar.Y0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    o3dVar.a(z, true);
                    jybVar.r1(false);
                    svb.t1(false, false);
                }
                Drawable background = jybVar.z0.getBackground();
                if (background instanceof em7) {
                    em7 em7Var = (em7) background;
                    em7Var.u(100, null);
                    boolean o = svb.I.o();
                    float f2 = jybVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            jybVar.z0.getImageReceiver().W(em7Var.h);
                        }
                        f01 f01Var = jybVar.V0;
                        if (f01Var != null) {
                            f01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        jybVar.n1 = -f2;
                    }
                }
                f01 f01Var2 = jybVar.V0;
                if (f01Var2 != null) {
                    f01Var2.setProgress(jybVar.n1);
                }
                svb.v1(true);
                jybVar.d1(2, false);
                return;
            default:
                qvb qvbVar3 = jybVar.w;
                if (qvbVar3.j == 4294967296L) {
                    qvbVar3.j = 0L;
                    qvbVar3.k = 0L;
                    qvbVar3.l = 0L;
                    qvbVar3.m = 0L;
                    jybVar.r1(false);
                    svb.t1(false, false);
                }
                jybVar.x = true;
                svb.v1(true);
                jybVar.d1(2, false);
                return;
        }
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        jyb jybVar = this.b;
        if (!(jybVar.D1 instanceof k4d)) {
            Drawable t = imageReceiver.t();
            if (z && t != null) {
                kxb kxbVar = jybVar.a;
                ul.q(t);
                kxbVar.a(jybVar.Q0(t), t, Float.valueOf(jybVar.n1));
                if (!z2 && jybVar.H1 && jybVar.y1 == null) {
                    jybVar.z0.getImageReceiver().B0 = false;
                    jybVar.n1();
                    jybVar.z0.getImageReceiver().B0 = true;
                }
                jybVar.X0();
            }
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
