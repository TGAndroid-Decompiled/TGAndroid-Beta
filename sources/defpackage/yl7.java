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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;
public final class yl7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public yl7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        bn8 bn8Var;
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
                ((ta) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((oo1) this.c).a(this.b);
                return;
            case 2:
                int i4 = this.b;
                xu7 xu7Var = (xu7) ((ap0) this.c).c;
                xu7Var.b[i4].A = true;
                xu7Var.y1(i4, true);
                if (i4 == 0) {
                    xu7Var.x1();
                    return;
                }
                return;
            case 3:
                rv7.a(this.b, (d3c) this.c);
                return;
            case 4:
                yv7 yv7Var = (yv7) this.c;
                yv7Var.K = this.b;
                xa xaVar = yv7Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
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
                ((l08) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((a48) this.c).B0(this.b);
                return;
            case 8:
                int i6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", t9f.h(i6).n);
                ((lr5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                int i8 = i7 + 1;
                if (i8 < 6 && (bn8Var = photoViewer.i0) != null) {
                    bn8Var.invalidate();
                    nm.i3(new yl7(photoViewer, i8, (byte) 9), 100L);
                    return;
                }
                return;
            case 10:
                qn8 qn8Var = (qn8) this.c;
                int i9 = this.b;
                pm8 pm8Var = qn8Var.a;
                TextView textView = pm8Var.e;
                ub ubVar = pm8Var.h;
                RadialProgressView radialProgressView = pm8Var.n;
                TextView textView2 = pm8Var.d;
                textView.setVisibility(8);
                pm8Var.f.setVisibility(8);
                LinearLayout linearLayout = pm8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new pn8(qn8Var, (byte) 0));
                }
                if (ubVar.getAlpha() == 1.0f) {
                    ubVar.animate().cancel();
                    ubVar.animate().alpha(0.0f).setDuration(150L).setListener(new pn8(qn8Var, (byte) 1));
                }
                if (i9 != 2) {
                    if (i9 != 5) {
                        if (i9 != 150) {
                            if (i9 != 100) {
                                if (i9 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(fj6.M0(2131742142, null));
                                return;
                            }
                        }
                        textView2.setText(fj6.M0(2131742143, null));
                        textView.setText(fj6.M0(2131742141, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new cr6(qn8Var, (byte) 24));
                        return;
                    }
                    textView2.setText(fj6.M0(2131742145, null));
                    return;
                }
                textView2.setText(fj6.M0(2131742144, null));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.o7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                alertDialog$Builder.a.V = fj6.M0(2131746178, null);
                alertDialog$Builder.a.X = fj6.M0(2131746179, null);
                alertDialog$Builder.j(fj6.M0(2131751521, null), new oi(profileActivity, i10, (byte) 20));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                y19 y19Var = (y19) this.c;
                int i11 = this.b;
                y19Var.h.e.getNotificationCenter().n(y19Var.h.e, 110);
                ProfileActivity profileActivity2 = y19Var.h.e;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().A4(0L, "PREMIUM_GRACE");
                    f21.u(y19Var.getContext(), (String) y19Var.h.e.getMessagesController().r4.G2.g);
                } else {
                    mk7 messagesController = profileActivity2.getMessagesController();
                    if (i11 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.A4(0L, str);
                }
                y19Var.h.e.getNotificationCenter().b(y19Var.h.e, 110);
                y19Var.h.e.w4(false, false);
                return;
            case 13:
                d59 d59Var = (d59) this.c;
                int i12 = this.b;
                d59Var.getClass();
                MediaController x = MediaController.x();
                dc7 dc7Var = x.y0;
                if (dc7Var == null) {
                    z = -1;
                } else {
                    z = x.z(dc7Var);
                }
                ReentrantLock reentrantLock = d59Var.a;
                reentrantLock.lock();
                try {
                    if (d59Var.h == i12 && z >= 0) {
                        d59Var.i = z / 1000.0d;
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 14:
                w79 w79Var = (w79) this.c;
                int i13 = this.b;
                nm.x1(w79Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = w79Var.a;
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
                PushListenerController.lambda$processRemoteMessage$2(this.b, (d2d) this.c);
                return;
            case 16:
                hc9 hc9Var = (hc9) this.c;
                int i14 = this.b;
                hc9Var.X0 = false;
                if (hc9Var.Y0) {
                    hc9Var.y(true);
                    return;
                }
                hc9Var.c1 = i14;
                hc9Var.E();
                hc9Var.t();
                return;
            case 17:
                int i15 = this.b;
                od6 od6Var = ((jf9) this.c).e;
                try {
                    if (od6Var.getLayout().getLineForOffset(i15) == 0) {
                        od6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 18:
                wo9 wo9Var = (wo9) this.c;
                int i16 = this.b;
                zo9 zo9Var = wo9Var.f;
                if (wo9Var.c && zo9Var.I != null && zo9Var.a != null) {
                    wo9Var.d = true;
                    wo9Var.a.m(false);
                    try {
                        wo9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    xo9 xo9Var = zo9Var.I;
                    nm0 nm0Var = zo9Var.a;
                    fs9 fs9Var = ((xr9) xo9Var).a;
                    fs9Var.t3(false);
                    fs9Var.s3.h0(new cs9(fs9Var, nm0Var, i16), wo9Var);
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                hy9 hy9Var = ((yx9) this.c).X;
                if (hy9Var != null && hy9Var.v != (i = ((i17 % 360) + 360) % 360)) {
                    hy9Var.v = i;
                    hy9Var.C();
                    return;
                }
                return;
            case 20:
                int i18 = this.b;
                j5 j5Var = (j5) this.c;
                try {
                    if (i18 == 1) {
                        ex7.e().k(302, 1, fj6.M0(2131743248, null));
                    } else if (i18 == 2) {
                        ex7.f(j5Var.a).k(321, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.z0();
                n82 n82Var = sessionsActivity.a;
                if (n82Var != null) {
                    n82Var.f();
                    return;
                }
                return;
            case 22:
                yua yuaVar = (yua) this.c;
                int i19 = this.b;
                if (yuaVar.getUserConfig().o()) {
                    if (yuaVar.R.f()) {
                        if (i19 >= 0) {
                            str2 = "resume";
                        } else {
                            str2 = "foreground";
                        }
                        eac j = yuaVar.j(str2);
                        if (i19 >= 0) {
                            j.background_seconds = Math.min(31536000, i19);
                            j.flags |= 4;
                        }
                        if (yuaVar.currentAccount == t9f.w0 && !yuaVar.a) {
                            j.ui_event = "main_shown";
                        }
                        yuaVar.R.a(j);
                    }
                    if (yuaVar.x && i19 >= 0) {
                        boolean r = yuaVar.r();
                        boolean z4 = yuaVar.a;
                        if (r) {
                            if (z4 || yuaVar.p()) {
                                z3 = true;
                            }
                            yuaVar.d("resume", z3);
                            return;
                        } else if (!z4 && !yuaVar.p()) {
                            yuaVar.y();
                            return;
                        } else {
                            yuaVar.u(null);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 23:
                sya syaVar = (sya) this.c;
                int i20 = this.b;
                xa xaVar2 = syaVar.a;
                if (xaVar2 != null) {
                    xaVar2.k1(new oi(syaVar, i20, (byte) 21));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((h7b) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                ex7.f(this.b).k(222, Boolean.FALSE);
                ((fdb) this.c).i();
                return;
            case 26:
                xfb xfbVar = (xfb) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = xfbVar.g;
                xfbVar.u(arrayList3);
                b11 b11Var = xfbVar.J;
                Collections.sort(arrayList3, b11Var);
                ArrayList arrayList4 = xfbVar.h;
                xfbVar.u(arrayList4);
                Collections.sort(arrayList4, b11Var);
                ex7.f(i21).k(334, new Object[0]);
                return;
            case 27:
                rlb rlbVar = (rlb) this.c;
                int i22 = this.b;
                int i23 = rlbVar.c;
                rlbVar.k();
                rlbVar.b2 = false;
                fib fibVar = rlbVar.O1;
                File file = fibVar.O0;
                if (file != null) {
                    file.delete();
                    fibVar = rlbVar.O1;
                    fibVar.O0 = null;
                }
                rlbVar.W(fibVar, true);
                CharSequence[] charSequenceArr = {rlbVar.g1.getText()};
                if (mk7.w1(i23).q5()) {
                    arrayList = zz6.e0(i23).Z(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {rlbVar.O1.C0};
                if (mk7.w1(i23).q5()) {
                    arrayList2 = zz6.e0(i23).Z(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                fib fibVar2 = rlbVar.O1;
                if (TextUtils.equals(fibVar2.C0, charSequenceArr[0]) && zz6.N(arrayList, arrayList2)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                fibVar2.k = z2;
                rlbVar.O1.C0 = new SpannableString(rlbVar.g1.getText());
                rlbVar.y();
                rlbVar.x();
                fib fibVar3 = rlbVar.O1;
                if (fibVar3 != null && fibVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                rlbVar.S1 = i2;
                rlbVar.O1 = (fib) rlbVar.L1.get(i22);
                rlbVar.N(0, 1);
                rlbVar.M(0, 1);
                rlbVar.h1.b.j3.O(false);
                rlbVar.g1.setText(rlbVar.O1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                ske skeVar = (ske) this.c;
                int i24 = this.b;
                xa xaVar3 = skeVar.a;
                if (xaVar3 != null) {
                    xaVar3.k1(new oi(skeVar, i24, (byte) 23));
                    return;
                }
                return;
        }
    }

    public yl7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
