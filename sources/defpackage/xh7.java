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
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.PushListenerController;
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
public final class xh7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public xh7(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override
    public final void run() {
        zk8 zk8Var;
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
                int i4 = this.b;
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = (TL_account.TL_webBrowserSettings) this.c;
                try {
                    SQLiteDatabase sQLiteDatabase = ml7.a0(i4).b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.executeFast("DELETE FROM web_browser_settings").stepThis().dispose();
                        if (tL_webBrowserSettings != null) {
                            SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("INSERT INTO web_browser_settings VALUES(?)");
                            executeFast.requery();
                            executeFast.bindTlObject(1, tL_webBrowserSettings);
                            executeFast.step();
                            executeFast.dispose();
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 1:
                ((va) this.c).a(Integer.valueOf(this.b));
                return;
            case 2:
                ((oo1) this.c).a(this.b);
                return;
            case 3:
                int i5 = this.b;
                zs7 zs7Var = (zs7) ((jo0) this.c).c;
                zs7Var.b[i5].z = true;
                zs7Var.s1(i5, true);
                if (i5 == 0) {
                    zs7Var.r1();
                    return;
                }
                return;
            case 4:
                qt7.a(this.b, (TL_feed.FeedSettings) this.c);
                return;
            case 5:
                xt7 xt7Var = (xt7) this.c;
                xt7Var.H = this.b;
                za zaVar = xt7Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    return;
                }
                return;
            case 6:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.c;
                int i6 = this.b;
                notificationsSettingsActivity.W = true;
                notificationsSettingsActivity.c.g(i6);
                return;
            case 7:
                ((ky7) this.c).a(Integer.valueOf(this.b));
                return;
            case 8:
                ((g18) this.c).A0(this.b);
                return;
            case 9:
                int i7 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", njc.h(i7).n);
                ((jq5) this.c).getLastFragment().presentFragment(new ProfileActivity(bundle, null));
                return;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                int i8 = this.b;
                Drawable[] drawableArr = PhotoViewer.f9;
                int i9 = i8 + 1;
                if (i9 < 6 && (zk8Var = photoViewer.f0) != null) {
                    zk8Var.invalidate();
                    bm.g3(new xh7(photoViewer, i9, (byte) 10), 100L);
                    return;
                }
                return;
            case 11:
                ol8 ol8Var = (ol8) this.c;
                int i10 = this.b;
                lk8 lk8Var = ol8Var.a;
                TextView textView = lk8Var.e;
                wb wbVar = lk8Var.h;
                RadialProgressView radialProgressView = lk8Var.n;
                TextView textView2 = lk8Var.d;
                textView.setVisibility(8);
                lk8Var.f.setVisibility(8);
                LinearLayout linearLayout = lk8Var.c;
                if (linearLayout.getVisibility() == 8) {
                    linearLayout.setVisibility(0);
                    linearLayout.animate().cancel();
                    linearLayout.animate().alpha(1.0f).setDuration(150L).start();
                }
                if (radialProgressView.getAlpha() == 1.0f) {
                    radialProgressView.animate().cancel();
                    radialProgressView.animate().alpha(0.0f).setDuration(150L).setListener(new nl8(ol8Var, (byte) 0));
                }
                if (wbVar.getAlpha() == 1.0f) {
                    wbVar.animate().cancel();
                    wbVar.animate().alpha(0.0f).setDuration(150L).setListener(new nl8(ol8Var, (byte) 1));
                }
                if (i10 != 2) {
                    if (i10 != 5) {
                        if (i10 != 150) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    return;
                                }
                            } else {
                                textView2.setText(kh6.M0(2131742322, null));
                                return;
                            }
                        }
                        textView2.setText(kh6.M0(2131742323, null));
                        textView.setText(kh6.M0(2131742321, null));
                        textView.setVisibility(0);
                        textView.setOnClickListener(new sc7(ol8Var, (byte) 20));
                        return;
                    }
                    textView2.setText(kh6.M0(2131742325, null));
                    return;
                }
                textView2.setText(kh6.M0(2131742324, null));
                return;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                int i11 = this.b;
                RectF rectF = ProfileActivity.s7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                alertDialog$Builder.a.S = kh6.M0(2131746313, null);
                alertDialog$Builder.a.U = kh6.M0(2131746314, null);
                alertDialog$Builder.j(kh6.M0(2131751556, null), new qh(profileActivity, i11, (byte) 19));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 13:
                c09 c09Var = (c09) this.c;
                int i12 = this.b;
                c09Var.h.f.getNotificationCenter().n(c09Var.h.f, 110);
                ProfileActivity profileActivity2 = c09Var.h.f;
                if (i12 == 2) {
                    profileActivity2.getMessagesController().w4(0L, "PREMIUM_GRACE");
                    v11.u(c09Var.getContext(), c09Var.h.f.getMessagesController().n4.z2.f);
                } else {
                    xi7 messagesController = profileActivity2.getMessagesController();
                    if (i12 == 0) {
                        str = "VALIDATE_PHONE_NUMBER";
                    } else {
                        str = "VALIDATE_PASSWORD";
                    }
                    messagesController.w4(0L, str);
                }
                c09Var.h.f.getNotificationCenter().b(c09Var.h.f, 110);
                c09Var.h.f.j4(false, false);
                return;
            case 14:
                z59 z59Var = (z59) this.c;
                int i13 = this.b;
                bm.w1(z59Var.d.findFocus());
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr = z59Var.a;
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
                ha9 ha9Var = (ha9) this.c;
                int i14 = this.b;
                ha9Var.W0 = false;
                if (ha9Var.X0) {
                    ha9Var.y(true);
                    return;
                }
                ha9Var.b1 = i14;
                ha9Var.E();
                ha9Var.t();
                return;
            case 17:
                int i15 = this.b;
                ic6 ic6Var = ((nd9) this.c).e;
                try {
                    if (ic6Var.getLayout().getLineForOffset(i15) == 0) {
                        ic6Var.getEditableText().insert(i15, "\n");
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 18:
                ym9 ym9Var = (ym9) this.c;
                int i16 = this.b;
                bn9 bn9Var = ym9Var.f;
                if (ym9Var.c && bn9Var.F != null && bn9Var.a != null) {
                    ym9Var.d = true;
                    ym9Var.a.n(false);
                    try {
                        ym9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    zm9 zm9Var = bn9Var.F;
                    vl0 vl0Var = bn9Var.a;
                    jq9 jq9Var = ((bq9) zm9Var).a;
                    jq9Var.r3(false);
                    jq9Var.q3.H(new gq9(jq9Var, vl0Var, i16), ym9Var);
                    return;
                }
                return;
            case 19:
                int i17 = this.b;
                fw9 fw9Var = ((vv9) this.c).N;
                if (fw9Var != null && fw9Var.s != (i = ((i17 % 360) + 360) % 360)) {
                    fw9Var.s = i;
                    fw9Var.v();
                    return;
                }
                return;
            case 20:
                int i18 = this.b;
                k5 k5Var = (k5) this.c;
                try {
                    if (i18 == 1) {
                        dv7.e().k(298, 1, kh6.M0(2131743421, null));
                    } else if (i18 == 2) {
                        dv7.f(k5Var.a).k(317, 6);
                    } else {
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.f.remove(this.b);
                sessionsActivity.r0();
                xia xiaVar = sessionsActivity.a;
                if (xiaVar != null) {
                    xiaVar.f();
                    return;
                }
                return;
            case 22:
                ota otaVar = (ota) this.c;
                int i19 = this.b;
                qta qtaVar = otaVar.a;
                if (otaVar.getUserConfig().o() && qtaVar.e()) {
                    if (i19 < 0) {
                        str2 = "foreground";
                    } else {
                        str2 = "resume";
                    }
                    TL_account.inputSimBindDiagnosticEvent a = otaVar.a(str2);
                    if (i19 >= 0) {
                        a.background_seconds = Math.min(31536000, i19);
                        a.flags |= 4;
                    }
                    if (otaVar.currentAccount == njc.t0) {
                        a.ui_event = "main_shown";
                    }
                    if (!qtaVar.g && qtaVar.e()) {
                        qtaVar.c(a);
                        qtaVar.j();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                fxa fxaVar = (fxa) this.c;
                int i20 = this.b;
                za zaVar2 = fxaVar.a;
                if (zaVar2 != null) {
                    zaVar2.j1(new qh(fxaVar, i20, (byte) 20));
                    return;
                }
                return;
            case 24:
                ConnectionsManager.getInstance(((s5b) this.c).a).cancelRequest(this.b, true);
                return;
            case 25:
                dv7.f(this.b).k(219, Boolean.FALSE);
                ((wbb) this.c).i();
                return;
            case 26:
                reb rebVar = (reb) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = rebVar.g;
                rebVar.u(arrayList3);
                s01 s01Var = rebVar.J;
                Collections.sort(arrayList3, s01Var);
                ArrayList arrayList4 = rebVar.h;
                rebVar.u(arrayList4);
                Collections.sort(arrayList4, s01Var);
                dv7.f(i21).k(330, new Object[0]);
                return;
            case 27:
                gkb gkbVar = (gkb) this.c;
                int i22 = this.b;
                int i23 = gkbVar.c;
                gkbVar.k();
                gkbVar.Y1 = false;
                pgb pgbVar = gkbVar.L1;
                File file = pgbVar.O0;
                if (file != null) {
                    file.delete();
                    pgbVar = gkbVar.L1;
                    pgbVar.O0 = null;
                }
                gkbVar.W(pgbVar, true);
                CharSequence[] charSequenceArr = {gkbVar.d1.getText()};
                if (xi7.s1(i23).m5()) {
                    arrayList = dy6.d0(i23).Y(charSequenceArr, true, true);
                } else {
                    arrayList = new ArrayList();
                }
                CharSequence[] charSequenceArr2 = {gkbVar.L1.C0};
                if (xi7.s1(i23).m5()) {
                    arrayList2 = dy6.d0(i23).Y(charSequenceArr2, true, true);
                } else {
                    arrayList2 = new ArrayList();
                }
                pgb pgbVar2 = gkbVar.L1;
                if (TextUtils.equals(pgbVar2.C0, charSequenceArr[0]) && dy6.M(arrayList, arrayList2)) {
                    z = false;
                } else {
                    z = true;
                }
                pgbVar2.k = z;
                gkbVar.L1.C0 = new SpannableString(gkbVar.d1.getText());
                gkbVar.y();
                gkbVar.x();
                pgb pgbVar3 = gkbVar.L1;
                if (pgbVar3 != null && pgbVar3.K) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                gkbVar.P1 = i2;
                gkbVar.L1 = (pgb) gkbVar.I1.get(i22);
                gkbVar.N(0, 1);
                gkbVar.M(0, 1);
                gkbVar.e1.b.h3.O(false);
                gkbVar.d1.setText(gkbVar.L1.C0);
                return;
            case 28:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
            default:
                ncc nccVar = (ncc) this.c;
                int i24 = this.b;
                nccVar.U0();
                nccVar.X1 = i24;
                dcc.K0(nccVar.W1);
                nccVar.V0();
                return;
        }
    }

    public xh7(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
