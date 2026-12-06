package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public class za2 extends e implements hs5, ut7 {
    public TLRPC.TL_chatBannedRights A0;
    public TLRPC.TL_chatBannedRights B0;
    public final long C0;
    public TLRPC.User D0;
    public LinearLayout E;
    public TLRPC.UserFull E0;
    public EditTextBoldCursor F;
    public boolean F0;
    public LinearLayout G;
    public boolean G0;
    public xja H;
    public boolean H0;
    public ksb I;
    public boolean I0;
    public ksb J;
    public boolean J0;
    public ksb K;
    public boolean K0;
    public ksb L;
    public TLRPC.ChatReactions L0;
    public z98 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public ksb N;
    public boolean N0;
    public ksb O;
    public boolean O0;
    public ksb P;
    public boolean P0;
    public atb Q;
    public final ArrayList Q0;
    public ksb R;
    public final wa2 R0;
    public LinearLayout S;
    public d99 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public ksb U;
    public ksb V;
    public ksb W;
    public ksb X;
    public ksb Y;
    public ksb Z;
    public dta a;
    public ksb a0;
    public wd b;
    public ksb b0;
    public UndoView c;
    public xa2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public pc0 e;
    public iub e0;
    public e91 f;
    public ksb f0;
    public ksb g0;
    public AnimatorSet h;
    public up2 h0;
    public atb i0;
    public ksb j0;
    public atb k0;
    public ksb l0;
    public ksb m0;
    public RadialProgressView n;
    public ksb n0;
    public ksb o0;
    public ksb p0;
    public ksb q0;
    public final uc0 r;
    public ksb r0;
    public final is5 s;
    public atb s0;
    public atb t0;
    public ksb u0;
    public TLRPC.FileLocation v0;
    public tw3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public q5a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public za2(Bundle bundle) {
        super(bundle);
        int i;
        this.Q0 = new ArrayList();
        this.R0 = new wa2(this);
        this.r = new uc0((nvb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            if (M0 != null && se2.V(M0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new is5(i, true, true);
            return;
        }
        this.s = new is5(0, false, false);
    }

    public static ata Z(za2 za2Var) {
        return za2Var.simpleActionBar;
    }

    public static ata a0(za2 za2Var) {
        return za2Var.simpleActionBar;
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ti4 ti4Var = new ti4(10);
        ti4Var.a.setTypeface(ul.p1("fonts/num.otf"));
        ti4Var.f = svb.x0(null, svb.Ak, false);
        ti4Var.n = false;
        spannableStringBuilder.setSpan(ti4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String e0(TLRPC.User user) {
        String str = user.username;
        if (str != null) {
            return str;
        }
        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_username tL_username = arrayList.get(i);
            i++;
            TLRPC.TL_username tL_username2 = tL_username;
            if (tL_username2.active) {
                return tL_username2.username;
            }
        }
        return null;
    }

    @Override
    public final void I(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ul.e3(new fj1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.wj));
        hashSet.add(Integer.valueOf(svb.vj));
        hashSet.add(Integer.valueOf(svb.uj));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
    }

    public final boolean c0(boolean z) {
        tw3 tw3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        String str3 = "";
        if (this.C0 != 0) {
            TLRPC.UserFull userFull = this.E0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            tw3 tw3Var2 = this.w;
            if ((tw3Var2 != null && !this.D0.first_name.equals(tw3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fg6.M0(2131743323, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = fg6.M0(2131752957, null);
                    alertDialog$Builder.j(fg6.M0(2131754201, null), new ta2(this, (byte) 0));
                    alertDialog$Builder.g(fg6.M0(2131747255, null), new ta2(this, (byte) 1));
                    showDialog(wdVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && (str = chatFull.about) != null) {
            str3 = str;
        }
        if ((chatFull != null && se2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((tw3Var = this.w) != null && !this.x0.title.equals(tw3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = fg6.M0(2131743323, "UserRestrictionsApplyChanges");
                wd wdVar2 = alertDialog$Builder2.a;
                wdVar2.S = M02;
                if (this.J0) {
                    wdVar2.U = fg6.M0(2131752264, "ChannelSettingsChangedAlert");
                } else {
                    wdVar2.U = fg6.M0(2131749148, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(fg6.M0(2131754201, "ApplyTheme"), new ta2(this, (byte) 2));
                alertDialog$Builder2.g(fg6.M0(2131747255, "PassportDiscard"), new ta2(this, (byte) 3));
                showDialog(wdVar2);
            }
            return false;
        }
        return true;
    }

    @Override
    public final android.view.View createView(android.content.Context r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za2.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        String str;
        if (this.f0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().J2.f(-this.w0);
        if (arrayList != null && !arrayList.isEmpty()) {
            k97 k97Var = (k97) f10.g(1, arrayList);
            if (!TextUtils.isEmpty(k97Var.z)) {
                str = k97Var.z.toString();
            } else if (!TextUtils.isEmpty(k97Var.v)) {
                str = k97Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = fg6.M0(2131742392, null);
        }
        this.f0.u(fg6.M0(2131742398, null), str, false, 2131231933, true);
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za2.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dismissCurrentDialog() {
        if (this.s.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.s.c && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final void f0() {
        dj1 dj1Var = new dj1(-this.x0.id);
        dj1Var.m0 = this;
        presentFragment(dj1Var);
        qh7.s1(this.currentAccount).a4.edit().putInt("boostingappearance", qh7.s1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(wd wdVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, di1 di1Var) {
        wdVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        z86 z86Var = new z86(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        z86Var.m1(di1Var);
        z86Var.l1(tL_premium_boostsStatus, true);
        z86Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            z86Var.H2 = new kz1(this, M0, (byte) 24);
        }
        showDialog(z86Var);
    }

    @Override
    public final xj8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final q5a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xa2 xa2Var = this.c0;
        int i = svb.i6;
        arrayList.add(new swb(xa2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.c0, 4, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.u6));
        arrayList.add(new swb(this.c0, 0, new Class[]{ksb.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, svb.v6));
        arrayList.add(new swb(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.X, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        ksb ksbVar = this.V;
        if (ksbVar != null) {
            arrayList.add(new swb(ksbVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        }
        arrayList.add(new swb(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.Z, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.J, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.O, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.k6));
        arrayList.add(new swb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = svb.d6;
        arrayList.add(new swb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.e0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.e0, 4, new Class[]{iub.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.p7));
        arrayList.add(new swb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.P, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        ksb ksbVar2 = this.L;
        if (ksbVar2 != null) {
            arrayList.add(new swb(ksbVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        }
        ksb ksbVar3 = this.b0;
        if (ksbVar3 != null) {
            arrayList.add(new swb(ksbVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder U2;
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                U2 = ul.U2(fg6.M0(2131752239, "ChannelTopicsDiscussionForbidden"));
            } else {
                U2 = ul.U2(fg6.G(getMessagesController().n4.z1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            h41.b0(this).Q(2131624293, 36, U2).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        ?? eVar = new e(null);
        eVar.a = -this.w0;
        eVar.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        tp0 tp0Var = new tp0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = tp0Var;
        presentFragment((e) eVar);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = xg4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        xl3 xl3Var = new xl3(j);
        xl3Var.setCurrentAccount(i);
        xl3Var.E2 = new uf(xl3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(xl3Var);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        qh7.s1(this.currentAccount).Z2(j, j2, true, false, new ga2(this, (byte) 1));
    }

    public final void k0() {
        this.P0 = true;
        yt7 f = yt7.f(this.currentAccount);
        int i = qh7.w5;
        f.k(2, 2);
    }

    public final void l0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            qh7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new sa2(this, (byte) 2));
        }
        s0(false, true);
        pc0 pc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        pc0Var.n(null, null, this.r, obj);
        this.S0.I(0);
        this.c0.e.d();
    }

    public final void m0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new sa2(this, (byte) 0));
    }

    public final void n0() {
        boolean z;
        if (this.v0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.s.n(z, new ua2(this, (byte) 0), new o1(this, (byte) 18), 0);
        this.S0.I(0);
        this.S0.L(43);
        this.c0.e.d();
    }

    public final void o0() {
        tw3 tw3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.O0 && (tw3Var = this.w) != null) {
            if (tw3Var.a.length() == 0) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                ul.B3(this.w);
                return;
            }
            boolean z3 = true;
            this.O0 = true;
            String str3 = "";
            if (this.D0 != null) {
                TL_bots.setBotInfo setbotinfo = new TL_bots.setBotInfo();
                setbotinfo.bot = getMessagesController().q1(this.D0);
                setbotinfo.flags |= 4;
                setbotinfo.lang_code = "";
                if (!this.D0.first_name.equals(this.w.getText().toString())) {
                    setbotinfo.name = this.w.getText().toString();
                    setbotinfo.flags |= 8;
                }
                TLRPC.UserFull userFull = this.E0;
                if (userFull != null && (str2 = userFull.about) != null) {
                    str3 = str2;
                }
                EditTextBoldCursor editTextBoldCursor = this.F;
                if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                    setbotinfo.about = this.F.getText().toString();
                    setbotinfo.flags |= 1;
                }
                this.b = new wd(3, null, getParentActivity());
                this.b.setOnCancelListener(new ku0(this, getConnectionsManager().sendRequest(setbotinfo, new dm(this, setbotinfo, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!se2.T(this.x0) && (!this.K0 || this.F0)) {
                getMessagesController().R(getParentActivity(), this.w0, this, new ta2(this, (byte) 5), null);
            } else {
                if (this.y0 != null && se2.T(this.x0)) {
                    TLRPC.ChatFull chatFull = this.y0;
                    boolean z4 = chatFull.hidden_prehistory;
                    boolean z5 = this.K0;
                    if (z4 != z5) {
                        chatFull.hidden_prehistory = z5;
                        getMessagesController().q5(this.w0, this.K0);
                    }
                }
                if (this.s.g()) {
                    this.N0 = true;
                    wd wdVar = new wd(3, null, getParentActivity());
                    this.b = wdVar;
                    wdVar.setOnCancelListener(new gt0(this, (byte) 6));
                    this.b.show();
                    return;
                }
                if (!this.x0.title.equals(this.w.getText().toString())) {
                    getMessagesController().A(this.w0, this.w.getText().toString(), null);
                }
                TLRPC.ChatFull chatFull2 = this.y0;
                if (chatFull2 != null && (str = chatFull2.about) != null) {
                    str3 = str;
                }
                EditTextBoldCursor editTextBoldCursor2 = this.F;
                if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
                    qh7 messagesController = getMessagesController();
                    long j = this.w0;
                    String obj = this.F.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.y0;
                    messagesController.getClass();
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = messagesController.j1(-j);
                    tL_messages_editChatAbout.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new ua5(messagesController, chatFull3, obj, (byte) 20), 64);
                }
                boolean z6 = this.F0;
                TLRPC.Chat chat = this.x0;
                boolean z7 = chat.forum;
                if (z6 != z7 || this.H0 != chat.forum_tabs || this.I0 != chat.forum_sidebar) {
                    if (this.H0 != chat.forum_tabs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.I0 != chat.forum_sidebar) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z6 == z7) {
                        z3 = false;
                    }
                    getMessagesController().p5(this.w0, this.F0, this.H0, this.I0);
                    if (this.F0 && !this.H0 && (z3 || z)) {
                        List fragmentStack = getParentLayout().getFragmentStack();
                        for (int i = 0; i < fragmentStack.size(); i++) {
                            if ((fragmentStack.get(i) instanceof gw1) && ((gw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                                ((ActionBarLayout) getParentLayout()).a0(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.w0);
                                fp5 parentLayout = getParentLayout();
                                HashSet hashSet = l7c.s1;
                                ((ActionBarLayout) parentLayout).b(i, l7c.F0(getMessagesController(), getMessagesStorage(), bundle));
                            }
                        }
                    }
                    if (z || z2) {
                        v0(z);
                    }
                }
                finishFragment();
            }
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        tw3 tw3Var = this.w;
        if (tw3Var != null && tw3Var.e) {
            if (z) {
                tw3Var.m(true);
                return false;
            }
            return false;
        }
        return c0(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        is5 is5Var = this.s;
        if (is5Var != null) {
            is5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, yt7.V);
            getNotificationCenter().n(this, yt7.w5);
            getNotificationCenter().n(this, yt7.c5);
            getNotificationCenter().n(this, yt7.P3);
        } else {
            getNotificationCenter().n(this, yt7.G0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, yt7.F3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yt7.A1);
        getNotificationCenter().n(this, yt7.d1);
        tw3 tw3Var = this.w;
        if (tw3Var != null) {
            tw3Var.q();
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.setTranslationY(-i4);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        ArrayList arrayList = this.Q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jm) obj).n(null);
        }
        tw3 tw3Var = this.w;
        if (tw3Var != null) {
            tw3Var.u();
        }
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.s.i();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.s.j(i, strArr, iArr);
    }

    @Override
    public final void onResume() {
        super.onResume();
        tw3 tw3Var = this.w;
        if (tw3Var != null) {
            tw3Var.v();
            this.w.getEditText().requestFocus();
        }
        t0();
        ul.X2(getParentActivity(), this.classGuid);
        u0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                qwb.l(editTextBoldCursor, 30, svb.G6, null);
            }
            pc0 pc0Var = this.e;
            if (pc0Var != null) {
                pc0Var.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void p0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za2.p0():void");
    }

    public final void q0(TLRPC.ChatFull chatFull) {
        boolean z;
        jm jmVar;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            if (se2.T(chat) && !this.y0.hidden_prehistory) {
                z = false;
            } else {
                z = true;
            }
            this.K0 = z;
            this.L0 = this.y0.available_reactions;
            this.Q0.clear();
            ArrayList arrayList = this.Q0;
            TLRPC.Chat chat2 = this.x0;
            TLRPC.ChatFull chatFull2 = this.y0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && se2.V(chat2)) {
                TLRPC.ChatReactions chatReactions = chatFull2.available_reactions;
                if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                    ArrayList<TLRPC.Reaction> arrayList3 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Reaction reaction = arrayList3.get(i);
                        i++;
                        TLRPC.Reaction reaction2 = reaction;
                        if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(uic.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                jmVar = jm.l(uic.t0, jm.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            jmVar = jm.m(uic.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, jm.f());
                        } else {
                            jmVar = null;
                        }
                        if (jmVar != null) {
                            arrayList2.add(jmVar);
                            jmVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = yw6.d0(uic.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            jm l = jm.l(uic.t0, jm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().n4.N2.f && se2.V(this.x0)) {
                this.a0.setVisibility(0);
            }
        }
        d0();
    }

    public final void r0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        int i;
        TL_bots.BotInfo botInfo2;
        boolean z;
        TL_payments.starRefProgram starrefprogram;
        String format;
        TLRPC.User X1;
        this.E0 = userFull;
        if (userFull != null) {
            if (this.D0 == null) {
                long j = this.C0;
                if (j == 0) {
                    X1 = null;
                } else {
                    X1 = getMessagesController().X1(Long.valueOf(j));
                }
                this.D0 = X1;
            }
            ksb ksbVar = this.o0;
            int i2 = 0;
            if (ksbVar != null) {
                if (this.E0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                ksbVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    ksb ksbVar2 = this.o0;
                    if (userFull2.starref_program == null) {
                        format = fg6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    ksbVar2.w(format, false);
                }
            }
            ksb ksbVar3 = this.u0;
            if (ksbVar3 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                ksbVar3.setVisibility(i);
            }
            atb atbVar = this.t0;
            if (atbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                atbVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        is5 is5Var = this.s;
        if (is5Var != null) {
            is5Var.f = bundle.getString("path");
        }
    }

    public final void s0(boolean z, boolean z2) {
        if (this.n == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.h = animatorSet2;
            RadialProgressView radialProgressView = this.n;
            if (z) {
                radialProgressView.setVisibility(0);
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                RadialProgressView radialProgressView2 = this.n;
                Property property = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView2, property, 1.0f), ObjectAnimator.ofFloat(this.f, property, 1.0f));
            } else {
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, property2, 0.0f), ObjectAnimator.ofFloat(this.f, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new a8((byte) 16, this, z));
            this.h.start();
            return;
        }
        RadialProgressView radialProgressView3 = this.n;
        if (z) {
            radialProgressView3.setAlpha(1.0f);
            this.n.setVisibility(0);
            this.f.setAlpha(1.0f);
            this.f.setVisibility(0);
            return;
        }
        radialProgressView3.setAlpha(0.0f);
        this.n.setVisibility(4);
        this.f.setAlpha(0.0f);
        this.f.setVisibility(4);
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        is5 is5Var = this.s;
        if (is5Var != null && (str = is5Var.f) != null) {
            bundle.putString("path", str);
        }
        tw3 tw3Var = this.w;
        if (tw3Var != null) {
            String obj = tw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        ksb ksbVar;
        ksb ksbVar2;
        boolean z;
        qa8 qa8Var;
        int w0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        z98 z98Var = this.M;
        if (z98Var != null) {
            TLRPC.Chat chat = this.x0;
            ksb ksbVar3 = this.O;
            if ((ksbVar3 != null && ksbVar3.getVisibility() == 0) || (((ksbVar = this.R) != null && ksbVar.getVisibility() == 0) || ((se2.n0(this.x0) && se2.N(this.x0)) || ((ksbVar2 = this.N) != null && ksbVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = z98Var.n;
            int i4 = z98Var.a;
            nvb nvbVar = z98Var.d;
            if (chat != null) {
                z98Var.w = z;
                gh7 gh7Var = null;
                z98Var.r = new hsb(yx3.m(chat.title, svb.o2.getFontMetricsInt(), false, null, 0), 13.0f, ul.o());
                qa8 qa8Var2 = z98Var.x;
                if (qa8Var2 != null) {
                    qa8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = qa8.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    qa8Var = new qa8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    z98Var.x = qa8Var;
                } else {
                    if (se2.I(chat) >= 0) {
                        qa8 c = qa8.c(i4, se2.I(chat));
                        c.a = ul.M(11.0f);
                        c.d();
                        qa8Var = c;
                    } else {
                        qa8Var = null;
                    }
                    z98Var.x = qa8Var;
                }
                if (qa8Var != null) {
                    qa8Var.e(z98Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (nvbVar != null) {
                        o = nvbVar.b();
                    } else {
                        o = svb.I.o();
                    }
                    if (o && (tL_peerColorCollectible.flags & 1) != 0) {
                        i = tL_peerColorCollectible.dark_accent_color;
                    } else {
                        i = tL_peerColorCollectible.accent_color;
                    }
                    if (!o || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    if (arrayList.size() >= 2) {
                        i2 = arrayList.get(1).intValue() | (-16777216);
                    } else {
                        i2 = intValue;
                    }
                    if (arrayList.size() >= 3) {
                        i3 = arrayList.get(2).intValue() | (-16777216);
                    } else {
                        i3 = intValue;
                    }
                    z98Var.r.m(i);
                    paint.setColor(svb.r1(0.1f, i));
                    qa8 qa8Var3 = new qa8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    qa8Var3.a = ul.M(11.0f);
                    qa8Var3.d();
                    z98Var.y = qa8Var3;
                    qa8Var3.e(z98Var);
                    return;
                }
                int F = se2.F(chat);
                if (F < 7) {
                    int i7 = svb.r8[F];
                    z98Var.s = i7;
                    w0 = svb.w0(i7, nvbVar);
                } else {
                    hh7 hh7Var = qh7.s1(uic.t0).H3;
                    if (hh7Var != null) {
                        gh7Var = hh7Var.d(F);
                    }
                    if (gh7Var != null) {
                        z98Var.s = -1;
                        w0 = gh7Var.f();
                    } else {
                        int i8 = svb.r8[0];
                        z98Var.s = i8;
                        w0 = svb.w0(i8, nvbVar);
                    }
                }
                z98Var.r.m(w0);
                paint.setColor(svb.r1(0.1f, w0));
                qa8 a = qa8.a(i4, F);
                a.a = ul.M(11.0f);
                a.d();
                z98Var.y = a;
                a.e(z98Var);
            }
        }
    }

    public final void u0(boolean z, boolean z2) {
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        boolean z6;
        int i2;
        boolean z7;
        int i3;
        int i4;
        int i5;
        boolean z8;
        boolean z9;
        int i6;
        boolean z10;
        int i7;
        String str;
        int i8;
        boolean z11;
        boolean z12;
        float f;
        float f2;
        int i9;
        ksb ksbVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        ksb ksbVar2;
        ksb ksbVar3;
        boolean z13;
        ksb ksbVar4;
        ksb ksbVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        ksb ksbVar6;
        ksb ksbVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        ksb ksbVar8;
        ksb ksbVar9;
        ksb ksbVar10;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = se2.t0(this.x0);
        atb atbVar = this.Q;
        if (atbVar != null) {
            if (this.J == null && (((ksbVar8 = this.K) == null || ksbVar8.getVisibility() != 0) && (((ksbVar9 = this.O) == null || ksbVar9.getVisibility() != 0) && ((ksbVar10 = this.I) == null || ksbVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            atbVar.setVisibility(i13);
        }
        ksb ksbVar11 = this.Z;
        if (ksbVar11 != null) {
            if (se2.T(this.x0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            ksbVar11.setVisibility(i12);
        }
        ksb ksbVar12 = this.K;
        if (ksbVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 != null && (this.J0 || chatFull2.linked_chat_id != 0)) {
                ksbVar12.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(fg6.M0(2131751347, "Discussion"), fg6.M0(2131751339, "DiscussionInfoShort"), false, 2131232120, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = se2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        ksb ksbVar13 = this.K;
                        if (isEmpty) {
                            ksbVar13.u(fg6.M0(2131751347, "Discussion"), M03.title, false, 2131232120, true);
                        } else {
                            ksbVar13.u(fg6.M0(2131751347, "Discussion"), f10.i("@", K), false, 2131232120, true);
                        }
                    } else {
                        String K2 = se2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        ksb ksbVar14 = this.K;
                        if (isEmpty2) {
                            String M04 = fg6.M0(2131748627, "LinkedChannel");
                            String str4 = M03.title;
                            ksb ksbVar15 = this.R;
                            if (ksbVar15 != null && ksbVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            ksbVar14.u(M04, str4, false, 2131232096, z17);
                        } else {
                            String M05 = fg6.M0(2131748627, "LinkedChannel");
                            String i14 = f10.i("@", K2);
                            ksb ksbVar16 = this.R;
                            if (ksbVar16 != null && ksbVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            ksbVar14.u(M05, i14, false, 2131232096, z16);
                        }
                    }
                }
            } else {
                ksbVar12.setVisibility(8);
            }
        }
        ksb ksbVar17 = this.I;
        if (ksbVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                ksbVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                ksb ksbVar18 = this.I;
                if (z18) {
                    ksbVar18.q(fg6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    ksbVar18.q(fg6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                ksbVar17.setVisibility(8);
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.y0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = fg6.M0(2131743526, "TypeLocationGroupEdit");
                } else {
                    format = String.format(f10.k(new StringBuilder("https://"), getMessagesController().P2, "/%s"), se2.K(this.x0, false));
                }
                String str5 = format;
                ksb ksbVar19 = this.J;
                String M06 = fg6.M0(2131743527, "TypeLocationGroup");
                ksb ksbVar20 = this.O;
                if ((ksbVar20 != null && ksbVar20.getVisibility() == 0) || (((ksbVar6 = this.K) != null && ksbVar6.getVisibility() == 0) || ((ksbVar7 = this.R) != null && ksbVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                ksbVar19.u(M06, str5, false, 2131232096, z15);
            } else {
                boolean z19 = this.x0.noforwards;
                if (this.J0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743518;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743521;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743517;
                    }
                    M0 = fg6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743519;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743520;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743516;
                    }
                    M0 = fg6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.J0;
                ksb ksbVar21 = this.J;
                if (z20) {
                    String M07 = fg6.M0(2131752235, "ChannelType");
                    ksb ksbVar22 = this.O;
                    if ((ksbVar22 != null && ksbVar22.getVisibility() == 0) || (((ksbVar4 = this.K) != null && ksbVar4.getVisibility() == 0) || ((ksbVar5 = this.R) != null && ksbVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    ksbVar21.u(M07, str6, false, 2131232096, z14);
                } else {
                    String M08 = fg6.M0(2131749139, "GroupType");
                    ksb ksbVar23 = this.O;
                    if ((ksbVar23 != null && ksbVar23.getVisibility() == 0) || (((ksbVar2 = this.K) != null && ksbVar2.getVisibility() == 0) || ((ksbVar3 = this.R) != null && ksbVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    ksbVar21.u(M08, str6, false, 2131232183, z13);
                }
            }
        }
        if (this.O != null) {
            if (this.K0 && !this.F0) {
                str = "ChatHistoryHidden";
                i8 = 2131752190;
            } else {
                str = "ChatHistoryVisible";
                i8 = 2131752186;
            }
            String M09 = fg6.M0(i8, str);
            ksb ksbVar24 = this.O;
            String M010 = fg6.M0(2131752187, "ChatHistoryShort");
            if (this.R != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            ksbVar24.u(M010, M09, z2, 2131232120, z11);
            this.O.setEnabled(!this.F0);
            if (!this.F0 && !t0 && ((chatFull = this.y0) == null || (chatFull.linked_chat_id == 0 && !(chatFull.location instanceof TLRPC.TL_channelLocation)))) {
                z12 = true;
            } else {
                z12 = false;
            }
            ValueAnimator valueAnimator = this.T0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f3 = 0.0f;
            if (this.O.getAlpha() <= 0.0f && !z12) {
                this.O.setVisibility(8);
                t0();
            } else {
                float f4 = 1.0f;
                if (this.O.getVisibility() != 0 || this.O.getAlpha() < 1.0f || !z12) {
                    ArrayList arrayList = new ArrayList();
                    int i15 = 0;
                    boolean z21 = false;
                    while (i15 < this.G.getChildCount()) {
                        LinearLayout linearLayout = this.G;
                        if (!z21) {
                            if (linearLayout.getChildAt(i15) == this.O) {
                                z21 = true;
                            }
                        } else {
                            arrayList.add(linearLayout.getChildAt(i15));
                        }
                        i15++;
                        z21 = z21;
                    }
                    int i16 = 0;
                    boolean z22 = false;
                    while (i16 < this.x.getChildCount()) {
                        u1 u1Var = this.x;
                        if (!z22) {
                            if (u1Var.getChildAt(i16) == this.G) {
                                z22 = true;
                            }
                        } else {
                            arrayList.add(u1Var.getChildAt(i16));
                        }
                        i16++;
                        z22 = z22;
                    }
                    if (this.O.getVisibility() != 0) {
                        this.O.setAlpha(0.0f);
                        this.O.setTranslationY((-ksbVar.getHeight()) / 2.0f);
                    }
                    this.O.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                    }
                    ksb ksbVar25 = this.O;
                    if (z2) {
                        float alpha = ksbVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.T0 = ofFloat;
                        ofFloat.addUpdateListener(new zk(this, arrayList, (byte) 9));
                        this.T0.addListener(new ix(this, z12, arrayList, (byte) 2));
                        this.T0.setDuration(320L);
                        this.T0.setInterpolator(n63.h);
                        this.T0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        ksbVar25.setAlpha(f);
                        ksb ksbVar26 = this.O;
                        float f5 = (-ksbVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        ksbVar26.setTranslationY(f5 * f2);
                        ksb ksbVar27 = this.O;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        ksbVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        ksb ksbVar28 = this.O;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        ksbVar28.setVisibility(i9);
                        for (int i18 = 0; i18 < arrayList.size(); i18++) {
                            ((View) arrayList.get(i18)).setTranslationY(0.0f);
                        }
                        this.T0 = null;
                    }
                }
            }
        }
        if (this.U != null) {
            if (this.y0 != null) {
                ksb ksbVar29 = this.V;
                if (ksbVar29 != null) {
                    if (ksbVar29.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, n0f.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    ksb ksbVar30 = this.V;
                    if (this.y0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    ksbVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.J0 && !se2.Y(this.x0)) {
                    ksb ksbVar31 = this.U;
                    String M011 = fg6.M0(2131752248, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.y0.participants_count);
                    ksbVar31.u(M011, String.format("%d", objArr), false, 2131232183, true);
                    ksb ksbVar32 = this.Y;
                    CharSequence M012 = fg6.M0(2131752420, null);
                    TLRPC.ChatFull chatFull5 = this.y0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    ksb ksbVar33 = this.Z;
                    if (ksbVar33 != null && ksbVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    ksbVar32.u(M012, format2, false, 2131232423, z10);
                    z3 = z2;
                } else {
                    boolean T = se2.T(this.x0);
                    ksb ksbVar34 = this.U;
                    if (T) {
                        CharSequence M013 = fg6.M0(2131752342, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.y0.participants_count);
                        ksbVar34.u(M013, String.format("%d", objArr3), false, 2131232183, true);
                    } else {
                        CharSequence M014 = fg6.M0(2131752342, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.y0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.V.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        ksbVar34.u(M014, format3, false, 2131232183, z7);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (chat.gigagroup && !se2.Y(chat)) {
                        ksb ksbVar35 = this.Y;
                        CharSequence M015 = fg6.M0(2131752420, null);
                        TLRPC.ChatFull chatFull6 = this.y0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        ksb ksbVar36 = this.Z;
                        if (ksbVar36 != null && ksbVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        ksbVar35.u(M015, format4, false, 2131232423, z9);
                        z3 = z2;
                    } else {
                        if (this.F0) {
                            i3 = 16;
                        } else {
                            i3 = 15;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.x0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i19 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i19++;
                            }
                            i4 = wh2.o0(tL_chatBannedRights) + i19;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.x0.default_banned_rights;
                            if (!tL_chatBannedRights2.pin_messages) {
                                i4++;
                            }
                            if (!tL_chatBannedRights2.invite_users) {
                                i4++;
                            }
                            if (this.F0 && !tL_chatBannedRights2.manage_topics) {
                                i4++;
                            }
                            if (!tL_chatBannedRights2.change_info) {
                                i4++;
                            }
                            i5 = i3;
                        } else {
                            i4 = i3;
                            i5 = i4;
                        }
                        ksb ksbVar37 = this.Y;
                        String M016 = fg6.M0(2131752296, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        ksbVar37.u(M016, String.format("%d/%d", objArr6), z2, 2131232284, true);
                        z3 = z2;
                    }
                    ksb ksbVar38 = this.V;
                    if (ksbVar38 != null) {
                        CharSequence M017 = fg6.M0(2131748379, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        ksb ksbVar39 = this.Z;
                        if (ksbVar39 != null && ksbVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        ksbVar38.u(M017, format5, false, 2131232348, z8);
                    }
                }
                ksb ksbVar40 = this.X;
                String M018 = fg6.M0(2131752485, "ChannelAdministrators");
                boolean T2 = se2.T(this.x0);
                TLRPC.ChatFull chatFull7 = this.y0;
                if (T2) {
                    i6 = chatFull7.admins_count;
                } else if (chatFull7 == null) {
                    i6 = 1;
                } else {
                    int size = chatFull7.participants.participants.size();
                    int i20 = i;
                    int i21 = i20;
                    while (i20 < size) {
                        TLRPC.ChatParticipant chatParticipant = this.y0.participants.participants.get(i20);
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            i21++;
                        }
                        i20++;
                    }
                    i6 = i21;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i6);
                ksbVar40.u(M018, String.format("%d", objArr8), false, 2131232057, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.J0 && !se2.Y(this.x0)) {
                    this.U.o(2131232183, fg6.M0(2131752248, "ChannelSubscribers"), true);
                    ksb ksbVar41 = this.Y;
                    String M019 = fg6.M0(2131752420, null);
                    ksb ksbVar42 = this.Z;
                    if (ksbVar42 != null && ksbVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    ksbVar41.o(2131232098, M019, z6);
                } else {
                    ksb ksbVar43 = this.U;
                    String M020 = fg6.M0(2131752342, "ChannelMembers");
                    ksb ksbVar44 = this.Z;
                    if (ksbVar44 != null && ksbVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ksbVar43.o(2131232183, M020, z4);
                    boolean z23 = this.x0.gigagroup;
                    ksb ksbVar45 = this.Y;
                    if (z23) {
                        String M021 = fg6.M0(2131752420, null);
                        ksb ksbVar46 = this.Z;
                        if (ksbVar46 != null && ksbVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ksbVar45.o(2131232098, M021, z5);
                    } else {
                        ksbVar45.o(2131232284, fg6.M0(2131752296, null), true);
                    }
                }
                this.X.o(2131232057, fg6.M0(2131752485, "ChannelAdministrators"), true);
            }
            ksb ksbVar47 = this.P;
            if (se2.w(1, this.x0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            ksbVar47.setVisibility(i2);
            x0(z3);
            if (this.y0 != null && se2.y(3, this.x0) && (!t0 || !this.x0.creator)) {
                int i22 = this.y0.invitesCount;
                ksb ksbVar48 = this.W;
                if (i22 > 0) {
                    ksbVar48.u(fg6.M0(2131748887, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, 2131232212, true);
                } else {
                    ksbVar48.u(fg6.M0(2131748887, "InviteLinks"), "1", false, 2131232212, true);
                }
            } else {
                this.W.setVisibility(8);
            }
        }
        if (this.L != null) {
            y0(null);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        xl3 xl3Var;
        pk3 pk3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof gw1) {
                    gw1 gw1Var = (gw1) fragmentStack.get(i);
                    if (gw1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(gw1Var, false);
                        gw1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, gw1Var)) {
                            yt7.e().j(gw1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new l7c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof l7c)) {
                    l7c l7cVar = (l7c) fragmentStack.get(i);
                    if (l7cVar.f() != null && l7cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(l7cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof xl3) && (xl3Var = (xl3) fragmentStack.get(i)) != null && (pk3Var = xl3Var.H3) != null && pk3Var.c()) {
                    xl3Var.H3.a();
                }
                i++;
            }
        }
    }

    public final void w0() {
        if (this.l0 == null) {
            return;
        }
        if (this.D0.usernames.size() > 1) {
            ArrayList<TLRPC.TL_username> arrayList = this.D0.usernames;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                TLRPC.TL_username tL_username = arrayList.get(i2);
                i2++;
                if (tL_username.active) {
                    i++;
                }
            }
            this.l0.u(fg6.M0(2131752978, null), fg6.a0(null, null, 2131752977, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, 2131232212, true);
            return;
        }
        this.l0.u(fg6.M0(2131752979, null), "t.me/" + this.D0.username, false, 2131232212, true);
    }

    public final void x0(boolean z) {
        String str;
        String str2;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = se2.V(this.x0);
        TLRPC.ChatReactions chatReactions = this.L0;
        if (chatReactions != null && !(chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                int i = 0;
                for (int i2 = 0; i2 < tL_chatReactionsSome.reactions.size(); i2++) {
                    TLRPC.Reaction reaction = tL_chatReactionsSome.reactions.get(i2);
                    if (reaction instanceof TLRPC.TL_reactionEmoji) {
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction).emoticon);
                        if (tL_availableReaction != null) {
                            if (tL_availableReaction.inactive) {
                            }
                            i++;
                        }
                    } else {
                        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji)) {
                        }
                        i++;
                    }
                }
                if (V) {
                    if (N0 != null && N0.paid_reactions_available) {
                        i++;
                    }
                    if (i == 0) {
                        str2 = fg6.M0(2131746054, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = fg6.M0(2131746054, null);
                    } else {
                        str2 = fg6.a0(null, null, 2131746059, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = fg6.M0(2131746061, null);
            }
        } else {
            String M0 = fg6.M0(2131746054, null);
            if (N0 != null && N0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.P.u(fg6.M0(2131746062, null), str, z, 2131232332, true);
            }
        }
        str = str2;
        this.P.u(fg6.M0(2131746062, null), str, z, 2131232332, true);
    }

    @Override
    public final boolean y() {
        return false;
    }

    public final void y0(Long l) {
        boolean z;
        TLRPC.Chat chat = this.x0;
        if (chat != null && this.L != null) {
            long j = 0;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = chat.broadcast_messages_allowed;
            }
            if (z) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
                if (l != null) {
                    j = l.longValue();
                } else if (M0 != null) {
                    j = M0.send_paid_messages_stars;
                }
                this.L.u(fg6.M0(2131746771, null), c7b.b1(false, fg6.a0(null, null, 2131746745, Long.valueOf(j)), 0.66f, null), false, 2131232224, true);
                return;
            }
            this.L.u(fg6.M0(2131746771, null), fg6.M0(2131746761, null), false, 2131232224, true);
        }
    }

    @Override
    public final void U() {
    }
}
