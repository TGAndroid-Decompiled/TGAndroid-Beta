package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ysd implements tz5, do9, w2f, ve {
    public final byte a;
    public final jud b;

    public ysd(jud judVar, byte b) {
        this.a = b;
        this.b = judVar;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        if (view instanceof wf2) {
            wf2 wf2Var = (wf2) view;
            boolean O2 = wf2Var.O2(f);
            jud judVar = this.b;
            if (O2) {
                if (wf2Var.getMessageObject().a4()) {
                    judVar.l1(3, true);
                    return;
                } else {
                    judVar.l1(1, true);
                    return;
                }
            }
            judVar.l1(2, true);
        }
    }

    @Override
    public final void k(int i, int i2) {
        jud judVar = this.b;
        if (!judVar.J1) {
            return;
        }
        judVar.C0.getBackground();
        float f = 1.0f;
        if (judVar.G0 != null) {
            f = (judVar.C0.getScaleX() - 1.0f) / (judVar.D1 - 1.0f);
        }
        judVar.C0.setTranslationX(i * f);
        judVar.C0.setTranslationY(i2 * f);
    }

    @Override
    public final void o(df dfVar, int i) {
        boolean z;
        byte b = this.a;
        jud judVar = this.b;
        switch (b) {
            case 3:
                judVar.x0.getActionBarMenuOnItemClick().b(4);
                return;
            case 4:
                judVar.X0(false);
                return;
            case 5:
                mrd mrdVar = judVar.w;
                if (mrdVar.j == 4294967296L) {
                    mrdVar.j = 0L;
                    mrdVar.k = 0L;
                    mrdVar.l = 0L;
                    mrdVar.m = 0L;
                    judVar.z1(false);
                    ord.s1(false, false);
                }
                judVar.x = true;
                ord.u1(true);
                judVar.l1(2, false);
                return;
            case 6:
                mrd mrdVar2 = judVar.w;
                if (ord.c1() && ord.I.m0.d != 0) {
                    jrd jrdVar = mrdVar2.y;
                    mrdVar2.j = jrdVar.d;
                    mrdVar2.k = jrdVar.e;
                    mrdVar2.l = jrdVar.f;
                    mrdVar2.m = jrdVar.g;
                    mrdVar2.n = jrdVar.h;
                    String str = jrdVar.c;
                    mrdVar2.o = str;
                    float f = jrdVar.k;
                    mrdVar2.p = f;
                    judVar.q1 = f;
                    if (str != null && !"c".equals(str)) {
                        int size = judVar.Z0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) judVar.Z0.get(i2);
                                if (tL_wallPaper.pattern && mrdVar2.o.equals(tL_wallPaper.slug)) {
                                    judVar.b1 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    } else {
                        judVar.b1 = null;
                    }
                    judVar.x = true;
                    k2f k2fVar = judVar.O0[1];
                    if (judVar.b1 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    k2fVar.a(z, true);
                    judVar.z1(false);
                    ord.s1(false, false);
                }
                Drawable background = judVar.C0.getBackground();
                if (background instanceof zu7) {
                    zu7 zu7Var = (zu7) background;
                    zu7Var.v(100, null);
                    boolean o = ord.I.o();
                    float f2 = judVar.q1;
                    if (o) {
                        if (f2 < 0.0f) {
                            judVar.C0.getImageReceiver().V(zu7Var.h);
                        }
                        u11 u11Var = judVar.Y0;
                        if (u11Var != null) {
                            u11Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        judVar.q1 = -f2;
                    }
                }
                u11 u11Var2 = judVar.Y0;
                if (u11Var2 != null) {
                    u11Var2.setProgress(judVar.q1);
                }
                ord.u1(true);
                judVar.l1(2, false);
                return;
            default:
                mrd mrdVar3 = judVar.w;
                if (mrdVar3.j == 4294967296L) {
                    mrdVar3.j = 0L;
                    mrdVar3.k = 0L;
                    mrdVar3.l = 0L;
                    mrdVar3.m = 0L;
                    judVar.z1(false);
                    ord.s1(false, false);
                }
                judVar.x = true;
                ord.u1(true);
                judVar.l1(2, false);
                return;
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        jud judVar = this.b;
        if (!(judVar.G1 instanceof g3f)) {
            Drawable s = imageReceiver.s();
            if (z && s != null) {
                ktd ktdVar = judVar.a;
                an.q(s);
                ktdVar.k(judVar.Y0(s), s, Float.valueOf(judVar.q1));
                if (!z2 && judVar.K1 && judVar.B1 == null) {
                    judVar.C0.getImageReceiver().E0 = false;
                    judVar.v1();
                    judVar.C0.getImageReceiver().E0 = true;
                }
                judVar.f1();
            }
        }
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
