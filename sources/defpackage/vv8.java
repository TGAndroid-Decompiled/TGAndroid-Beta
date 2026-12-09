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
public final class vv8 extends d6 {
    public final byte a;
    public final Object b;

    public vv8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        by8 by8Var;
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
                    ((xv8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((bw8) obj).a(false, false);
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((ysc) obj).a(false, false);
                    return;
                }
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == 1592593678) {
                    by8 by8Var2 = profileActivity.O;
                    if (by8Var2 != null) {
                        goa goaVar = by8Var2.b0;
                        if (goaVar != null && goaVar.h()) {
                            goaVar.j();
                        }
                        koa koaVar = by8Var2.c0;
                        if (koaVar != null && koaVar.f) {
                            by8Var2.v1(true);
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
                    by8 by8Var3 = profileActivity.O;
                    if (by8Var3 == null || !by8Var3.F(true)) {
                        if (!profileActivity.J0 && (by8Var = profileActivity.O) != null && by8Var.s0()) {
                            profileActivity.onBackPressed(true);
                            return;
                        } else if (profileActivity.J0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new a89(bundle));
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
                z59 z59Var = (z59) obj;
                boolean z2 = z59Var.J;
                ana anaVar = z59Var.K;
                if (i == -1) {
                    z59Var.finishFragment();
                    return;
                } else if (i == 1 && z59Var.getParentActivity() != null) {
                    fc6 a = u59.a();
                    a.o(z59Var.w);
                    String obj2 = z59Var.a[0].getText().toString();
                    String str4 = "";
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    a.c = obj2;
                    if (z59Var.w == 3) {
                        intValue = 0;
                    } else {
                        intValue = Utilities.z(z59Var.a[1].getText().toString()).intValue();
                    }
                    a.b = intValue;
                    if (z59Var.w != 1) {
                        str = "";
                    } else {
                        str = z59Var.a[2].getText().toString();
                    }
                    if (str == null) {
                        str = "";
                    }
                    a.d = str;
                    if (z59Var.w != 1) {
                        str2 = "";
                    } else {
                        str2 = z59Var.a[3].getText().toString();
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    a.e = str2;
                    if (z59Var.w == 1) {
                        str3 = "";
                    } else {
                        str3 = z59Var.a[4].getText().toString();
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                    a.f = str4;
                    anaVar.a = a.c();
                    SharedPreferences e1 = xi7.e1();
                    SharedPreferences.Editor edit = e1.edit();
                    if (z2) {
                        bna.a(anaVar);
                        bna.w1 = anaVar;
                        edit.putBoolean("proxy_enabled", true);
                    } else {
                        z = e1.getBoolean("proxy_enabled", false);
                        bna.y();
                    }
                    if (z2 || bna.w1 == anaVar) {
                        anaVar.a.i(edit);
                        ConnectionsManager.setProxySettings(z, anaVar.a);
                    }
                    edit.commit();
                    dv7.e().k(283, new Object[0]);
                    z59Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 6:
                e99 e99Var = (e99) obj;
                ArrayList arrayList = e99Var.b;
                if (i == -1) {
                    if (arrayList.isEmpty()) {
                        e99Var.finishFragment();
                        return;
                    } else {
                        e99Var.e0();
                        return;
                    }
                } else if (i == 1) {
                    if (arrayList.size() == 1) {
                        int intValue2 = ((Integer) arrayList.get(0)).intValue();
                        h99 c = i99.f(e99.Z(e99Var)).c(intValue2);
                        if (c != null) {
                            e99.h0(e99Var.getParentActivity(), e99.a0(e99Var), null, c, e99.b0(e99Var), new rr0(this, intValue2, (byte) 5));
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == 2) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e99Var.getResourceProvider(), e99Var.getParentActivity());
                    String G = kh6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = G;
                    deVar.U = kh6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                    alertDialog$Builder.j(kh6.M0(2131745987, null), new p68(this, (byte) 24));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    e99Var.showDialog(deVar);
                    return;
                } else {
                    return;
                }
            case 7:
                if (i == -1) {
                    ((sc9) obj).finishFragment();
                    return;
                }
                return;
            case 8:
                if (i == -1) {
                    ((jl9) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                if (i == -1) {
                    ((am9) obj).finishFragment();
                    return;
                }
                return;
            case 10:
                if (i == -1) {
                    ((ix9) obj).finishFragment();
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
                tja tjaVar = (tja) obj;
                if (i == -1) {
                    if (tjaVar.O) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", tjaVar.getUserConfig().e());
                        bundle2.putBoolean("immediate", true);
                        tjaVar.presentFragment(new a89(bundle2));
                        return;
                    }
                    tjaVar.finishFragment();
                    return;
                } else if (i == 2) {
                    tjaVar.k0(new e(null));
                    return;
                } else {
                    return;
                }
            case 15:
                ((nma) obj).onBackPressed();
                return;
            case 16:
                if (i == -1) {
                    ((hab) obj).finishFragment();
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
                stickersActivity.o0(i);
                return;
            case 18:
                if (i == -1) {
                    ((onb) obj).finishFragment();
                    return;
                }
                return;
            case 19:
                mzb mzbVar = (mzb) obj;
                if (i == -1) {
                    mzbVar.finishFragment();
                    return;
                } else if (i == 1) {
                    mzbVar.e0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((k1c) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                if (i == -1) {
                    ((p5c) obj).finishFragment();
                    return;
                }
                return;
            case 22:
                if (i == -1) {
                    ((l8c) obj).finishFragment();
                    return;
                }
                return;
            case 23:
                if (i == -1) {
                    TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                    if (twoStepVerificationActivity.Y >= 0) {
                        twoStepVerificationActivity.C0();
                        return;
                    } else {
                        twoStepVerificationActivity.finishFragment();
                        return;
                    }
                }
                return;
            case 24:
                if (i == -1) {
                    ((dic) obj).finishFragment();
                    return;
                }
                return;
            case 25:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i == -1) {
                    if (userInfoActivity.onBackPressed(true)) {
                        userInfoActivity.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    userInfoActivity.h0(true);
                    return;
                } else {
                    return;
                }
            case 26:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i == -1) {
                    usersSelectActivity.finishFragment();
                    return;
                } else if (i == 1) {
                    usersSelectActivity.c0();
                    return;
                } else {
                    return;
                }
            default:
                a3d a3dVar = (a3d) obj;
                if (i == -1) {
                    a3dVar.finishFragment();
                    return;
                } else if (i == 2) {
                    ozc.O0(a3d.d0(a3dVar), a3dVar.getResourceProvider(), a3dVar.getParentActivity());
                    return;
                } else if (i == 3) {
                    a3dVar.t0();
                    return;
                } else {
                    return;
                }
        }
    }
}
