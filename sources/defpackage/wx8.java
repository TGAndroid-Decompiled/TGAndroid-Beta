package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class wx8 extends bqa {
    public final ProfileActivity A2;
    public boolean z2;

    public wx8(ProfileActivity profileActivity, Context context, long j, tpa tpaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, hvb hvbVar, jm0 jm0Var) {
        super(context, j, tpaVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, hvbVar, jm0Var);
        this.A2 = profileActivity;
    }

    @Override
    public final void N0(SparseArray sparseArray) {
        char c;
        ProfileActivity profileActivity = this.A2;
        if (profileActivity.s1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            if (!bqa.x0(selectedTab) && selectedTab != 8) {
                if (selectedTab == 9) {
                    c = 1;
                } else {
                    c = 65535;
                }
            } else {
                c = 0;
            }
            if (c >= 0) {
                if (c == 0) {
                    profileActivity.K1(size);
                }
                profileActivity.C5[c].c(size, true);
            }
        }
    }

    @Override
    public final void O0() {
        FrameLayout frameLayout;
        wx8 wx8Var;
        ProfileActivity profileActivity = this.A2;
        if (profileActivity.s1 && (frameLayout = profileActivity.z5[0]) != null && (wx8Var = profileActivity.O) != null) {
            ProfileActivity.p3(frameLayout, 1.0f - wx8Var.getBottomButtonStoriesVisibility());
        }
    }

    @Override
    public final boolean S0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.A2.g(chatParticipant, z, false, view);
    }

    @Override
    public final void S1(boolean z) {
        int i;
        int i2;
        super.S1(z);
        ProfileActivity profileActivity = this.A2;
        boolean z2 = profileActivity.t1;
        ana anaVar = this.b0;
        if (z2 && !profileActivity.w1 && this.L0.d(14)) {
            if (!this.z2 && (i2 = profileActivity.u1) > 0 && anaVar != null) {
                this.z2 = true;
                anaVar.Q = i2;
                anaVar.e();
            }
            profileActivity.w1 = true;
            j1(14);
        } else if (profileActivity.t1 && profileActivity.w1 && !this.z2 && (i = profileActivity.u1) > 0 && anaVar != null) {
            this.z2 = true;
            anaVar.Q = i;
            anaVar.e();
        }
    }

    @Override
    public final void U0() {
        RectF rectF = ProfileActivity.a7;
        ProfileActivity profileActivity = this.A2;
        boolean z = true;
        profileActivity.X3(true);
        wx8 wx8Var = profileActivity.O;
        if (wx8Var == null || !wx8Var.r0()) {
            z = false;
        }
        if (profileActivity.u6 != z) {
            profileActivity.u6 = z;
            if (z) {
                profileActivity.k3(false);
                pl.e3(new ha6(profileActivity, (byte) 4));
            }
        }
    }

    @Override
    public final void V0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.A2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        pl.A2(parentActivity, i);
        profileActivity.a.G0();
        profileActivity.Z.setPivotY((profileActivity.Y.getMeasuredHeight() / 2.0f) + profileActivity.Y.getPivotY());
        fu fuVar = profileActivity.Z;
        fuVar.setPivotX(fuVar.getMeasuredWidth() / 2.0f);
        pl.V3(profileActivity.Z, !z, 0.95f, true, true);
        profileActivity.i4(false);
    }

    @Override
    public final void W0() {
        this.A2.W();
    }

    @Override
    public final void X0(float f) {
        O0();
        ProfileActivity profileActivity = this.A2;
        wx8 wx8Var = profileActivity.O;
        if (wx8Var != null && profileActivity.s1) {
            if (profileActivity.z5[0] != null) {
                profileActivity.z5[0].setTranslationX(wx8Var.c0(8, true));
            }
            if (profileActivity.z5[1] != null) {
                profileActivity.z5[1].setTranslationX(profileActivity.O.c0(9, false));
            }
            profileActivity.K1(profileActivity.M6);
            profileActivity.J3();
        }
    }

    @Override
    public final int g1(int i) {
        RectF rectF = ProfileActivity.a7;
        return i;
    }

    @Override
    public final int getInitialTab() {
        return 8;
    }

    @Override
    public final boolean k0() {
        ProfileActivity profileActivity = this.A2;
        if (profileActivity.i1 == profileActivity.getUserConfig().e() && !profileActivity.h1) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pl.e3(new vj8(this, (byte) 18));
    }

    @Override
    public final void p1(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx8.p1(boolean):void");
    }

    @Override
    public final boolean v0() {
        return this.A2.s1;
    }

    @Override
    public final boolean w0() {
        return this.A2.s1;
    }
}
