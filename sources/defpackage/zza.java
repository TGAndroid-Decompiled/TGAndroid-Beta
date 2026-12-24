package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zza implements fda {
    public final a2b a;

    public zza(a2b a2bVar) {
        this.a = a2bVar;
    }

    @Override
    public final boolean Y0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        a2b a2bVar = this.a;
        e eVar = a2bVar.k1;
        if (eVar != null) {
            boolean p0 = a2bVar.p0();
            if (a2b.Z(i, p0) != null) {
                if (p0) {
                    if (hh2.w(5, eVar.getMessagesController().N0(Long.valueOf(a2bVar.W0.id)))) {
                        profileTab = a2bVar.W0.main_tab;
                        if (profileTab != null || (i != a2b.a0(profileTab) && a2bVar.I1 != i)) {
                            g76 K = g76.K(eVar, view);
                            K.Z(l8c.Z(cn.M(24.0f), l8c.u0(l8c.X5, a2bVar.u1)));
                            K.b(2131232813, xo6.M0(2131746183, null), new be4(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (a2bVar.c1 == eVar.getUserConfig().e() && (userFull = a2bVar.X0) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    g76 K2 = g76.K(eVar, view);
                    K2.Z(l8c.Z(cn.M(24.0f), l8c.u0(l8c.X5, a2bVar.u1)));
                    K2.b(2131232813, xo6.M0(2131746183, null), new be4(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void a(float f) {
        w0b w0bVar;
        int i;
        int i2;
        w0b w0bVar2;
        a2b a2bVar = this.a;
        t7 t7Var = a2bVar.e0;
        w0b[] w0bVarArr = a2bVar.b0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || w0bVarArr[1].getVisibility() == 0) {
            if (a2bVar.a1) {
                w0bVarArr[0].setTranslationX((-f) * w0bVar2.getMeasuredWidth());
                w0bVarArr[1].setTranslationX(w0bVarArr[0].getMeasuredWidth() - (w0bVarArr[0].getMeasuredWidth() * f));
            } else {
                w0bVarArr[0].setTranslationX(w0bVar.getMeasuredWidth() * f);
                w0bVarArr[1].setTranslationX((w0bVarArr[0].getMeasuredWidth() * f) - w0bVarArr[0].getMeasuredWidth());
            }
            a2bVar.Z0(a2bVar.getTabProgress());
            float V = a2bVar.V(f);
            a2bVar.g0 = V;
            ImageView imageView = a2bVar.i0;
            int i4 = 4;
            if (V != 0.0f && a2bVar.q() && !a2bVar.n0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (t7Var != null && !a2bVar.q()) {
                if (a2bVar.y0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                a2bVar.setSearchItemVisibility(i2);
                a2bVar.f0 = 0.0f;
            } else {
                a2bVar.f0 = a2bVar.W(f);
                a2bVar.Q1();
            }
            a2bVar.L1(false);
            if (i3 == 0) {
                w0b w0bVar3 = w0bVarArr[0];
                w0bVarArr[0] = w0bVarArr[1];
                w0bVarArr[1] = w0bVar3;
                w0bVar3.setVisibility(8);
                if (t7Var != null && a2bVar.o0 == 2) {
                    if (a2bVar.y0()) {
                        i4 = 8;
                    }
                    a2bVar.setSearchItemVisibility(i4);
                }
                a2bVar.o0 = (byte) 0;
                a2bVar.v1();
            }
        }
    }

    @Override
    public final void d(int i, boolean z) {
        a2b a2bVar = this.a;
        a2bVar.R0 = true;
        w0b[] w0bVarArr = a2bVar.b0;
        if (w0bVarArr[0].y == i) {
            return;
        }
        gza gzaVar = a2bVar.P;
        if (gzaVar != null && i == 8) {
            gzaVar.b.h(1.0f, 0);
        }
        w0b w0bVar = w0bVarArr[1];
        w0bVar.y = i;
        w0bVar.setVisibility(0);
        a2bVar.j0();
        a2bVar.D1(true);
        a2bVar.a1 = z;
        a2bVar.Y0();
        a2bVar.m(!a2bVar.v0(i));
        a2bVar.L1(true);
    }

    @Override
    public final void e() {
        int a;
        int K0;
        a2b a2bVar = this.a;
        a2bVar.R0 = true;
        a2bVar.w();
        w0b[] w0bVarArr = a2bVar.b0;
        int i = w0bVarArr[0].y;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            a = cn.M(58.0f);
                        } else {
                            a = cn.M(60.0f);
                        }
                    }
                } else {
                    a = cn.M(100.0f);
                }
            }
            a = cn.M(56.0f);
        } else {
            a = e2b.a(1);
        }
        w0b w0bVar = w0bVarArr[0];
        int i2 = w0bVar.y;
        iza izaVar = w0bVar.s;
        if (i2 == 0) {
            K0 = (izaVar.K0() / a2bVar.f1[0]) * a;
        } else {
            K0 = izaVar.K0() * a;
        }
        if (K0 >= w0bVarArr[0].h.getMeasuredHeight() * 1.2f) {
            r97 r97Var = w0bVarArr[0].x;
            r97Var.b = 1;
            r97Var.d(0, 0, false, false);
            return;
        }
        w0bVarArr[0].h.E0(0);
    }
}
