package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class zw8 implements View.OnClickListener {
    public final byte a;
    public final ProfileActivity b;

    public zw8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.s7;
                profileActivity.finishPreviewFragment();
                return;
            case 1:
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.Q3();
                return;
            case 2:
                RectF rectF3 = ProfileActivity.s7;
                TLRPC.UserFull userFull = profileActivity.w2;
                if (userFull != null && userFull.wallet_card != null && profileActivity.getParentActivity() != null) {
                    profileActivity.showDialog(new s39(profileActivity, profileActivity.d0, profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)), profileActivity.w2.wallet_card));
                    return;
                }
                return;
            case 3:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.E2();
                return;
            case 4:
                RectF rectF5 = ProfileActivity.s7;
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", profileActivity.f1);
                bundle.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new r79(bundle));
                return;
            case 5:
                RectF rectF6 = ProfileActivity.s7;
                profileActivity.U2();
                return;
            case 6:
                RectF rectF7 = ProfileActivity.s7;
                profileActivity.P3();
                return;
            case 7:
                RectF rectF8 = ProfileActivity.s7;
                profileActivity.P3();
                return;
            case 8:
                RectF rectF9 = ProfileActivity.s7;
                if (profileActivity.getParentLayout() != null && profileActivity.getParentLayout().getFragmentStack() != null) {
                    int i = 0;
                    while (i < profileActivity.getParentLayout().getFragmentStack().size()) {
                        e eVar = (e) profileActivity.getParentLayout().getFragmentStack().get(i);
                        if (eVar instanceof am3) {
                            am3 am3Var = (am3) eVar;
                            sk3 sk3Var = am3Var.H3;
                            if (sk3Var != null) {
                                e fragment = sk3Var.getFragment();
                                if ((fragment instanceof z7c) && (-((z7c) fragment).a) == profileActivity.a()) {
                                    am3Var.H3.a();
                                }
                            }
                        } else if (eVar instanceof hw1) {
                            if (((hw1) eVar).a() == profileActivity.a()) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).b0(eVar, false);
                                i--;
                            }
                        } else if (eVar instanceof z7c) {
                            if ((-((z7c) eVar).a) == profileActivity.a()) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).b0(eVar, false);
                                i--;
                            }
                        } else if ((eVar instanceof ProfileActivity) && eVar != profileActivity) {
                            ProfileActivity profileActivity2 = (ProfileActivity) eVar;
                            if (profileActivity2.a() == profileActivity.a() && profileActivity2.q1) {
                                ((ActionBarLayout) profileActivity.getParentLayout()).b0(eVar, false);
                                i--;
                            }
                        }
                        i++;
                    }
                }
                profileActivity.J1 = (byte) 0;
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", profileActivity.f1);
                HashSet hashSet = z7c.s1;
                profileActivity.presentFragment(z7c.G0(profileActivity.getMessagesController(), profileActivity.getMessagesStorage(), bundle2));
                return;
            case 9:
                RectF rectF10 = ProfileActivity.s7;
                profileActivity.L2();
                return;
            case 10:
                RectF rectF11 = ProfileActivity.s7;
                profileActivity.O3();
                return;
            case 11:
                RectF rectF12 = ProfileActivity.s7;
                if (profileActivity.s.getTag() == null) {
                    profileActivity.j3();
                    return;
                }
                return;
            default:
                RectF rectF13 = ProfileActivity.s7;
                profileActivity.i3(view);
                return;
        }
    }
}
