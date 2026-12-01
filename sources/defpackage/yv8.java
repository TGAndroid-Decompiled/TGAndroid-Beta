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
public final class yv8 extends eoa {
    public boolean x2;
    public final ProfileActivity y2;

    public yv8(ProfileActivity profileActivity, Context context, long j, wna wnaVar, int i, ArrayList arrayList, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i2, int i3, ProfileActivity profileActivity2, ProfileActivity profileActivity3, ysb ysbVar, wl0 wl0Var) {
        super(context, j, wnaVar, i, arrayList, chatFull, userFull, i2, i3, profileActivity2, profileActivity3, 1, ysbVar, wl0Var);
        this.y2 = profileActivity;
    }

    @Override
    public final void J0(SparseArray sparseArray) {
        char c;
        ProfileActivity profileActivity = this.y2;
        if (profileActivity.s1) {
            int size = sparseArray.size();
            int selectedTab = getSelectedTab();
            if (!eoa.t0(selectedTab) && selectedTab != 8) {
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
                    profileActivity.J1(size);
                }
                profileActivity.C5[c].c(size, true);
            }
        }
    }

    @Override
    public final void K0() {
        FrameLayout frameLayout;
        yv8 yv8Var;
        ProfileActivity profileActivity = this.y2;
        if (profileActivity.s1 && (frameLayout = profileActivity.z5[0]) != null && (yv8Var = profileActivity.O) != null) {
            ProfileActivity.o3(frameLayout, 1.0f - yv8Var.getBottomButtonStoriesVisibility());
        }
    }

    @Override
    public final void N1(boolean z) {
        int i;
        int i2;
        super.N1(z);
        ProfileActivity profileActivity = this.y2;
        boolean z2 = profileActivity.t1;
        bla blaVar = this.b0;
        if (z2 && !profileActivity.w1 && this.L0.d(14)) {
            if (!this.x2 && (i2 = profileActivity.u1) > 0 && blaVar != null) {
                this.x2 = true;
                blaVar.Q = i2;
                blaVar.e();
            }
            profileActivity.w1 = true;
            f1(14);
        } else if (profileActivity.t1 && profileActivity.w1 && !this.x2 && (i = profileActivity.u1) > 0 && blaVar != null) {
            this.x2 = true;
            blaVar.Q = i;
            blaVar.e();
        }
    }

    @Override
    public final boolean O0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return this.y2.g(chatParticipant, z, false, view);
    }

    @Override
    public final void Q0() {
        RectF rectF = ProfileActivity.Z6;
        this.y2.W3(true);
    }

    @Override
    public final void R0(boolean z) {
        int i;
        ProfileActivity profileActivity = this.y2;
        Activity parentActivity = profileActivity.getParentActivity();
        i = ((e) profileActivity).classGuid;
        gl.z2(parentActivity, i);
        profileActivity.a.G0();
        profileActivity.Z.setPivotY((profileActivity.Y.getMeasuredHeight() / 2.0f) + profileActivity.Y.getPivotY());
        rt rtVar = profileActivity.Z;
        rtVar.setPivotX(rtVar.getMeasuredWidth() / 2.0f);
        gl.U3(profileActivity.Z, !z, 0.95f, true, true);
        profileActivity.h4(false);
    }

    @Override
    public final void S0() {
        this.y2.V();
    }

    @Override
    public final void T0(float f) {
        K0();
        ProfileActivity profileActivity = this.y2;
        yv8 yv8Var = profileActivity.O;
        if (yv8Var != null && profileActivity.s1) {
            if (profileActivity.z5[0] != null) {
                profileActivity.z5[0].setTranslationX(yv8Var.a0(8, true));
            }
            if (profileActivity.z5[1] != null) {
                profileActivity.z5[1].setTranslationX(profileActivity.O.a0(9, false));
            }
            profileActivity.J1(profileActivity.L6);
            profileActivity.I3();
        }
    }

    @Override
    public final int c1(int i) {
        RectF rectF = ProfileActivity.Z6;
        return i;
    }

    @Override
    public final int getInitialTab() {
        return 8;
    }

    @Override
    public final boolean h0() {
        ProfileActivity profileActivity = this.y2;
        if (profileActivity.i1 == profileActivity.getUserConfig().e() && !profileActivity.h1) {
            return true;
        }
        return false;
    }

    @Override
    public final void l1(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv8.l1(boolean):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gl.d3(new dl8(this, (byte) 12));
    }

    @Override
    public final boolean r0() {
        return this.y2.s1;
    }

    @Override
    public final boolean s0() {
        return this.y2.s1;
    }
}
