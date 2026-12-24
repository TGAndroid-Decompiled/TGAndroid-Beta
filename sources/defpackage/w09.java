package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;
public final class w09 extends si9 {
    public final byte a;
    public final ProfileActivity b;

    public w09(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        View m;
        byte b = this.a;
        boolean z2 = true;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.x1(profileActivity.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    bm.x1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.G0 && i != 2) {
                    profileActivity.G0 = false;
                }
                if (i == 0 && !profileActivity.G1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.N3(m, 0.0f);
                }
                kxa kxaVar = profileActivity.U0;
                if (kxaVar != null) {
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    profileActivity.z1 = z;
                    if (z || profileActivity.q2) {
                        z2 = false;
                    }
                    kxaVar.setEnabled(z2);
                }
                o09 o09Var = profileActivity.O;
                boolean z3 = profileActivity.a.J1;
                o09Var.getClass();
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                in5 in5Var = profileActivity.X;
                boolean z = true;
                if (in5Var != null) {
                    in5Var.f(true);
                }
                profileActivity.L1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.f2(false);
                }
                o09 o09Var = profileActivity.O;
                if (o09Var.getY() > 0.0f) {
                    z = false;
                }
                o09Var.setPinnedToTop(z);
                profileActivity.W3();
                return;
            default:
                return;
        }
    }
}
