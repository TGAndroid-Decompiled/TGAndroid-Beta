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
public final class yi8 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;

    public yi8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        db9 db9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                ((PhotoViewer) obj).Q1 = null;
                return;
            case 1:
                eu8 eu8Var = (eu8) obj;
                fc4 fc4Var = eu8Var.i2;
                if (fc4Var != null) {
                    fc4Var.setDialogVisible(false);
                }
                eu8Var.h2.setPaused(false);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                boolean g = privacyControlActivity.u0.g();
                db9 db9Var2 = privacyControlActivity.v0;
                if (!g) {
                    db9Var2.L(86);
                    privacyControlActivity.w0.e.d();
                    return;
                }
                db9Var2.J(0, false, false);
                return;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                boolean g2 = profileActivity.r0.g();
                db9 db9Var3 = profileActivity.V;
                if (!g2) {
                    db9Var3.L(86);
                    profileActivity.W.L(86);
                    vx8 vx8Var = profileActivity.a0;
                    if (vx8Var != null) {
                        sx8 i = vx8.i(14, vx8Var.a);
                        if (i != null && (db9Var = i.k) != null) {
                            db9Var.start();
                        }
                    } else {
                        profileActivity.s.d();
                    }
                    wub wubVar = profileActivity.N2;
                    if (wubVar != null) {
                        wubVar.getImageView().d();
                        return;
                    }
                    return;
                }
                db9Var3.J(0, false, false);
                profileActivity.W.J(0, false, false);
                return;
            case 4:
                bm.w1((s52) obj);
                return;
            case 5:
                ((tp9) obj).P0 = null;
                return;
            case 6:
                bm.w1((f5a) obj);
                return;
            case 7:
                ((maa) obj).w(0.0f);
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
                ((ara) obj).run();
                return;
            case 10:
                ((ck9) obj).run();
                return;
            case 11:
                nmb nmbVar = (nmb) obj;
                if (dialogInterface == nmbVar.v0) {
                    nmbVar.v0 = null;
                    nmbVar.U();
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
                ((wuc) obj).u0.b();
                return;
            case 16:
                roc rocVar = (roc) obj;
                if (rocVar != null) {
                    rocVar.run();
                    return;
                }
                return;
            case 17:
                TLRPC.User user = (TLRPC.User) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new t4d(user));
                    return;
                }
                return;
            default:
                t4d t4dVar = (t4d) obj;
                EditTextBoldCursor editTextBoldCursor = t4dVar.I;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.H3(t4dVar.I);
                    return;
                }
                return;
        }
    }
}
