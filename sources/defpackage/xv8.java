package defpackage;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class xv8 extends fo {
    public final byte b;
    public final ProfileActivity c;

    public xv8(ProfileActivity profileActivity, byte b) {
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
        f25 f25Var;
        int v0;
        int v02;
        a aVar;
        int v03;
        a aVar2;
        ira iraVar;
        int v04;
        int i;
        float f2;
        int A1;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                ProfileActivity profileActivity2 = (ProfileActivity) obj;
                profileActivity.b1 = f;
                return;
            default:
                a aVar3 = (a) obj;
                if (profileActivity.W5 > 0.0f) {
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
                profileActivity.W5 = f;
                f25Var = ((e) profileActivity).glassEngine;
                f25Var.g();
                if (z3) {
                    profileActivity.H1();
                }
                profileActivity.S3();
                profileActivity.T3();
                tv8 tv8Var = profileActivity.r;
                if (tv8Var != null && !profileActivity.q2) {
                    Object tag = tv8Var.getTag();
                    if (tag instanceof Integer) {
                        A1 = profileActivity.A1(wtb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0]));
                    } else {
                        A1 = profileActivity.A1(wtb.v0(wtb.B8, profileActivity.A0), Boolean.TRUE);
                    }
                    tv8Var.setTextColor(mo2.f(f, A1, wtb.v0(wtb.Gj, profileActivity.A0)));
                }
                profileActivity.V3();
                uv8 uv8Var = profileActivity.v0;
                if (uv8Var != null) {
                    uv8Var.setActionBarActionMode(f);
                }
                rz8 rz8Var = profileActivity.w0;
                if (rz8Var != null) {
                    rz8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int i2 = -1;
                if (profileActivity.n6 != null) {
                    v0 = -1;
                } else {
                    v0 = wtb.v0(wtb.mi, profileActivity.A0);
                }
                int i3 = wtb.Fj;
                int v05 = wtb.v0(i3, profileActivity.A0);
                int S0 = pl.S0(f, 1.0f, v0, v05);
                profileActivity.f.setTextColor(S0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.n6 != null) {
                        S0 = -1;
                    }
                    drawable.setColorFilter(S0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(pl.S0(f, 1.0f, wtb.v0(wtb.h8, profileActivity.A0), v05));
                }
                if (profileActivity.n6 != null) {
                    v02 = -1;
                } else {
                    v02 = wtb.v0(wtb.v8, profileActivity.A0);
                }
                int v06 = wtb.v0(wtb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(pl.S0(f, 1.0f, v02, v06), false);
                qg7 qg7Var = profileActivity.n6;
                if (qg7Var != null) {
                    v03 = 1090519039;
                } else if (qg7Var != null) {
                    v03 = 553648127;
                } else {
                    v03 = wtb.v0(wtb.f8, profileActivity.A0);
                }
                int v07 = wtb.v0(wtb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(pl.S0(f, 1.0f, v03, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    qg7 qg7Var2 = profileActivity.n6;
                    if (qg7Var2 != null) {
                        int g = qg7Var2.g();
                        boolean o = profileActivity.n6.o(wtb.I.o());
                        qg7 qg7Var3 = profileActivity.n6;
                        if (o) {
                            i = qg7Var3.k();
                        } else {
                            i = qg7Var3.i();
                        }
                        int f3 = mo2.f(0.4f, g, i);
                        if (wtb.I.o()) {
                            f2 = -0.1f;
                        } else {
                            f2 = -0.08f;
                        }
                        v04 = wtb.a(0.1f, f2, f3);
                    } else {
                        v04 = wtb.v0(wtb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(pl.S0(f, 1.0f, v04, wtb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    if (profileActivity.n6 == null) {
                        i2 = wtb.v0(wtb.ri, profileActivity.A0);
                    }
                    profileActivity.I.setColorFilter(pl.S0(f, 1.0f, i2, wtb.v0(wtb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(pl.S0(f, 1.0f, wtb.v0(wtb.qi, profileActivity.A0), wtb.v0(i3, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.M3();
                ix8 ix8Var = profileActivity.p0;
                int i4 = ix8.r;
                ProfileActivity profileActivity3 = ix8Var.n;
                if (profileActivity3.M0) {
                    iraVar = profileActivity3.Q0;
                } else if (profileActivity3.O0) {
                    iraVar = profileActivity3.S0;
                } else {
                    iraVar = profileActivity3.U0;
                    if (iraVar == null) {
                        iraVar = null;
                    }
                }
                if (iraVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.P2(0, profileActivity.D1(), true);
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
                return Float.valueOf(profileActivity.b1);
            default:
                a aVar = (a) obj;
                return Float.valueOf(profileActivity.W5);
        }
    }
}
