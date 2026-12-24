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
                f0a f0aVar = (f0a) obj;
                h74 h74Var = ewd.a;
                if (i == 0) {
                    m40Var = m40.a;
                } else {
                    m40Var = m40.b;
                }
                h74Var.b(m40Var);
                ((z30) f0aVar.c).g(1);
                return;
            case 1:
                om3 om3Var = (om3) obj;
                if (i == 0) {
                    en7 messagesStorage = om3Var.getMessagesStorage();
                    messagesStorage.a.b(new wk7(messagesStorage, 1, (byte) 2));
                    return;
                } else if (i != 1 || om3Var.f0 == null) {
                    return;
                } else {
                    while (true) {
                        nm3[] nm3VarArr = om3Var.f0;
                        if (i2 < nm3VarArr.length) {
                            nm3 nm3Var = nm3VarArr[i2];
                            if (nm3Var.s == 0 && nm3Var.getVisibility() == 0) {
                                ii3 n3 = om3.n3(om3Var.f0[i2]);
                                km3 km3Var = om3Var.f0[i2].a;
                                int i3 = km3.C3;
                                km3Var.K1(true, n3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                bp6 bp6Var = (bp6) obj;
                if (i == 0) {
                    l21.a = !l21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", l21.a).commit();
                    j41 b0 = j41.b0(bp6Var.j0);
                    if (l21.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (l21.a) {
                        vu8.r(a.s, new StringBuilder("app start time = "));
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
                ProfileActivity.z3(bp6Var.j0.getParentActivity(), false);
                return;
            case 3:
                jb8 jb8Var = (jb8) obj;
                if (i == 0) {
                    jb8Var.x = "male";
                    jb8Var.Z[4].setText(wi6.M0(2131747101, null));
                    return;
                } else if (i == 1) {
                    jb8Var.x = "female";
                    jb8Var.Z[4].setText(wi6.M0(2131747162, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                ko2 ko2Var = (ko2) obj;
                cad cadVar = (cad) ko2Var.e;
                Activity activity = (Activity) ko2Var.c;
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
                                ko2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        ko2Var.B();
                        return;
                    } else if (i == 2) {
                        cadVar.a();
                        return;
                    } else if (i == 3) {
                        cadVar.b(null, null, false);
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
