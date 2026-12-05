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
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.webrtc.SurfaceTextureHelper;
public final class yi7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public yi7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        kj8 kj8Var;
        String str;
        int i;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        int i2;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ((sa) this.c).a(Integer.valueOf(this.b));
                return;
            case 1:
                ((do1) this.c).a(this.b);
                return;
            case 2:
                int i4 = this.b;
                lr7 lr7Var = (lr7) ((zn0) this.c).c;
                lr7Var.b[i4].z = true;
                lr7Var.n1(i4, true);
                if (i4 == 0) {
                    lr7Var.m1();
                    return;
                }
                return;
            case 3:
                es7.a(this.b, (TL_feed.FeedSettings) this.c);
                return;
            case 4:
                ls7 ls7Var = (ls7) this.c;
                ls7Var.I = this.b;
                wa waVar = ls7Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
            case 5:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i5 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i5);
                return;
            case 6:
                ((yw7) this.c).a(Integer.valueOf(this.b));
                return;
            case 7:
                ((uz7) this.c).A0(this.b);
                return;
            case 8:
                int i6 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", nic.h(i6).n);
                ((zo5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i7 = this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                int i8 = i7 + 1;
                if (i8 < 6 && (kj8Var = photoViewer.f0) != null) {
                    kj8Var.invalidate();
                    pl.f3(new yi7(photoViewer, i8, (byte) 9), 100L);
                    return;
                }
                return;
            case 10:
                ak8 ak8Var = (ak8) this.c;
                int i9 = this.b;
                xi8 xi8Var = ak8Var.a;
                TextView textView = xi8Var.e;
                tb tbVar = xi8Var.h;
                RadialProgressView radialProgressView = xi8Var.n;
                TextView textView2 = xi8Var.d;
                textView.setVisibility(8);
                xi8Var.f.setVisibility(8);
                LinearLayout linearLayout = xi8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new zj8(ak8Var, (byte) 0));
                }
                if (tbVar.getAlpha() == 1.0f) {
                    tbVar.animate().cancel();
                    tbVar.animate().alpha(0.0f).setDuration(150L).setListener(new zj8(ak8Var, (byte) 1));
                }
                if (i9 != 2) {
                    if (i9 != 5) {
                        if (i9 != 150) {
                            if (i9 != 100) {
                                if (i9 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(ag6.M0(2131742330, null));
                                return;
                            }
                        }
                        textView2.setText(ag6.M0(2131742331, null));
                        textView.setText(ag6.M0(2131742329, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new is7(ak8Var, (byte) 18));
                        return;
                    }
                    textView2.setText(ag6.M0(2131742333, null));
                    return;
                }
                textView2.setText(ag6.M0(2131742332, null));
                return;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i10 = this.b;
                RectF rectF = ProfileActivity.a7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = ag6.M0(2131746321, null);
                alertDialog$Builder.a.U = ag6.M0(2131746322, null);
                alertDialog$Builder.j(ag6.M0(2131751555, null), new eh(profileActivity, i10, (byte) 19));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 12:
                ly8 ly8Var = (ly8) this.c;
                int i11 = this.b;
                ly8Var.h.e.getNotificationCenter().n(ly8Var.h.e, 110);
                ProfileActivity profileActivity2 = ly8Var.h.e;
                if (i11 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    l11.u(ly8Var.getContext(), ly8Var.h.e.getMessagesController().n4.z2.f);
                } else {
                    kh7 messagesController = profileActivity2.getMessagesController();
                    if (i11 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.w4(0L, str);
                }
                ly8Var.h.e.getNotificationCenter().b(ly8Var.h.e, 110);
                ly8Var.h.e.Z3(false, false);
                return;
            case 13:
                h49 h49Var = (h49) this.c;
                int i12 = this.b;
                pl.v1(h49Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = h49Var.a;
                    if (i3 < editTextBoldCursorArr.length) {
                        if (i3 != 0 && ((i12 != 3 || i3 != 4) && ((i12 != 2 || (i3 != 4 && i3 != 1)) && (i12 != 1 || (i3 != 1 && i3 != 2 && i3 != 3))))) {
                            editTextBoldCursorArr[i3].setText((CharSequence) null);
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
                break;
            case 14:
                PushListenerController.lambda$processRemoteMessage$2(this.b, (TLRPC.TL_updates) this.c);
                return;
            case 15:
                t89 t89Var = (t89) this.c;
                int i13 = this.b;
                t89Var.W0 = false;
                if (t89Var.X0) {
                    t89Var.y(true);
                    return;
                }
                t89Var.b1 = i13;
                t89Var.E();
                t89Var.t();
                return;
            case 16:
                int i14 = this.b;
                ya6 ya6Var = ((zb9) this.c).e;
                try {
                    if (ya6Var.getLayout().getLineForOffset(i14) == 0) {
                        ya6Var.getEditableText().insert(i14, "\n");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 17:
                tl9 tl9Var = (tl9) this.c;
                int i15 = this.b;
                wl9 wl9Var = tl9Var.f;
                if (tl9Var.c && wl9Var.F != null && wl9Var.a != null) {
                    tl9Var.d = true;
                    tl9Var.a.m(false);
                    try {
                        tl9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ul9 ul9Var = wl9Var.F;
                    kl0 kl0Var = wl9Var.a;
                    dp9 dp9Var = ((vo9) ul9Var).a;
                    dp9Var.q3(false);
                    dp9Var.p3.H(new ap9(dp9Var, kl0Var, i15), tl9Var);
                    return;
                }
                return;
            case 18:
                int i16 = this.b;
                yu9 yu9Var = ((ou9) this.c).N;
                if (yu9Var != null && yu9Var.s != (i = ((i16 % 360) + 360) % 360)) {
                    yu9Var.s = i;
                    yu9Var.v();
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i17 == 1) {
                        rt7.e().k(298, 1, ag6.M0(2131743429, null));
                    } else if (i17 == 2) {
                        rt7.f(k5Var.a).k(317, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 20:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.r0();
                rha rhaVar = sessionsActivity.a;
                if (rhaVar != null) {
                    rhaVar.f();
                    return;
                }
                return;
            case 21:
                esa esaVar = (esa) this.c;
                int i18 = this.b;
                gsa gsaVar = esaVar.a;
                if (esaVar.getUserConfig().o() && gsaVar.e()) {
                    if (i18 < 0) {
                        str2 = "foreground";
                    } else {
                        str2 = "resume";
                    }
                    TL_account.inputSimBindDiagnosticEvent a = esaVar.a(str2);
                    if (i18 >= 0) {
                        a.background_seconds = Math.min(31536000, i18);
                        a.flags |= 4;
                    }
                    if (esaVar.currentAccount == nic.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!gsaVar.g && gsaVar.e()) {
                        gsaVar.c(a);
                        gsaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                bwa bwaVar = (bwa) this.c;
                int i19 = this.b;
                wa waVar2 = bwaVar.a;
                if (waVar2 != null) {
                    waVar2.i1(new eh(bwaVar, i19, (byte) 20));
                    return;
                }
                return;
            case 23:
                ConnectionsManager.getInstance(((o4b) this.c).a).cancelRequest(this.b, true);
                return;
            case 24:
                rt7.f(this.b).k(219, Boolean.FALSE);
                ((sab) this.c).i();
                return;
            case 25:
                mdb mdbVar = (mdb) this.c;
                int i20 = this.b;
                ArrayList arrayList3 = mdbVar.g;
                mdbVar.u(arrayList3);
                i01 i01Var = mdbVar.J;
                Collections.sort(arrayList3, i01Var);
                ArrayList arrayList4 = mdbVar.h;
                mdbVar.u(arrayList4);
                Collections.sort(arrayList4, i01Var);
                rt7.f(i20).k(330, new Object[0]);
                return;
            case 26:
                bjb bjbVar = (bjb) this.c;
                int i21 = this.b;
                int i22 = bjbVar.c;
                bjbVar.k();
                bjbVar.Y1 = false;
                lfb lfbVar = bjbVar.L1;
                File file = lfbVar.O0;
                if (file != null) {
                    file.delete();
                    lfbVar = bjbVar.L1;
                    lfbVar.O0 = null;
                }
                bjbVar.W(lfbVar, true);
                CharSequence[] charSequenceArr = {bjbVar.d1.getText()};
                if (kh7.s1(i22).m5()) {
                    arrayList = sw6.d0(i22).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {bjbVar.L1.C0};
                if (kh7.s1(i22).m5()) {
                    arrayList2 = sw6.d0(i22).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                lfb lfbVar2 = bjbVar.L1;
                if (TextUtils.equals(lfbVar2.C0, charSequenceArr[0]) && sw6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                lfbVar2.k = z;
                bjbVar.L1.C0 = new SpannableString(bjbVar.d1.getText());
                bjbVar.y();
                bjbVar.x();
                lfb lfbVar3 = bjbVar.L1;
                if (lfbVar3 != null && lfbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                bjbVar.P1 = i2;
                bjbVar.L1 = (lfb) bjbVar.I1.get(i21);
                bjbVar.N(0, 1);
                bjbVar.M(0, 1);
                bjbVar.e1.b.g3.O(false);
                bjbVar.d1.setText(bjbVar.L1.C0);
                return;
            case 27:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            case 28:
                nbc nbcVar = (nbc) this.c;
                int i23 = this.b;
                nbcVar.U0();
                nbcVar.X1 = i23;
                dbc.K0(nbcVar.W1);
                nbcVar.V0();
                return;
            default:
                Utilities.u(this.b + 1, (fkc[]) this.c);
                return;
        }
    }

    public yi7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
