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
public final class zi8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public zi8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        eb9 eb9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                ((PhotoViewer) obj).Q1 = null;
                return;
            case 1:
                fu8 fu8Var = (fu8) obj;
                gc4 gc4Var = fu8Var.i2;
                if (gc4Var != null) {
                    gc4Var.setDialogVisible(false);
                }
                fu8Var.h2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                eb9 eb9Var2 = privacyControlActivity.v0;
                if (!g) {
                    eb9Var2.L(86);
                    privacyControlActivity.w0.e.d();
                    return;
                }
                eb9Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                boolean g2 = profileActivity.r0.g();
                eb9 eb9Var3 = profileActivity.V;
                if (!g2) {
                    eb9Var3.L(86);
                    profileActivity.W.L(86);
                    wx8 wx8Var = profileActivity.a0;
                    if (wx8Var != null) {
                        tx8 i = wx8.i(14, wx8Var.a);
                        if (i != null && (eb9Var = i.k) != null) {
                            eb9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    yub yubVar = profileActivity.N2;
                    if (yubVar != null) {
                        yubVar.getImageView().d();
                        return;
                    }
                    return;
                }
                eb9Var3.J(0, false, false);
                profileActivity.W.J(0, false, false);
                return;
            case 4:
                bm.w1((s52) obj);
                return;
            case 5:
                ((up9) obj).P0 = null;
                return;
            case 6:
                bm.w1((g5a) obj);
                return;
            case 7:
                ((naa) obj).w(0.0f);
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
                ((bra) obj).run();
                return;
            case 10:
                ((dk9) obj).run();
                return;
            case 11:
                qmb qmbVar = (qmb) obj;
                if (dialogInterface == qmbVar.v0) {
                    qmbVar.v0 = null;
                    qmbVar.U();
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
                    bm.v3(themeEditorView.j, themeEditorView.c, themeEditorView.i);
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
                ((yuc) obj).u0.b();
                return;
            case 16:
                toc tocVar = (toc) obj;
                if (tocVar != null) {
                    tocVar.run();
                    return;
                }
                return;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new v4d(user));
                    return;
                }
                return;
            default:
                v4d v4dVar = (v4d) obj;
                EditTextBoldCursor editTextBoldCursor = v4dVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.H3(v4dVar.I);
                    return;
                }
                return;
        }
    }
}
