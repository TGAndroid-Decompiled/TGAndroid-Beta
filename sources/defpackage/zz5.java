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
public final class zz5 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public zz5(Object obj, Object obj2, Object obj3, byte b) {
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
                e06 e06Var = (e06) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue != 2) {
                            if (intValue != 3) {
                                if (intValue == 4 && (eVar = e06Var.a) != null && eVar.getParentActivity() != null) {
                                    try {
                                        if (e06Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                            e06Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                                            return;
                                        }
                                        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                                        File t0 = an.t0(false);
                                        if (t0 != null) {
                                            if (Build.VERSION.SDK_INT >= 24) {
                                                Activity parentActivity = e06Var.a.getParentActivity();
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
                                            e06Var.f = t0.getAbsolutePath();
                                        }
                                        e06Var.a.startActivityForResult(intent, 15);
                                        return;
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            }
                            runnable.run();
                            return;
                        }
                        e06Var.q();
                        return;
                    }
                    e06Var.m();
                    return;
                }
                e06Var.l();
                return;
            default:
                f0 f0Var = (f0) obj3;
                mrd mrdVar = (mrd) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (i == 1) {
                            i2 = 2;
                        }
                        dl.T(themeActivity, i2, mrdVar.b, mrdVar);
                        return;
                    } else if (i == 1) {
                        if (mrdVar.r == null) {
                            themeActivity.getMessagesController().Q4(mrdVar.b, mrdVar);
                            e38.e().k(279, mrdVar.b, mrdVar);
                            return;
                        }
                        String str = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + mrdVar.r.slug;
                        themeActivity.showDialog(new bxa(themeActivity.getParentActivity(), null, str, false, str, false, null));
                        return;
                    } else if (i == 2) {
                        themeActivity.presentFragment(new tud(mrdVar.b, mrdVar, false));
                        return;
                    } else if (i == 3 && themeActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = qo6.M0(2131751407, "DeleteThemeTitle");
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = qo6.M0(2131751408, "DeleteThemeAlert");
                        alertDialog$Builder.j(qo6.M0(2131751521, "Delete"), new fl8(f0Var, g0Var, mrdVar, (byte) 17));
                        alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), null);
                        themeActivity.showDialog(dfVar);
                        TextView textView = (TextView) dfVar.d(-1);
                        if (textView != null) {
                            qsd.X(textView, ord.k7, null);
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
