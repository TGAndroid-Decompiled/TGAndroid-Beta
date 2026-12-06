package defpackage;

import android.content.DialogInterface;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ShareActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yg8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public yg8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        d99 d99Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                ((PhotoViewer) obj).Q1 = null;
                return;
            case 1:
                gs8 gs8Var = (gs8) obj;
                mb4 mb4Var = gs8Var.i2;
                if (mb4Var != null) {
                    mb4Var.setDialogVisible(false);
                }
                gs8Var.h2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                d99 d99Var2 = privacyControlActivity.v0;
                if (!g) {
                    d99Var2.L(86);
                    privacyControlActivity.w0.e.d();
                    return;
                }
                d99Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                boolean g2 = profileActivity.r0.g();
                d99 d99Var3 = profileActivity.V;
                if (!g2) {
                    d99Var3.L(86);
                    profileActivity.W.L(86);
                    wv8 wv8Var = profileActivity.a0;
                    if (wv8Var != null) {
                        tv8 i = wv8.i(14, wv8Var.a);
                        if (i != null && (d99Var = i.k) != null) {
                            d99Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    ksb ksbVar = profileActivity.N2;
                    if (ksbVar != null) {
                        ksbVar.getImageView().d();
                        return;
                    }
                    return;
                }
                d99Var3.J(0, false, false);
                profileActivity.W.J(0, false, false);
                return;
            case 4:
                ul.v1((s52) obj);
                return;
            case 5:
                ((yn9) obj).P0 = null;
                return;
            case 6:
                ul.v1((l3a) obj);
                return;
            case 7:
                ((r8a) obj).w(0.0f);
                return;
            case 8:
                ShareActivity shareActivity = (ShareActivity) obj;
                int i2 = ShareActivity.b;
                if (!shareActivity.isFinishing()) {
                    shareActivity.finish();
                }
                shareActivity.a = null;
                return;
            case 9:
                ((yza) obj).run();
                return;
            case 10:
                ((di9) obj).run();
                return;
            case 11:
                dkb dkbVar = (dkb) obj;
                if (dialogInterface == dkbVar.v0) {
                    dkbVar.v0 = null;
                    dkbVar.U();
                    return;
                }
                return;
            case 12:
                ThemeActivity themeActivity = (ThemeActivity) obj;
                themeActivity.r = null;
                themeActivity.h = null;
                themeActivity.n = null;
                return;
            case 13:
                ThemeEditorView themeEditorView = ((s) obj).d;
                themeEditorView.n = null;
                if (themeEditorView.d != null) {
                    ul.u3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
                    try {
                        themeEditorView.j.addView(themeEditorView.c, themeEditorView.i);
                        themeEditorView.e();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 14:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                twoStepVerificationActivity.getNotificationCenter().k(56, new Object[0]);
                twoStepVerificationActivity.finishFragment();
                return;
            case 15:
                ((msc) obj).u0.b();
                return;
            case 16:
                unc uncVar = (unc) obj;
                if (uncVar != null) {
                    uncVar.run();
                    return;
                }
                return;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new e2d(user));
                    return;
                }
                return;
            default:
                e2d e2dVar = (e2d) obj;
                EditTextBoldCursor editTextBoldCursor = e2dVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    ul.G3(e2dVar.I);
                    return;
                }
                return;
        }
    }
}
