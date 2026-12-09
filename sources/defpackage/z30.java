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
public final class z30 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;

    public z30(Object obj, byte b) {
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
                ix9 ix9Var = (ix9) obj;
                ix9Var.getClass();
                u64 u64Var = xqd.b;
                if (i == 0) {
                    m40Var = m40.a;
                } else {
                    m40Var = m40.b;
                }
                u64Var.b(m40Var);
                ((a40) ix9Var.c).g(2);
                return;
            case 1:
                bm3 bm3Var = (bm3) obj;
                if (i == 0) {
                    ml7 messagesStorage = bm3Var.getMessagesStorage();
                    messagesStorage.a.b(new cj7(messagesStorage, 1, (byte) 3));
                    return;
                } else if (i != 1 || bm3Var.f0 == null) {
                    return;
                } else {
                    while (true) {
                        am3[] am3VarArr = bm3Var.f0;
                        if (i2 < am3VarArr.length) {
                            am3 am3Var = am3VarArr[i2];
                            if (am3Var.s == 0 && am3Var.getVisibility() == 0) {
                                yh3 m3 = bm3.m3(bm3Var.f0[i2]);
                                xl3 xl3Var = bm3Var.f0[i2].a;
                                int i3 = xl3.D3;
                                xl3Var.J1(true, m3);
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
                        js8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            mf4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.w3(mn6Var.h0.getParentActivity(), false);
                return;
            case 3:
                w88 w88Var = (w88) obj;
                if (i == 0) {
                    w88Var.x = "male";
                    w88Var.Z[4].setText(kh6.M0(2131747174, null));
                    return;
                } else if (i == 1) {
                    w88Var.x = "female";
                    w88Var.Z[4].setText(kh6.M0(2131747235, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                ao2 ao2Var = (ao2) obj;
                y4d y4dVar = (y4d) ao2Var.e;
                Activity activity = (Activity) ao2Var.c;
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
                                ao2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        ao2Var.C();
                        return;
                    } else if (i == 2) {
                        y4dVar.a();
                        return;
                    } else if (i == 3) {
                        y4dVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
        }
    }
}
