package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;
public final class y39 extends d6 {
    public final byte a;
    public final Object b;

    public y39(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        g69 g69Var;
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
                    ((a49) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((e49) obj).a(false, false);
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((b6d) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    g69 g69Var2 = profileActivity.R;
                    if (g69Var2 != null) {
                        dya dyaVar = g69Var2.O;
                        if (dyaVar != null && dyaVar.h()) {
                            dyaVar.j();
                        }
                        gya gyaVar = g69Var2.P;
                        if (gyaVar != null && gyaVar.f) {
                            g69Var2.w1(true);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i != -1) {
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
                } else {
                    g69 g69Var3 = profileActivity.R;
                    if (g69Var3 == null || !g69Var3.E(true)) {
                        if (!profileActivity.M0 && (g69Var = profileActivity.R) != null && g69Var.u0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.M0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.i1);
                            bundle.putLong("user_id", profileActivity.h1);
                            profileActivity.presentFragment(new ng9(bundle));
                            return;
                        } else {
                            profileActivity.finishFragment();
                            return;
                        }
                    }
                    return;
                }
            case 4:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                he9 he9Var = (he9) obj;
                boolean z2 = he9Var.M;
                wwa wwaVar = he9Var.N;
                if (i == -1) {
                    he9Var.finishFragment();
                    return;
                } else if (i == 1 && he9Var.getParentActivity() != null) {
                    qj6 a = ce9.a();
                    a.o(he9Var.w);
                    String obj2 = he9Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (he9Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(he9Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (he9Var.w != 1) {
                        str = "";
                    } else {
                        str = he9Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (he9Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = he9Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (he9Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = he9Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    wwaVar.a = a.c();
                    SharedPreferences g1 = cq7.g1();
                    SharedPreferences.Editor edit = g1.edit();
                    if (z2) {
                        xwa.a(wwaVar);
                        xwa.x1 = wwaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = g1.getBoolean("proxy_enabled", false);
                        xwa.A();
                    }
                    if (z2 || xwa.x1 == wwaVar) {
                        wwaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, wwaVar.a);
                    }
                    edit.commit();
                    v28.e().k(287, new Object[0]);
                    he9Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 6:
                rh9 rh9Var = (rh9) obj;
                ArrayList arrayList = rh9Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        rh9Var.finishFragment();
                        return;
                    } else {
                        rh9Var.l0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        uh9 c = vh9.f(rh9.g0(rh9Var)).c(intValue2);
                        if (c != null) {
                            rh9.o0(rh9Var.getParentActivity(), rh9.h0(rh9Var), null, c, rh9.i0(rh9Var), new ht0(this, intValue2, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rh9Var.getResourceProvider(), rh9Var.getParentActivity());
                    String G = uo6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = G;
                    efVar.X = uo6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(uo6.M0(2131745885, null), new dc8(this, (byte) 27));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    rh9Var.showDialog(efVar);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((gl9) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                if (i == -1) {
                    ((zt9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((ru9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((g6a) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((SaveToGallerySettingsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 12:
                if (i == -1) {
                    ((SecretMediaViewer) obj).c(true, false);
                    return;
                }
                return;
            case 13:
                if (i == -1) {
                    ((SessionsActivity) obj).finishFragment();
                    return;
                }
                return;
            case 14:
                rta rtaVar = (rta) obj;
                if (i == -1) {
                    if (rtaVar.R) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", rtaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        rtaVar.presentFragment(new ng9(bundle2));
                        return;
                    }
                    rtaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    rtaVar.r0(new e(null));
                    return;
                } else {
                    return;
                }
            case 15:
                ((jwa) obj).onBackPressed();
                return;
            case 16:
                if (i == -1) {
                    ((mkb) obj).finishFragment();
                    return;
                }
                return;
            case 17:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i == -1) {
                    if (stickersActivity.onBackPressed(true)) {
                        stickersActivity.finishFragment();
                        return;
                    }
                    return;
                }
                stickersActivity.w0(i);
                return;
            case 18:
                if (i == -1) {
                    ((dyb) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                hac hacVar = (hac) obj;
                if (i == -1) {
                    hacVar.finishFragment();
                    return;
                } else if (i == 1) {
                    hacVar.l0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((lcc) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((qgc) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((mjc) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i == -1) {
                    if (twoStepVerificationActivity.b0 >= 0) {
                        twoStepVerificationActivity.K0();
                        return;
                    } else {
                        twoStepVerificationActivity.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    twoStepVerificationActivity.G0();
                    return;
                } else {
                    return;
                }
            case 24:
                if (i == -1) {
                    ((ltc) obj).finishFragment();
                    return;
                }
                return;
            case 25:
                if (i == 1) {
                    ((vtc) obj).dismiss();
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
                    userInfoActivity.o0(true);
                    return;
                } else {
                    return;
                }
            case 27:
                if (i == -1) {
                    ((ewc) obj).dismiss();
                    return;
                }
                return;
            case 28:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i == -1) {
                    usersSelectActivity.finishFragment();
                    return;
                } else if (i == 1) {
                    usersSelectActivity.j0();
                    return;
                } else {
                    return;
                }
            default:
                kgd kgdVar = (kgd) obj;
                if (i == -1) {
                    kgdVar.finishFragment();
                    return;
                } else if (i == 2) {
                    ycd.Y0(kgd.k0(kgdVar), kgdVar.getResourceProvider(), kgdVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    kgdVar.B0();
                    return;
                } else {
                    return;
                }
        }
    }
}
