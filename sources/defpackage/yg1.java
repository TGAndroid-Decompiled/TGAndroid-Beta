package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.ViewGroup;
import android.widget.Toast;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class yg1 implements rd2 {
    public final ch1 a;

    public yg1(ch1 ch1Var) {
        this.a = ch1Var;
    }

    @Override
    public final boolean A0(yd2 yd2Var) {
        return false;
    }

    @Override
    public final void A1(yd2 yd2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        fh1 fh1Var = this.a.n;
        fc7 messageObject = yd2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -fc7.E0(messageObject.k));
            bundle.putInt("message_id", messageObject.P1());
            zv1 zv1Var = new zv1(bundle);
            if (bf2.c0(fh1Var.f)) {
                long E0 = fc7.E0(messageObject.k);
                i2 = ((e) fh1Var).currentAccount;
                ps4.a(zv1Var, dn7.a(E0, fc7.f2(i2, messageObject.k, true, false)));
            }
            fh1Var.presentFragment(zv1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.L1;
                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.L1.P().k(messageObject) == null) {
                    fh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            TLRPC.User Z1 = fh1Var.getMessagesController().Z1(Long.valueOf(messageObject.k.media.user_id));
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            String str = messageMedia2.vcard;
            String str2 = messageMedia2.first_name;
            String str3 = messageMedia2.last_name;
            try {
                File j1 = bm.j1();
                j1.mkdirs();
                File file = new File(j1, "vcard.vcf");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write(str);
                bufferedWriter.close();
                fh1Var.showDialog(new zh8(fh1Var, null, Z1, null, file, null, str2, str3, null));
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                s11.u(fh1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final int B0() {
        return 0;
    }

    @Override
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
        fh1 fh1Var = this.a.n;
        ly3.E0(fh1Var, fc7Var, fh1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        s11.u(yd2Var.getContext(), str);
    }

    @Override
    public final boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean F1() {
        return false;
    }

    @Override
    public final boolean G0(long j) {
        return false;
    }

    @Override
    public final boolean K1(bn bnVar) {
        return false;
    }

    @Override
    public final void L(yd2 yd2Var, int i, float f, float f2, boolean z) {
        fc7 fc7Var = yd2Var.getMessageObject().C;
        long E0 = fc7.E0(fc7Var.k);
        fh1 fh1Var = this.a.n;
        if (E0 == (-fh1Var.f.id)) {
            for (int i2 = 0; i2 < fh1Var.q0.size(); i2++) {
                fc7 fc7Var2 = (fc7) fh1Var.q0.get(i2);
                if (fc7Var2 != null && fc7Var2.U != ac2.b && fc7Var2.P1() == fc7Var.P1()) {
                    fh1Var.c1(fc7Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", fh1Var.f.id);
        bundle.putInt("message_id", fc7Var.P1());
        fh1Var.presentFragment(new zv1(bundle));
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        fh1 fh1Var = this.a.n;
        if (characterStyle != null) {
            fc7 messageObject = yd2Var.getMessageObject();
            if (characterStyle instanceof blc) {
                ((blc) characterStyle).a();
                if (bm.G3()) {
                    Toast.makeText(fh1Var.getParentActivity(), wi6.M0(2131743671, null), 0).show();
                }
            } else if (characterStyle instanceof flc) {
                Long A = Utilities.A(((flc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) fh1Var).currentAccount;
                    TLRPC.User Z1 = pk7.u1(i4).Z1(A);
                    if (Z1 != null) {
                        i5 = ((e) fh1Var).currentAccount;
                        pk7.u1(i5).L3(Z1, null, fh1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) fh1Var).currentAccount;
                TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i3 = ((e) fh1Var).currentAccount;
                    pk7.u1(i3).L3(null, M0, fh1Var, 0);
                }
            } else if (characterStyle instanceof clc) {
                String url = ((clc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) fh1Var).currentAccount;
                    pk7.u1(i).K3(url.substring(1), fh1Var, 0, null);
                } else if (url.startsWith("#")) {
                    om3 om3Var = new om3(null);
                    om3Var.p2 = url;
                    fh1Var.presentFragment(om3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    ry0 j = vu8.j(fh1Var.getParentActivity(), false, 1, null);
                    j.O = url2;
                    j.P = false;
                    CharSequence[] charSequenceArr = {wi6.M0(2131747410, null), wi6.M0(2131751723, null)};
                    ii iiVar = new ii(this, url2, (byte) 2);
                    j.L = charSequenceArr;
                    j.K = iiVar;
                    fh1Var.showDialog(j);
                } else if (characterStyle instanceof elc) {
                    String url3 = ((elc) characterStyle).getURL();
                    if (!s11.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh1Var.getParentActivity());
                        String M02 = wi6.M0(2131747372, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M02;
                        deVar.U = wi6.a0(null, null, 2131747375, url3);
                        alertDialog$Builder.j(wi6.M0(2131747410, null), new n11(fh1Var, url3, (byte) 6));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        fh1Var.showDialog(deVar);
                        return;
                    }
                    s11.q(fh1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((s11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.L1;
                            if (launchActivity != null && launchActivity.P() != null && LaunchActivity.L1.P().k(messageObject) != null) {
                                return;
                            }
                            fh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    s11.q(fh1Var.getParentActivity(), url2, true);
                }
            }
        }
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean Q0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        fc7 messageObject = yd2Var.getMessageObject();
        fh1 fh1Var = this.a.n;
        if (fh1Var.r0.contains(Long.valueOf(messageObject.T))) {
            fh1Var.r0.remove(Long.valueOf(messageObject.T));
        } else {
            fh1Var.r0.add(Long.valueOf(messageObject.T));
        }
        fh1Var.b1(true);
        fh1Var.P0();
        fh1Var.F.f();
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final qo8 V1() {
        return null;
    }

    @Override
    public final int W(yd2 yd2Var) {
        return 0;
    }

    @Override
    public final String X0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final boolean X1(long j) {
        return false;
    }

    @Override
    public final jw1 Y() {
        return null;
    }

    @Override
    public final boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        fh1 fh1Var = this.a.n;
        long j = user.id;
        int i = fh1.R0;
        fh1Var.K0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.L3(0);
        fh1Var.presentFragment(profileActivity);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != znc.h(i).e()) {
                a(user);
            }
        }
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final boolean e2(fc7 fc7Var) {
        return true;
    }

    @Override
    public final CharacterStyle f0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        int i2;
        fh1 fh1Var = this.a.n;
        if (chat != null && chat != fh1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            i2 = ((e) fh1Var).currentAccount;
            if (pk7.u1(i2).C(bundle, fh1Var, null, null)) {
                fh1Var.presentFragment(new zv1(bundle), true);
            }
        }
    }

    @Override
    public final void g1(yd2 yd2Var) {
        boolean z;
        ch1 ch1Var = this.a;
        fh1 fh1Var = ch1Var.n;
        if (fh1Var.getParentActivity() == null) {
            return;
        }
        Context context = ch1Var.c;
        fc7 messageObject = yd2Var.getMessageObject();
        if (bf2.T(fh1Var.f) && !fh1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        fh1Var.showDialog(tpa.C0(context, messageObject, null, z, null));
    }

    @Override
    public final boolean h0() {
        return true;
    }

    @Override
    public final boolean h2(yd2 yd2Var, TLRPC.User user) {
        int i;
        int i2;
        hd0 b;
        fh1 fh1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) fh1Var).currentAccount;
            if (j != znc.h(i).e()) {
                nd0[] nd0VarArr = {nd0.d, nd0.h};
                TLRPC.UserFull a2 = fh1Var.getMessagesController().a2(user.id);
                if (a2 == null) {
                    i2 = ((e) fh1Var).classGuid;
                    b = hd0.b(user, i2, nd0VarArr);
                } else {
                    b = hd0.c(user, a2, nd0VarArr);
                }
                if (sl4.i(b)) {
                    sl4.t().I((ViewGroup) fh1Var.fragmentView, fh1Var.getResourceProvider(), b, new n11(this, yd2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean j2(yd2 yd2Var) {
        return false;
    }

    @Override
    public final void k() {
        a.t();
        boolean z = l21.a;
        a.q();
        s11.u(this.a.n.getParentActivity(), l21.g);
    }

    @Override
    public final boolean p0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override
    public final void p2(yd2 yd2Var, float f, float f2) {
        fh1 fh1Var = this.a.n;
        int i = fh1.R0;
        fh1Var.N0(yd2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean q1() {
        return false;
    }

    @Override
    public final boolean r1(fc7 fc7Var) {
        return xr1.a(fc7Var);
    }

    @Override
    public final boolean s1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final boolean t0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean u2(int i) {
        return false;
    }

    @Override
    public final void v0(defpackage.yd2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg1.v0(yd2, float, float, boolean):void");
    }

    @Override
    public final boolean v2(yd2 yd2Var, fc7 fc7Var) {
        if (!fc7.b5(fc7Var.k) && !fc7Var.q4()) {
            if (!fc7Var.S3()) {
                return false;
            }
            return MediaController.y().m0(this.a.n.q0, fc7Var, 0L, true, null, 0L);
        }
        boolean Q = MediaController.y().Q(fc7Var);
        MediaController.y().q0(null, false);
        return Q;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final ryb x2() {
        return null;
    }

    @Override
    public final void z(yd2 yd2Var, float f, float f2) {
        fh1 fh1Var = this.a.n;
        int i = fh1.R0;
        fh1Var.N0(yd2Var, 0.0f, 0.0f);
    }

    @Override
    public final void J1() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void q2() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void w2() {
    }

    @Override
    public final void C(yd2 yd2Var) {
    }

    @Override
    public final void E1(yd2 yd2Var) {
    }

    @Override
    public final void H(yd2 yd2Var) {
    }

    @Override
    public final void L0(yd2 yd2Var) {
    }

    @Override
    public final void S1(yd2 yd2Var) {
    }

    @Override
    public final void U0(yd2 yd2Var) {
    }

    @Override
    public final void U1(yd2 yd2Var) {
    }

    @Override
    public final void V(yd2 yd2Var) {
    }

    @Override
    public final void X(yd2 yd2Var) {
    }

    @Override
    public final void Y0(yd2 yd2Var) {
    }

    @Override
    public final void Z(fc7 fc7Var) {
    }

    @Override
    public final void a2(yd2 yd2Var) {
    }

    @Override
    public final void b1(yd2 yd2Var) {
    }

    @Override
    public final void d0(int i) {
    }

    @Override
    public final void e1(yd2 yd2Var) {
    }

    @Override
    public final void i0(fc7 fc7Var) {
    }

    @Override
    public final void k0(String str) {
    }

    @Override
    public final void n0(yd2 yd2Var) {
    }

    @Override
    public final void o(yd2 yd2Var) {
    }

    @Override
    public final void p1(yd2 yd2Var) {
    }

    @Override
    public final void r2(yd2 yd2Var) {
    }

    @Override
    public final void v1(cc7 cc7Var) {
    }

    @Override
    public final void y2(yd2 yd2Var) {
    }

    @Override
    public final void G1(yd2 yd2Var, pr0 pr0Var) {
    }

    @Override
    public final void J0(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void W1(String str, String str2) {
    }

    @Override
    public final void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void b0(yd2 yd2Var, n68 n68Var) {
    }

    @Override
    public final void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void l0(yd2 yd2Var, int i) {
    }

    @Override
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void t1(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void z0(yd2 yd2Var, long j) {
    }

    @Override
    public final void B1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void G(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void V0(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void o1(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void s0(yd2 yd2Var, int i, int i2) {
    }

    @Override
    public final void t2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
