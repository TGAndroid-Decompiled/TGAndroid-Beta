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
public final class xg1 implements nd2 {
    public final ch1 a;

    public xg1(ch1 ch1Var) {
        this.a = ch1Var;
    }

    @Override
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean D1(an anVar) {
        return false;
    }

    @Override
    public final void G(td2 td2Var, int i, float f, float f2, boolean z) {
        ca7 ca7Var = td2Var.getMessageObject().C;
        long B0 = ca7.B0(ca7Var.k);
        fh1 fh1Var = this.a.n;
        if (B0 == (-fh1Var.f.id)) {
            for (int i2 = 0; i2 < fh1Var.q0.size(); i2++) {
                ca7 ca7Var2 = (ca7) fh1Var.q0.get(i2);
                if (ca7Var2 != null && ca7Var2.U != 1 && ca7Var2.M1() == ca7Var.M1()) {
                    fh1Var.d1(ca7Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", fh1Var.f.id);
        bundle.putInt("message_id", ca7Var.M1());
        fh1Var.presentFragment(new hw1(bundle));
    }

    @Override
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        ca7 messageObject = td2Var.getMessageObject();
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
    public final boolean J() {
        return false;
    }

    @Override
    public final ul8 J1() {
        return null;
    }

    @Override
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        fh1 fh1Var = this.a.n;
        if (characterStyle != null) {
            ca7 messageObject = td2Var.getMessageObject();
            if (characterStyle instanceof jgc) {
                ((jgc) characterStyle).a();
                if (am.F3()) {
                    Toast.makeText(fh1Var.getParentActivity(), jh6.M0(2131743766, null), 0).show();
                }
            } else if (characterStyle instanceof ngc) {
                Long A = Utilities.A(((ngc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) fh1Var).currentAccount;
                    TLRPC.User X1 = li7.s1(i4).X1(A);
                    if (X1 != null) {
                        i5 = ((e) fh1Var).currentAccount;
                        li7.s1(i5).J3(X1, null, fh1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) fh1Var).currentAccount;
                TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i3 = ((e) fh1Var).currentAccount;
                    li7.s1(i3).J3(null, M0, fh1Var, 0);
                }
            } else if (characterStyle instanceof kgc) {
                String url = ((kgc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) fh1Var).currentAccount;
                    li7.s1(i).I3(url.substring(1), fh1Var, 0, null);
                } else if (url.startsWith("#")) {
                    am3 am3Var = new am3(null);
                    am3Var.p2 = url;
                    fh1Var.presentFragment(am3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    vy0 i6 = zr8.i(fh1Var.getParentActivity(), false, 1, null);
                    i6.O = url2;
                    i6.P = false;
                    CharSequence[] charSequenceArr = {jh6.M0(2131747475, null), jh6.M0(2131751726, null)};
                    hi hiVar = new hi(this, url2, (byte) 2);
                    i6.L = charSequenceArr;
                    i6.K = hiVar;
                    fh1Var.showDialog(i6);
                } else if (characterStyle instanceof mgc) {
                    String url3 = ((mgc) characterStyle).getURL();
                    if (!v11.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh1Var.getParentActivity());
                        String M02 = jh6.M0(2131747437, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M02;
                        ceVar.U = jh6.a0(null, null, 2131747440, url3);
                        alertDialog$Builder.j(jh6.M0(2131747475, null), new q11(fh1Var, url3, (byte) 6));
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                        fh1Var.showDialog(ceVar);
                        return;
                    }
                    v11.q(fh1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((v11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.I1;
                            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.I1.O().k(messageObject) != null) {
                                return;
                            }
                            fh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    v11.q(fh1Var.getParentActivity(), url2, true);
                }
            }
        }
    }

    @Override
    public final boolean L1(long j) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String O0(td2 td2Var) {
        return null;
    }

    @Override
    public final int P(td2 td2Var) {
        return 0;
    }

    @Override
    public final qw1 R() {
        return null;
    }

    @Override
    public final boolean R1(ca7 ca7Var) {
        return true;
    }

    @Override
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        int i2;
        fh1 fh1Var = this.a.n;
        if (chat != null && chat != fh1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            i2 = ((e) fh1Var).currentAccount;
            if (li7.s1(i2).C(bundle, fh1Var, null, null)) {
                fh1Var.presentFragment(new hw1(bundle), true);
            }
        }
    }

    @Override
    public final void V(td2 td2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != djc.h(i).e()) {
                a(user);
            }
        }
    }

    @Override
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        int i;
        int i2;
        gd0 b;
        fh1 fh1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) fh1Var).currentAccount;
            if (j != djc.h(i).e()) {
                md0[] md0VarArr = {md0.d, md0.h};
                TLRPC.UserFull Y1 = fh1Var.getMessagesController().Y1(user.id);
                if (Y1 == null) {
                    i2 = ((e) fh1Var).classGuid;
                    b = gd0.b(user, i2, md0VarArr);
                } else {
                    b = gd0.c(user, Y1, md0VarArr);
                }
                if (hl4.i(b)) {
                    hl4.t().I((ViewGroup) fh1Var.fragmentView, fh1Var.getResourceProvider(), b, new q11(this, td2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean W1(td2 td2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(td2 td2Var) {
        return null;
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        fh1 fh1Var = this.a.n;
        long j = user.id;
        int i = fh1.R0;
        fh1Var.K0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.J3(0);
        fh1Var.presentFragment(profileActivity);
    }

    @Override
    public final void a2(td2 td2Var, float f, float f2) {
        fh1 fh1Var = this.a.n;
        int i = fh1.R0;
        fh1Var.N0(td2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final void d1(td2 td2Var) {
        boolean z;
        ch1 ch1Var = this.a;
        fh1 fh1Var = ch1Var.n;
        if (fh1Var.getParentActivity() == null) {
            return;
        }
        Context context = ch1Var.c;
        ca7 messageObject = td2Var.getMessageObject();
        if (ve2.T(fh1Var.f) && !fh1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        fh1Var.showDialog(gma.B0(context, messageObject, null, z, null));
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void g() {
        a.t();
        boolean z = o21.a;
        a.q();
        v11.u(this.a.n.getParentActivity(), o21.g);
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final boolean j0(td2 td2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        if (!ca7.R4(ca7Var.k) && !ca7Var.h4()) {
            if (!ca7Var.J3()) {
                return false;
            }
            return MediaController.y().n0(this.a.n.q0, ca7Var, 0L, true, null, 0L);
        }
        boolean R = MediaController.y().R(ca7Var);
        MediaController.y().r0(null, false);
        return R;
    }

    @Override
    public final mub l2() {
        return null;
    }

    @Override
    public final boolean m1() {
        return false;
    }

    @Override
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean n1(ca7 ca7Var) {
        return kq1.a(ca7Var);
    }

    @Override
    public final boolean o1(td2 td2Var, int i) {
        return false;
    }

    @Override
    public final void p0(defpackage.td2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg1.p0(td2, float, float, boolean):void");
    }

    @Override
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final void u(td2 td2Var, float f, float f2) {
        fh1 fh1Var = this.a.n;
        int i = fh1.R0;
        fh1Var.N0(td2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean u0(td2 td2Var) {
        return false;
    }

    @Override
    public final void u1(td2 td2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        fh1 fh1Var = this.a.n;
        ca7 messageObject = td2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -ca7.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.M1());
            hw1 hw1Var = new hw1(bundle);
            if (ve2.c0(fh1Var.f)) {
                long B0 = ca7.B0(messageObject.k);
                i2 = ((e) fh1Var).currentAccount;
                zr4.a(hw1Var, yk7.a(B0, ca7.c2(i2, messageObject.k, true, false)));
            }
            fh1Var.presentFragment(hw1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.I1;
                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(messageObject) == null) {
                    fh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            TLRPC.User X1 = fh1Var.getMessagesController().X1(Long.valueOf(messageObject.k.media.user_id));
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            String str = messageMedia2.vcard;
            String str2 = messageMedia2.first_name;
            String str3 = messageMedia2.last_name;
            try {
                File i1 = am.i1();
                i1.mkdirs();
                File file = new File(i1, "vcard.vcf");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write(str);
                bufferedWriter.close();
                fh1Var.showDialog(new cf8(fh1Var, null, X1, null, file, null, str2, str3, null));
            } catch (Exception e) {
                lf4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                v11.u(fh1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
        fh1 fh1Var = this.a.n;
        tx3.D0(fh1Var, ca7Var, fh1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(td2Var.getContext(), str);
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final void C0(td2 td2Var) {
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void F(td2 td2Var) {
    }

    @Override
    public final void H1(td2 td2Var) {
    }

    @Override
    public final void I1(td2 td2Var) {
    }

    @Override
    public final void K0(td2 td2Var) {
    }

    @Override
    public final void N1(td2 td2Var) {
    }

    @Override
    public final void O(td2 td2Var) {
    }

    @Override
    public final void P0(td2 td2Var) {
    }

    @Override
    public final void Q(td2 td2Var) {
    }

    @Override
    public final void S(ca7 ca7Var) {
    }

    @Override
    public final void T0() {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void X0(td2 td2Var) {
    }

    @Override
    public final void b1(td2 td2Var) {
    }

    @Override
    public final void c0(ca7 ca7Var) {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void e2(td2 td2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void i0(td2 td2Var) {
    }

    @Override
    public final void k(td2 td2Var) {
    }

    @Override
    public final void k1(td2 td2Var) {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void m2(td2 td2Var) {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void q1(z97 z97Var) {
    }

    @Override
    public final void y1(td2 td2Var) {
    }

    @Override
    public final void z(td2 td2Var) {
    }

    @Override
    public final void A0(td2 td2Var, boolean z) {
    }

    @Override
    public final void B1(td2 td2Var, rr0 rr0Var) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(td2 td2Var, cb8 cb8Var) {
    }

    @Override
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void g0(td2 td2Var, int i) {
    }

    @Override
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void p1(td2 td2Var, boolean z) {
    }

    @Override
    public final void s0(td2 td2Var, long j) {
    }

    @Override
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void N0(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void h2(td2 td2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void m0(td2 td2Var, int i, int i2) {
    }

    @Override
    public final void v1(td2 td2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
