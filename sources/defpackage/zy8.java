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
public final class zy8 extends tsa {
    public boolean C2;
    public final ProfileActivity D2;

    public zy8(ProfileActivity profileActivity, Context context, long j, lsa lsaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, n09 n09Var, tm0 tm0Var) {
        super(context, j, lsaVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, n09Var, tm0Var);
        this.D2 = profileActivity;
    }

    @Override
    public final void N0(SparseArray sparseArray) {
        char c;
        ProfileActivity profileActivity = this.D2;
        if (profileActivity.s1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            if (!tsa.x0(selectedTab) && selectedTab != 8) {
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
                    profileActivity.Q1(size);
                }
                profileActivity.C5[c].c(size, true);
            }
        }
    }

    @Override
    public final void O0() {
        FrameLayout frameLayout;
        zy8 zy8Var;
        ProfileActivity profileActivity = this.D2;
        if (profileActivity.s1 && (frameLayout = profileActivity.z5[0]) != null && (zy8Var = profileActivity.O) != null) {
            ProfileActivity.A3(frameLayout, 1.0f - zy8Var.getBottomButtonStoriesVisibility());
        }
    }

    @Override
    public final boolean S0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.D2.g(chatParticipant, z, false, view);
    }

    @Override
    public final void S1(boolean z) {
        int i;
        int i2;
        super.S1(z);
        ProfileActivity profileActivity = this.D2;
        boolean z2 = profileActivity.t1;
        opa opaVar = this.b0;
        if (z2 && !profileActivity.w1 && this.L0.e(14)) {
            if (!this.C2 && (i2 = profileActivity.u1) > 0 && opaVar != null) {
                this.C2 = true;
                opaVar.R = i2;
                opaVar.e();
            }
            profileActivity.w1 = true;
            j1(14);
        } else if (profileActivity.t1 && profileActivity.w1 && !this.C2 && (i = profileActivity.u1) > 0 && opaVar != null) {
            this.C2 = true;
            opaVar.R = i;
            opaVar.e();
        }
    }

    @Override
    public final void U0() {
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.D2;
        boolean z = true;
        profileActivity.i4(true);
        zy8 zy8Var = profileActivity.O;
        if (zy8Var == null || !zy8Var.r0()) {
            z = false;
        }
        if (profileActivity.M6 != z) {
            profileActivity.M6 = z;
            if (z) {
                profileActivity.v3(false);
                bm.f3(new sc6(profileActivity, (byte) 4));
            }
        }
    }

    @Override
    public final void V0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.D2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        bm.B2(parentActivity, i);
        profileActivity.a.H0();
        profileActivity.Z.setPivotY((profileActivity.Y.getMeasuredHeight() / 2.0f) + profileActivity.Y.getPivotY());
        p7a p7aVar = profileActivity.Z;
        p7aVar.setPivotX(p7aVar.getMeasuredWidth() / 2.0f);
        bm.W3(profileActivity.Z, !z, 0.95f, true, true);
        profileActivity.t4(false);
    }

    @Override
    public final void W0() {
        this.D2.W();
    }

    @Override
    public final void X0(float f) {
        O0();
        ProfileActivity profileActivity = this.D2;
        zy8 zy8Var = profileActivity.O;
        if (zy8Var != null && profileActivity.s1) {
            if (profileActivity.z5[0] != null) {
                profileActivity.z5[0].setTranslationX(zy8Var.c0(8, true));
            }
            if (profileActivity.z5[1] != null) {
                profileActivity.z5[1].setTranslationX(profileActivity.O.c0(9, false));
            }
            profileActivity.Q1(profileActivity.e7);
            profileActivity.U3();
        }
    }

    @Override
    public final int g1(int i) {
        RectF rectF = ProfileActivity.s7;
        return i;
    }

    @Override
    public final int getInitialTab() {
        return 8;
    }

    @Override
    public final boolean k0() {
        ProfileActivity profileActivity = this.D2;
        if (profileActivity.i1 == profileActivity.getUserConfig().e() && !profileActivity.h1) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bm.f3(new il8(this, (byte) 21));
    }

    @Override
    public final void p1(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zy8.p1(boolean):void");
    }

    @Override
    public final boolean v0() {
        return this.D2.s1;
    }

    @Override
    public final boolean w0() {
        return this.D2.s1;
    }
}
