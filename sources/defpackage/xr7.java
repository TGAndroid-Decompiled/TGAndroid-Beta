package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;
public final class xr7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public xr7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        ut8 ut8Var;
        String str;
        long z;
        int i;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z2;
        int i2;
        int i3 = 0;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ((va) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((xp1) this.c).a(this.b);
                return;
            case 2:
                int i4 = this.b;
                y08 y08Var = (y08) ((wp0) this.c).c;
                y08Var.b[i4].A = true;
                y08Var.y1(i4, true);
                if (i4 == 0) {
                    y08Var.x1();
                    return;
                }
                return;
            case 3:
                p18.a(this.b, (i3c) this.c);
                return;
            case 4:
                w18 w18Var = (w18) this.c;
                w18Var.K = this.b;
                za zaVar = w18Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
            case 5:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i5 = this.b;
                notificationsSettingsActivity.Z = true;
                notificationsSettingsActivity.c.g(i5);
                return;
            case 6:
                ((l68) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((z98) this.c).B0(this.b);
                return;
            case 8:
                int i6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", mfe.h(i6).n);
                ((yw5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                int i8 = i7 + 1;
                if (i8 < 6 && (ut8Var = photoViewer.i0) != null) {
                    ut8Var.invalidate();
                    an.i3(new xr7(photoViewer, i8, (byte) 9), 100L);
                    return;
                }
                return;
            case 10:
                ju8 ju8Var = (ju8) this.c;
                int i9 = this.b;
                ht8 ht8Var = ju8Var.a;
                TextView textView = ht8Var.e;
                wb wbVar = ht8Var.h;
                RadialProgressView radialProgressView = ht8Var.n;
                TextView textView2 = ht8Var.d;
                textView.setVisibility(8);
                ht8Var.f.setVisibility(8);
                LinearLayout linearLayout = ht8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new iu8(ju8Var, (byte) 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new iu8(ju8Var, (byte) 1));
                }
                if (i9 != 2) {
                    if (i9 != 5) {
                        if (i9 != 150) {
                            if (i9 != 100) {
                                if (i9 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(qo6.M0(2131742177, null));
                                return;
                            }
                        }
                        textView2.setText(qo6.M0(2131742178, null));
                        textView.setText(qo6.M0(2131742176, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new pw6(ju8Var, (byte) 24));
                        return;
                    }
                    textView2.setText(qo6.M0(2131742180, null));
                    return;
                }
                textView2.setText(qo6.M0(2131742179, null));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.o7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder.a.V = qo6.M0(2131746211, null);
                alertDialog$Builder.a.X = qo6.M0(2131746212, null);
                alertDialog$Builder.j(qo6.M0(2131751521, null), new qi(profileActivity, i10, (byte) 20));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                a99 a99Var = (a99) this.c;
                int i11 = this.b;
                a99Var.h.e.getNotificationCenter().n(a99Var.h.e, 110);
                ProfileActivity profileActivity2 = a99Var.h.e;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().C4(0L, "PREMIUM_GRACE");
                    g31.u(a99Var.getContext(), a99Var.h.e.getMessagesController().r4.F2.f);
                } else {
                    kq7 messagesController = profileActivity2.getMessagesController();
                    if (i11 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.C4(0L, str);
                }
                a99Var.h.e.getNotificationCenter().b(a99Var.h.e, 110);
                a99Var.h.e.w4(false, false);
                return;
            case 13:
                gc9 gc9Var = (gc9) this.c;
                int i12 = this.b;
                gc9Var.getClass();
                MediaController x = MediaController.x();
                vh7 vh7Var = x.y0;
                if (vh7Var == null) {
                    z = -1;
                } else {
                    z = x.z(vh7Var);
                }
                ReentrantLock reentrantLock = gc9Var.a;
                reentrantLock.lock();
                try {
                    if (gc9Var.h == i12 && z >= 0) {
                        gc9Var.i = z / 1000.0d;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 14:
                df9 df9Var = (df9) this.c;
                int i13 = this.b;
                an.x1(df9Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = df9Var.a;
                    if (i3 < editTextBoldCursorArr.length) {
                        if (i3 != 0 && ((i13 != 3 || i3 != 4) && ((i13 != 2 || (i3 != 4 && i3 != 1)) && (i13 != 1 || (i3 != 1 && i3 != 2 && i3 != 3))))) {
                            editTextBoldCursorArr[i3].setText((CharSequence) null);
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
                break;
            case 15:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                return;
            case 16:
                pj9 pj9Var = (pj9) this.c;
                int i14 = this.b;
                pj9Var.X0 = false;
                if (pj9Var.Y0) {
                    pj9Var.y(true);
                    return;
                }
                pj9Var.c1 = i14;
                pj9Var.E();
                pj9Var.t();
                return;
            case 17:
                int i15 = this.b;
                pj6 pj6Var = ((vm9) this.c).e;
                try {
                    if (pj6Var.getLayout().getLineForOffset(i15) == 0) {
                        pj6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 18:
                iw9 iw9Var = (iw9) this.c;
                int i16 = this.b;
                lw9 lw9Var = iw9Var.f;
                if (iw9Var.c && lw9Var.I != null && lw9Var.a != null) {
                    iw9Var.d = true;
                    iw9Var.a.m(false);
                    try {
                        iw9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    jw9 jw9Var = lw9Var.I;
                    jn0 jn0Var = lw9Var.a;
                    uz9 uz9Var = ((mz9) jw9Var).a;
                    uz9Var.t3(false);
                    uz9Var.s3.E0(new rz9(uz9Var, jn0Var, i16), iw9Var);
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                v5a v5aVar = ((m5a) this.c).X;
                if (v5aVar != null && v5aVar.v != (i = ((i17 % 360) + 360) % 360)) {
                    v5aVar.v = i;
                    v5aVar.C();
                    return;
                }
                return;
            case 20:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        e38.e().k(302, 1, qo6.M0(2131743282, null));
                    } else if (i18 == 2) {
                        e38.f(k5Var.a).k(321, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.z0();
                mta mtaVar = sessionsActivity.a;
                if (mtaVar != null) {
                    mtaVar.f();
                    return;
                }
                return;
            case 22:
                c4b c4bVar = (c4b) this.c;
                int i19 = this.b;
                if (c4bVar.getUserConfig().o()) {
                    if (c4bVar.R.f()) {
                        if (i19 >= 0) {
                            str2 = "resume";
                        } else {
                            str2 = "foreground";
                        }
                        TL_account.inputSimBindDiagnosticEvent j = c4bVar.j(str2);
                        if (i19 >= 0) {
                            j.background_seconds = Math.min(31536000, i19);
                            j.flags |= 4;
                        }
                        if (c4bVar.currentAccount == mfe.w0 && !c4bVar.a) {
                            j.ui_event = "main_shown";
                        }
                        c4bVar.R.a(j);
                    }
                    if (c4bVar.x && i19 >= 0) {
                        boolean r = c4bVar.r();
                        boolean z4 = c4bVar.a;
                        if (r) {
                            if (z4 || c4bVar.p()) {
                                z3 = true;
                            }
                            c4bVar.d("resume", z3);
                            return;
                        } else if (!z4 && !c4bVar.p()) {
                            c4bVar.y();
                            return;
                        } else {
                            c4bVar.u(null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 23:
                z7b z7bVar = (z7b) this.c;
                int i20 = this.b;
                za zaVar2 = z7bVar.a;
                if (zaVar2 != null) {
                    zaVar2.k1(new qi(z7bVar, i20, (byte) 21));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((sgb) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                e38.f(this.b).k(222, Boolean.FALSE);
                ((umb) this.c).i();
                return;
            case 26:
                npb npbVar = (npb) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = npbVar.g;
                npbVar.u(arrayList3);
                c21 c21Var = npbVar.J;
                Collections.sort(arrayList3, c21Var);
                ArrayList arrayList4 = npbVar.h;
                npbVar.u(arrayList4);
                Collections.sort(arrayList4, c21Var);
                e38.f(i21).k(334, new Object[0]);
                return;
            case 27:
                lvb lvbVar = (lvb) this.c;
                int i22 = this.b;
                int i23 = lvbVar.c;
                lvbVar.k();
                lvbVar.b2 = false;
                urb urbVar = lvbVar.O1;
                File file = urbVar.O0;
                if (file != null) {
                    file.delete();
                    urbVar = lvbVar.O1;
                    urbVar.O0 = null;
                }
                lvbVar.W(urbVar, true);
                CharSequence[] charSequenceArr = {lvbVar.g1.getText()};
                if (kq7.w1(i23).s5()) {
                    arrayList = q57.e0(i23).Z(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {lvbVar.O1.C0};
                if (kq7.w1(i23).s5()) {
                    arrayList2 = q57.e0(i23).Z(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                urb urbVar2 = lvbVar.O1;
                if (TextUtils.equals(urbVar2.C0, charSequenceArr[0]) && q57.N(arrayList, arrayList2)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                urbVar2.k = z2;
                lvbVar.O1.C0 = new SpannableString(lvbVar.g1.getText());
                lvbVar.y();
                lvbVar.x();
                urb urbVar3 = lvbVar.O1;
                if (urbVar3 != null && urbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                lvbVar.S1 = i2;
                lvbVar.O1 = (urb) lvbVar.L1.get(i22);
                lvbVar.N(0, 1);
                lvbVar.M(0, 1);
                lvbVar.h1.b.j3.O(false);
                lvbVar.g1.setText(lvbVar.O1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                l8e l8eVar = (l8e) this.c;
                int i24 = this.b;
                l8eVar.V0();
                l8eVar.a2 = i24;
                a8e.L0(l8eVar.Z1);
                l8eVar.W0();
                return;
        }
    }

    public xr7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
