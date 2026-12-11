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
                zw9 zw9Var = (zw9) obj;
                s64 s64Var = qqd.a;
                if (i == 0) {
                    m40Var = m40.a;
                } else {
                    m40Var = m40.b;
                }
                s64Var.b(m40Var);
                ((z30) zw9Var.c).g(1);
                return;
            case 1:
                am3 am3Var = (am3) obj;
                if (i == 0) {
                    zk7 messagesStorage = am3Var.getMessagesStorage();
                    messagesStorage.a.b(new qi7(messagesStorage, 1, (byte) 3));
                    return;
                } else if (i != 1 || am3Var.f0 == null) {
                    return;
                } else {
                    while (true) {
                        zl3[] zl3VarArr = am3Var.f0;
                        if (i2 < zl3VarArr.length) {
                            zl3 zl3Var = zl3VarArr[i2];
                            if (zl3Var.s == 0 && zl3Var.getVisibility() == 0) {
                                xh3 n3 = am3.n3(am3Var.f0[i2]);
                                wl3 wl3Var = am3Var.f0[i2].a;
                                int i3 = wl3.D3;
                                wl3Var.J1(true, n3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                mn6 mn6Var = (mn6) obj;
                if (i == 0) {
                    o21.a = !o21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", o21.a).commit();
                    m41 b0 = m41.b0(mn6Var.h0);
                    if (o21.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (o21.a) {
                        zr8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            lf4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            lf4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.x3(mn6Var.h0.getParentActivity(), false);
                return;
            case 3:
                m88 m88Var = (m88) obj;
                if (i == 0) {
                    m88Var.x = "male";
                    m88Var.Z[4].setText(jh6.M0(2131747166, null));
                    return;
                } else if (i == 1) {
                    m88Var.x = "female";
                    m88Var.Z[4].setText(jh6.M0(2131747227, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                ao2 ao2Var = (ao2) obj;
                o4d o4dVar = (o4d) ao2Var.e;
                Activity activity = (Activity) ao2Var.c;
                try {
                    if (i == 0) {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = am.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                ao2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            lf4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        ao2Var.C();
                        return;
                    } else if (i == 2) {
                        o4dVar.a();
                        return;
                    } else if (i == 3) {
                        o4dVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    return;
                }
        }
    }
}
