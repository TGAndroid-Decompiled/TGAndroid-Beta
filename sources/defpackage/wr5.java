package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
public final class wr5 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public wr5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        e eVar;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        int i2 = 1;
        switch (b) {
            case 0:
                bs5 bs5Var = (bs5) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue != 2) {
                            if (intValue != 3) {
                                if (intValue == 4 && (eVar = bs5Var.a) != null && eVar.getParentActivity() != null) {
                                    try {
                                        if (bs5Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                            bs5Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                                            return;
                                        }
                                        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                                        File t0 = pl.t0(false);
                                        if (t0 != null) {
                                            if (Build.VERSION.SDK_INT >= 24) {
                                                Activity parentActivity = bs5Var.a.getParentActivity();
                                                a.d();
                                                intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", t0));
                                                intent.addFlags(2);
                                                intent.addFlags(1);
                                            } else {
                                                intent.putExtra("output", Uri.fromFile(t0));
                                            }
                                            intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
                                            intent.putExtra("android.intent.extras.LENS_FACING_FRONT", 1);
                                            intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
                                            intent.putExtra("android.intent.extra.durationLimit", 10);
                                            bs5Var.f = t0.getAbsolutePath();
                                        }
                                        bs5Var.a.startActivityForResult(intent, 15);
                                        return;
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            }
                            runnable.run();
                            return;
                        }
                        bs5Var.q();
                        return;
                    }
                    bs5Var.m();
                    return;
                }
                bs5Var.l();
                return;
            default:
                f0 f0Var = (f0) obj3;
                jvb jvbVar = (jvb) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (i == 1) {
                            i2 = 2;
                        }
                        rj.T(themeActivity, i2, jvbVar.b, jvbVar);
                        return;
                    } else if (i == 1) {
                        if (jvbVar.r == null) {
                            themeActivity.getMessagesController().K4(jvbVar.b, jvbVar);
                            rt7.e().k(275, jvbVar.b, jvbVar);
                            return;
                        }
                        String str = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + jvbVar.r.slug;
                        themeActivity.showDialog(new fla(themeActivity.getParentActivity(), null, str, false, str, false, null));
                        return;
                    } else if (i == 2) {
                        themeActivity.presentFragment(new lyb(jvbVar.b, jvbVar, false));
                        return;
                    } else if (i == 3 && themeActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = ag6.M0(2131751441, "DeleteThemeTitle");
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = ag6.M0(2131751442, "DeleteThemeAlert");
                        alertDialog$Builder.j(ag6.M0(2131751555, "Delete"), new wa8(f0Var, g0Var, jvbVar, (byte) 17));
                        alertDialog$Builder.g(ag6.M0(2131752562, "Cancel"), null);
                        themeActivity.showDialog(qdVar);
                        TextView textView = (TextView) qdVar.c(-1);
                        if (textView != null) {
                            jwb.X(textView, lvb.q7, null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
