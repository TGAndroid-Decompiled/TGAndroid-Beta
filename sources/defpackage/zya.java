package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zya implements fca {
    public final a1b a;

    public zya(a1b a1bVar) {
        this.a = a1bVar;
    }

    @Override
    public final boolean X0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        a1b a1bVar = this.a;
        e eVar = a1bVar.k1;
        if (eVar != null) {
            boolean p0 = a1bVar.p0();
            if (a1b.Z(i, p0) != null) {
                if (p0) {
                    if (fh2.w(5, eVar.getMessagesController().O0(Long.valueOf(a1bVar.W0.id)))) {
                        profileTab = a1bVar.W0.main_tab;
                        if (profileTab != null || (i != a1b.a0(profileTab) && a1bVar.I1 != i)) {
                            d76 K = d76.K(eVar, view);
                            K.Z(d7c.Z(cn.M(24.0f), d7c.u0(d7c.X5, a1bVar.u1)));
                            K.b(2131232813, uo6.M0(2131746186, null), new zd4(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (a1bVar.c1 == eVar.getUserConfig().e() && (userFull = a1bVar.X0) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    d76 K2 = d76.K(eVar, view);
                    K2.Z(d7c.Z(cn.M(24.0f), d7c.u0(d7c.X5, a1bVar.u1)));
                    K2.b(2131232813, uo6.M0(2131746186, null), new zd4(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void a(float f) {
        wza wzaVar;
        int i;
        int i2;
        wza wzaVar2;
        a1b a1bVar = this.a;
        t7 t7Var = a1bVar.e0;
        wza[] wzaVarArr = a1bVar.b0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || wzaVarArr[1].getVisibility() == 0) {
            if (a1bVar.a1) {
                wzaVarArr[0].setTranslationX((-f) * wzaVar2.getMeasuredWidth());
                wzaVarArr[1].setTranslationX(wzaVarArr[0].getMeasuredWidth() - (wzaVarArr[0].getMeasuredWidth() * f));
            } else {
                wzaVarArr[0].setTranslationX(wzaVar.getMeasuredWidth() * f);
                wzaVarArr[1].setTranslationX((wzaVarArr[0].getMeasuredWidth() * f) - wzaVarArr[0].getMeasuredWidth());
            }
            a1bVar.Z0(a1bVar.getTabProgress());
            float V = a1bVar.V(f);
            a1bVar.g0 = V;
            ImageView imageView = a1bVar.i0;
            int i4 = 4;
            if (V != 0.0f && a1bVar.q() && !a1bVar.n0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (t7Var != null && !a1bVar.q()) {
                if (a1bVar.y0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                a1bVar.setSearchItemVisibility(i2);
                a1bVar.f0 = 0.0f;
            } else {
                a1bVar.f0 = a1bVar.W(f);
                a1bVar.Q1();
            }
            a1bVar.L1(false);
            if (i3 == 0) {
                wza wzaVar3 = wzaVarArr[0];
                wzaVarArr[0] = wzaVarArr[1];
                wzaVarArr[1] = wzaVar3;
                wzaVar3.setVisibility(8);
                if (t7Var != null && a1bVar.o0 == 2) {
                    if (a1bVar.y0()) {
                        i4 = 8;
                    }
                    a1bVar.setSearchItemVisibility(i4);
                }
                a1bVar.o0 = (byte) 0;
                a1bVar.v1();
            }
        }
    }

    @Override
    public final void d(int i, boolean z) {
        a1b a1bVar = this.a;
        a1bVar.R0 = true;
        wza[] wzaVarArr = a1bVar.b0;
        if (wzaVarArr[0].y == i) {
            return;
        }
        gya gyaVar = a1bVar.P;
        if (gyaVar != null && i == 8) {
            gyaVar.b.h(1.0f, 0);
        }
        wza wzaVar = wzaVarArr[1];
        wzaVar.y = i;
        wzaVar.setVisibility(0);
        a1bVar.j0();
        a1bVar.D1(true);
        a1bVar.a1 = z;
        a1bVar.Y0();
        a1bVar.m(!a1bVar.v0(i));
        a1bVar.L1(true);
    }

    @Override
    public final void e() {
        int a;
        int K0;
        a1b a1bVar = this.a;
        a1bVar.R0 = true;
        a1bVar.w();
        wza[] wzaVarArr = a1bVar.b0;
        int i = wzaVarArr[0].y;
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
            a = e1b.a(1);
        }
        wza wzaVar = wzaVarArr[0];
        int i2 = wzaVar.y;
        iya iyaVar = wzaVar.s;
        if (i2 == 0) {
            K0 = (iyaVar.K0() / a1bVar.f1[0]) * a;
        } else {
            K0 = iyaVar.K0() * a;
        }
        if (K0 >= wzaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            c97 c97Var = wzaVarArr[0].x;
            c97Var.b = 1;
            c97Var.d(0, 0, false, false);
            return;
        }
        wzaVarArr[0].h.E0(0);
    }
}
