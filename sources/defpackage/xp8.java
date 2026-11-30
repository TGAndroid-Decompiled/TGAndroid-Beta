package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;
public final class xp8 extends d6 {
    public final byte a;
    public final Object b;

    public xp8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        a aVar;
        a aVar2;
        int intValue;
        String str;
        String str2;
        String str3;
        byte b = this.a;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((PrivacySettingsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((bq8) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((fq8) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                if (i == -1) {
                    ((ymc) obj).a(false, false);
                    return;
                }
                return;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != -1) {
                    aVar = ((e) profileActivity).actionBar;
                    if (aVar != null) {
                        aVar2 = ((e) profileActivity).actionBar;
                        d6Var = aVar2.getActionBarMenuOnItemClick();
                    }
                    if (d6Var != null) {
                        d6Var.b(i);
                        return;
                    }
                    return;
                }
                mt8 mt8Var = profileActivity.O;
                if (mt8Var == null || !mt8Var.E(true)) {
                    if (profileActivity.J0) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", profileActivity.f1);
                        bundle.putLong("user_id", profileActivity.e1);
                        profileActivity.presentFragment(new z19(bundle));
                        return;
                    }
                    profileActivity.finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                vz8 vz8Var = (vz8) obj;
                boolean z2 = vz8Var.J;
                jha jhaVar = vz8Var.K;
                if (i == -1) {
                    vz8Var.finishFragment();
                    return;
                } else if (i == 1 && vz8Var.getParentActivity() != null) {
                    p76 a = pz8.a();
                    a.o(vz8Var.w);
                    String obj2 = vz8Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (vz8Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(vz8Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (vz8Var.w != 1) {
                        str = "";
                    } else {
                        str = vz8Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (vz8Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = vz8Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (vz8Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = vz8Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    jhaVar.a = a.c();
                    SharedPreferences e1 = ce7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        kha.a(jhaVar);
                        kha.x1 = jhaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        kha.y();
                    }
                    if (z2 || kha.x1 == jhaVar) {
                        jhaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, jhaVar.a);
                    }
                    edit.commit();
                    ep7.e().k(281, new Object[0]);
                    vz8Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 7:
                f39 f39Var = (f39) obj;
                ArrayList arrayList = f39Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        f39Var.finishFragment();
                        return;
                    } else {
                        f39Var.c0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        i39 c = j39.f(f39.X(f39Var)).c(intValue2);
                        if (c != null) {
                            f39.f0(f39Var.getParentActivity(), f39.Y(f39Var), null, c, f39.Z(f39Var), new jq0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f39Var.getResourceProvider(), f39Var.getParentActivity());
                    String G = sc6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = G;
                    hdVar.U = sc6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(sc6.M0(2131746040, null), new t08(this, (byte) 24));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    f39Var.showDialog(hdVar);
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((v69) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((xf9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((og9) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((ur9) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((SaveToGallerySettingsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 13:
                if (i == -1) {
                    ((SecretMediaViewer) obj).c(true, false);
                    return;
                }
                return;
            case 14:
                if (i == -1) {
                    ((SessionsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 15:
                gea geaVar = (gea) obj;
                if (i == -1) {
                    if (geaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", geaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        geaVar.presentFragment(new z19(bundle2));
                        return;
                    }
                    geaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    geaVar.i0(new e(null));
                    return;
                } else {
                    return;
                }
            case 16:
                ((xga) obj).onBackPressed();
                return;
            case 17:
                if (i == -1) {
                    ((k4b) obj).finishFragment();
                    return;
                }
                return;
            case 18:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i == -1) {
                    if (stickersActivity.onBackPressed(true)) {
                        stickersActivity.finishFragment();
                        return;
                    }
                    return;
                }
                stickersActivity.m0(i);
                return;
            case 19:
                if (i == -1) {
                    ((rhb) obj).finishFragment();
                    return;
                }
                return;
            case 20:
                ntb ntbVar = (ntb) obj;
                if (i == -1) {
                    ntbVar.finishFragment();
                    return;
                } else if (i == 1) {
                    ntbVar.c0();
                    return;
                } else {
                    return;
                }
            case 21:
                if (i == -1) {
                    ((mvb) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((rzb) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                if (i == -1) {
                    ((q2c) obj).finishFragment();
                    return;
                }
                return;
            case 24:
                if (i == -1) {
                    TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                    if (twoStepVerificationActivity.Y >= 0) {
                        twoStepVerificationActivity.B0();
                        return;
                    } else {
                        twoStepVerificationActivity.finishFragment();
                        return;
                    }
                }
                return;
            case 25:
                if (i == -1) {
                    ((ecc) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i == -1) {
                    if (userInfoActivity.onBackPressed(true)) {
                        userInfoActivity.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    userInfoActivity.f0(true);
                    return;
                } else {
                    return;
                }
            case 27:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i == -1) {
                    usersSelectActivity.finishFragment();
                    return;
                } else if (i == 1) {
                    usersSelectActivity.a0();
                    return;
                } else {
                    return;
                }
            default:
                zwc zwcVar = (zwc) obj;
                if (i == -1) {
                    zwcVar.finishFragment();
                    return;
                } else if (i == 2) {
                    otc.K0(zwc.b0(zwcVar), zwcVar.getResourceProvider(), zwcVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    zwcVar.r0();
                    return;
                } else {
                    return;
                }
        }
    }
}
