package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ProfileActivity;
public final class y30 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;

    public y30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        m40 m40Var;
        String str;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                fy9 fy9Var = (fy9) obj;
                h74 h74Var = isd.a;
                if (i == 0) {
                    m40Var = m40.a;
                } else {
                    m40Var = m40.b;
                }
                h74Var.b(m40Var);
                ((z30) fy9Var.c).g(1);
                return;
            case 1:
                nm3 nm3Var = (nm3) obj;
                if (i == 0) {
                    wl7 messagesStorage = nm3Var.getMessagesStorage();
                    messagesStorage.a.b(new nj7(messagesStorage, 1, (byte) 3));
                    return;
                } else if (i != 1 || nm3Var.f0 == null) {
                    return;
                } else {
                    while (true) {
                        mm3[] mm3VarArr = nm3Var.f0;
                        if (i2 < mm3VarArr.length) {
                            mm3 mm3Var = mm3VarArr[i2];
                            if (mm3Var.s == 0 && mm3Var.getVisibility() == 0) {
                                ji3 n3 = nm3.n3(nm3Var.f0[i2]);
                                jm3 jm3Var = nm3Var.f0[i2].a;
                                int i3 = jm3.D3;
                                jm3Var.J1(true, n3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                ho6 ho6Var = (ho6) obj;
                if (i == 0) {
                    o21.a = !o21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", o21.a).commit();
                    m41 b0 = m41.b0(ho6Var.h0);
                    if (o21.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (o21.a) {
                        zs8.r(a.s, new StringBuilder("app start time = "));
                        try {
                            zf4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.x3(ho6Var.h0.getParentActivity(), false);
                return;
            case 3:
                o98 o98Var = (o98) obj;
                if (i == 0) {
                    o98Var.x = "male";
                    o98Var.Z[4].setText(fi6.M0(2131747150, null));
                    return;
                } else if (i == 1) {
                    o98Var.x = "female";
                    o98Var.Z[4].setText(fi6.M0(2131747211, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                mo2 mo2Var = (mo2) obj;
                h6d h6dVar = (h6d) mo2Var.e;
                Activity activity = (Activity) mo2Var.c;
                try {
                    if (i == 0) {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = bm.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                mo2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        mo2Var.C();
                        return;
                    } else if (i == 2) {
                        h6dVar.a();
                        return;
                    } else if (i == 3) {
                        h6dVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
        }
    }
}
