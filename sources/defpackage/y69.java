package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class y69 extends tp {
    public final byte b;
    public final ProfileActivity c;

    public y69(ProfileActivity profileActivity, byte b) {
        super("headerShadow", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = profileActivity;
                super("avatarAnimationProgress", (byte) 0);
                return;
            default:
                this.c = profileActivity;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        boolean z;
        boolean z2;
        boolean z3;
        ia5 ia5Var;
        int u0;
        int u02;
        a aVar;
        int u03;
        a aVar2;
        c4b c4bVar;
        int u04;
        int i;
        float f2;
        int N1;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                ProfileActivity profileActivity2 = (ProfileActivity) obj;
                profileActivity.e1 = f;
                return;
            default:
                a aVar3 = (a) obj;
                if (profileActivity.i6 > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (f > 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z != z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                profileActivity.i6 = f;
                ia5Var = ((e) profileActivity).glassEngine;
                ia5Var.g();
                if (z3) {
                    profileActivity.U1();
                }
                profileActivity.p4();
                profileActivity.q4();
                v69 v69Var = profileActivity.r;
                if (v69Var != null && !profileActivity.t2) {
                    Object tag = v69Var.getTag();
                    if (tag instanceof Integer) {
                        N1 = profileActivity.N1(d7c.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0]));
                    } else {
                        N1 = profileActivity.N1(d7c.u0(d7c.v8, profileActivity.D0), Boolean.TRUE);
                    }
                    v69Var.setTextColor(mr2.f(f, N1, d7c.u0(d7c.yj, profileActivity.D0)));
                }
                profileActivity.s4();
                w69 w69Var = profileActivity.y0;
                if (w69Var != null) {
                    w69Var.setActionBarActionMode(f);
                }
                wa9 wa9Var = profileActivity.z0;
                if (wa9Var != null) {
                    wa9Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int i2 = -1;
                if (profileActivity.B6 != null) {
                    u0 = -1;
                } else {
                    u0 = d7c.u0(d7c.ei, profileActivity.D0);
                }
                int i3 = d7c.xj;
                int u05 = d7c.u0(i3, profileActivity.D0);
                int U0 = cn.U0(f, 1.0f, u0, u05);
                profileActivity.f.setTextColor(U0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.B6 != null) {
                        U0 = -1;
                    }
                    drawable.setColorFilter(U0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.O != null) {
                    profileActivity.O.b(cn.U0(f, 1.0f, d7c.u0(d7c.b8, profileActivity.D0), u05));
                }
                if (profileActivity.B6 != null) {
                    u02 = -1;
                } else {
                    u02 = d7c.u0(d7c.p8, profileActivity.D0);
                }
                int u06 = d7c.u0(d7c.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.M(cn.U0(f, 1.0f, u02, u06), false);
                sp7 sp7Var = profileActivity.B6;
                if (sp7Var != null) {
                    u03 = 1090519039;
                } else if (sp7Var != null) {
                    u03 = 553648127;
                } else {
                    u03 = d7c.u0(d7c.Z7, profileActivity.D0);
                }
                int u07 = d7c.u0(d7c.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.L(cn.U0(f, 1.0f, u03, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    sp7 sp7Var2 = profileActivity.B6;
                    if (sp7Var2 != null) {
                        int g = sp7Var2.g();
                        boolean o = profileActivity.B6.o(d7c.I.o());
                        sp7 sp7Var3 = profileActivity.B6;
                        if (o) {
                            i = sp7Var3.k();
                        } else {
                            i = sp7Var3.i();
                        }
                        int f3 = mr2.f(0.4f, g, i);
                        if (d7c.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        u04 = d7c.a(0.1f, f2, f3);
                    } else {
                        u04 = d7c.u0(d7c.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(cn.U0(f, 1.0f, u04, d7c.u0(i3, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    if (profileActivity.B6 == null) {
                        i2 = d7c.u0(d7c.ji, profileActivity.D0);
                    }
                    profileActivity.L.setColorFilter(cn.U0(f, 1.0f, i2, d7c.u0(d7c.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(cn.U0(f, 1.0f, d7c.u0(d7c.ii, profileActivity.D0), d7c.u0(i3, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.j4();
                j89 j89Var = profileActivity.s0;
                int i4 = j89.r;
                ProfileActivity profileActivity3 = j89Var.n;
                if (profileActivity3.P0) {
                    c4bVar = profileActivity3.T0;
                } else if (profileActivity3.R0) {
                    c4bVar = profileActivity3.V0;
                } else {
                    c4bVar = profileActivity3.X0;
                    if (c4bVar == null) {
                        c4bVar = null;
                    }
                }
                if (c4bVar != null) {
                    if (profileActivity.Q0 || profileActivity.R0 || profileActivity.P0) {
                        profileActivity.l3(0, profileActivity.Q1(), true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                ProfileActivity profileActivity2 = (ProfileActivity) obj;
                return Float.valueOf(profileActivity.e1);
            default:
                a aVar = (a) obj;
                return Float.valueOf(profileActivity.i6);
        }
    }
}
