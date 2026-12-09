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
public final class zg1 implements pd2 {
    public final eh1 a;

    public zg1(eh1 eh1Var) {
        this.a = eh1Var;
    }

    @Override
    public final boolean C1(bn bnVar) {
        return false;
    }

    @Override
    public final boolean D(vd2 vd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final void G(vd2 vd2Var, int i, float f, float f2, boolean z) {
        pa7 pa7Var = vd2Var.getMessageObject().C;
        long B0 = pa7.B0(pa7Var.k);
        hh1 hh1Var = this.a.n;
        if (B0 == (-hh1Var.f.id)) {
            for (int i2 = 0; i2 < hh1Var.q0.size(); i2++) {
                pa7 pa7Var2 = (pa7) hh1Var.q0.get(i2);
                if (pa7Var2 != null && pa7Var2.U != 1 && pa7Var2.M1() == pa7Var.M1()) {
                    hh1Var.c1(pa7Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", hh1Var.f.id);
        bundle.putInt("message_id", pa7Var.M1());
        hh1Var.presentFragment(new kw1(bundle));
    }

    @Override
    public final boolean H0(vd2 vd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        pa7 messageObject = vd2Var.getMessageObject();
        hh1 hh1Var = this.a.n;
        if (hh1Var.r0.contains(Long.valueOf(messageObject.T))) {
            hh1Var.r0.remove(Long.valueOf(messageObject.T));
        } else {
            hh1Var.r0.add(Long.valueOf(messageObject.T));
        }
        hh1Var.a1(true);
        hh1Var.O0();
        hh1Var.F.f();
    }

    @Override
    public final em8 K1() {
        return null;
    }

    @Override
    public final void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        hh1 hh1Var = this.a.n;
        if (characterStyle != null) {
            pa7 messageObject = vd2Var.getMessageObject();
            if (characterStyle instanceof vgc) {
                ((vgc) characterStyle).a();
                if (bm.F3()) {
                    Toast.makeText(hh1Var.getParentActivity(), kh6.M0(2131743780, null), 0).show();
                }
            } else if (characterStyle instanceof zgc) {
                Long A = Utilities.A(((zgc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) hh1Var).currentAccount;
                    TLRPC.User X1 = xi7.s1(i4).X1(A);
                    if (X1 != null) {
                        i5 = ((e) hh1Var).currentAccount;
                        xi7.s1(i5).J3(X1, null, hh1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) hh1Var).currentAccount;
                TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i3 = ((e) hh1Var).currentAccount;
                    xi7.s1(i3).J3(null, M0, hh1Var, 0);
                }
            } else if (characterStyle instanceof wgc) {
                String url = ((wgc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) hh1Var).currentAccount;
                    xi7.s1(i).I3(url.substring(1), hh1Var, 0, null);
                } else if (url.startsWith("#")) {
                    bm3 bm3Var = new bm3(null);
                    bm3Var.p2 = url;
                    hh1Var.presentFragment(bm3Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (z) {
                    vy0 i6 = js8.i(hh1Var.getParentActivity(), false, 1, null);
                    i6.O = url2;
                    i6.P = false;
                    CharSequence[] charSequenceArr = {kh6.M0(2131747483, null), kh6.M0(2131751725, null)};
                    ii iiVar = new ii(this, url2, (byte) 2);
                    i6.L = charSequenceArr;
                    i6.K = iiVar;
                    hh1Var.showDialog(i6);
                } else if (characterStyle instanceof ygc) {
                    String url3 = ((ygc) characterStyle).getURL();
                    if (!v11.h(url3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hh1Var.getParentActivity());
                        String M02 = kh6.M0(2131747445, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M02;
                        deVar.U = kh6.a0(null, null, 2131747448, url3);
                        alertDialog$Builder.j(kh6.M0(2131747483, null), new q11(hh1Var, url3, (byte) 6));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        hh1Var.showDialog(deVar);
                        return;
                    }
                    v11.q(hh1Var.getParentActivity(), url3, true);
                } else {
                    TLRPC.MessageMedia messageMedia = messageObject.k.media;
                    if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                        String lowerCase = url2.toLowerCase();
                        String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                        if ((v11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().k(messageObject) != null) {
                                return;
                            }
                            hh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                            return;
                        }
                    }
                    v11.q(hh1Var.getParentActivity(), url2, true);
                }
            }
        }
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String N0(vd2 vd2Var) {
        return null;
    }

    @Override
    public final int P(vd2 vd2Var) {
        return 0;
    }

    @Override
    public final tw1 R() {
        return null;
    }

    @Override
    public final boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean S1(pa7 pa7Var) {
        return true;
    }

    @Override
    public final void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        int i2;
        hh1 hh1Var = this.a.n;
        if (chat != null && chat != hh1Var.f) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            if (i != 0) {
                bundle.putInt("message_id", i);
            }
            i2 = ((e) hh1Var).currentAccount;
            if (xi7.s1(i2).C(bundle, hh1Var, null, null)) {
                hh1Var.presentFragment(new kw1(bundle), true);
            }
        }
    }

    @Override
    public final void V(vd2 vd2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != njc.h(i).e()) {
                a(user);
            }
        }
    }

    @Override
    public final boolean W1(vd2 vd2Var, TLRPC.User user) {
        int i;
        int i2;
        gd0 b;
        hh1 hh1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) hh1Var).currentAccount;
            if (j != njc.h(i).e()) {
                md0[] md0VarArr = {md0.d, md0.h};
                TLRPC.UserFull Y1 = hh1Var.getMessagesController().Y1(user.id);
                if (Y1 == null) {
                    i2 = ((e) hh1Var).classGuid;
                    b = gd0.b(user, i2, md0VarArr);
                } else {
                    b = gd0.c(user, Y1, md0VarArr);
                }
                if (hl4.i(b)) {
                    hl4.r().J((ViewGroup) hh1Var.fragmentView, hh1Var.getResourceProvider(), b, new q11(this, vd2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean X1(vd2 vd2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(vd2 vd2Var) {
        return null;
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        hh1 hh1Var = this.a.n;
        long j = user.id;
        int i = hh1.R0;
        hh1Var.J0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.I3(0);
        hh1Var.presentFragment(profileActivity);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final void b2(vd2 vd2Var, float f, float f2) {
        hh1 hh1Var = this.a.n;
        int i = hh1.R0;
        hh1Var.M0(vd2Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean c0() {
        return true;
    }

    @Override
    public final void c1(vd2 vd2Var) {
        boolean z;
        eh1 eh1Var = this.a;
        hh1 hh1Var = eh1Var.n;
        if (hh1Var.getParentActivity() == null) {
            return;
        }
        Context context = eh1Var.c;
        pa7 messageObject = vd2Var.getMessageObject();
        if (we2.T(hh1Var.f) && !hh1Var.f.megagroup) {
            z = true;
        } else {
            z = false;
        }
        hh1Var.showDialog(nma.B0(context, messageObject, null, z, null));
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
    public final boolean j2(int i) {
        return false;
    }

    @Override
    public final boolean k0(vd2 vd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k2(vd2 vd2Var, pa7 pa7Var) {
        if (!pa7.R4(pa7Var.k) && !pa7Var.h4()) {
            if (!pa7Var.J3()) {
                return false;
            }
            return MediaController.z().q0(this.a.n.q0, pa7Var, 0L, true, null, 0L);
        }
        boolean V = MediaController.z().V(pa7Var);
        MediaController.z().u0(null, false);
        return V;
    }

    @Override
    public final boolean l1() {
        return false;
    }

    @Override
    public final boolean m1(pa7 pa7Var) {
        return nq1.a(pa7Var);
    }

    @Override
    public final qub m2() {
        return null;
    }

    @Override
    public final boolean n1(vd2 vd2Var, int i) {
        return false;
    }

    @Override
    public final boolean o0(vd2 vd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void q0(defpackage.vd2 r14, float r15, float r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zg1.q0(vd2, float, float, boolean):void");
    }

    @Override
    public final boolean s0(vd2 vd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final void t1(vd2 vd2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        hh1 hh1Var = this.a.n;
        pa7 messageObject = vd2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -pa7.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.M1());
            kw1 kw1Var = new kw1(bundle);
            if (we2.c0(hh1Var.f)) {
                long B0 = pa7.B0(messageObject.k);
                i2 = ((e) hh1Var).currentAccount;
                bs4.a(kw1Var, ll7.a(B0, pa7.c2(i2, messageObject.k, true, false)));
            }
            hh1Var.presentFragment(kw1Var);
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                    hh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            TLRPC.User X1 = hh1Var.getMessagesController().X1(Long.valueOf(messageObject.k.media.user_id));
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            String str = messageMedia2.vcard;
            String str2 = messageMedia2.first_name;
            String str3 = messageMedia2.last_name;
            try {
                File i1 = bm.i1();
                i1.mkdirs();
                File file = new File(i1, "vcard.vcf");
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                bufferedWriter.write(str);
                bufferedWriter.close();
                hh1Var.showDialog(new lf8(hh1Var, null, X1, null, file, null, str2, str3, null));
            } catch (Exception e) {
                mf4.g(e, true);
            }
        } else {
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 != null && messageMedia3.webpage != null) {
                v11.u(hh1Var.getParentActivity(), messageObject.k.media.webpage.url);
            }
        }
    }

    @Override
    public final void u(vd2 vd2Var, float f, float f2) {
        hh1 hh1Var = this.a.n;
        int i = hh1.R0;
        hh1Var.M0(vd2Var, 0.0f, 0.0f);
    }

    @Override
    public final void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        hh1 hh1Var = this.a.n;
        wx3.D0(hh1Var, pa7Var, hh1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override
    public final boolean w0(vd2 vd2Var) {
        return false;
    }

    @Override
    public final void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(vd2Var.getContext(), str);
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void D0(vd2 vd2Var) {
    }

    @Override
    public final void F(vd2 vd2Var) {
    }

    @Override
    public final void H1(vd2 vd2Var) {
    }

    @Override
    public final void J1(vd2 vd2Var) {
    }

    @Override
    public final void K0(vd2 vd2Var) {
    }

    @Override
    public final void O(vd2 vd2Var) {
    }

    @Override
    public final void O0(vd2 vd2Var) {
    }

    @Override
    public final void O1(vd2 vd2Var) {
    }

    @Override
    public final void Q(vd2 vd2Var) {
    }

    @Override
    public final void S(pa7 pa7Var) {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void W0(vd2 vd2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void a1(vd2 vd2Var) {
    }

    @Override
    public final void d0(pa7 pa7Var) {
    }

    @Override
    public final void e2() {
    }

    @Override
    public final void f2(vd2 vd2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void j0(vd2 vd2Var) {
    }

    @Override
    public final void j1(vd2 vd2Var) {
    }

    @Override
    public final void k(vd2 vd2Var) {
    }

    @Override
    public final void l2() {
    }

    @Override
    public final void n2(vd2 vd2Var) {
    }

    @Override
    public final void p1(ma7 ma7Var) {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void x1(vd2 vd2Var) {
    }

    @Override
    public final void z(vd2 vd2Var) {
    }

    @Override
    public final void A1(vd2 vd2Var, qr0 qr0Var) {
    }

    @Override
    public final void B0(vd2 vd2Var, boolean z) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void N1(vd2 vd2Var, lb8 lb8Var) {
    }

    @Override
    public final void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(vd2 vd2Var, int i) {
    }

    @Override
    public final void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(vd2 vd2Var, boolean z) {
    }

    @Override
    public final void u0(vd2 vd2Var, long j) {
    }

    @Override
    public final void E(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void M0(vd2 vd2Var, float f, float f2) {
    }

    @Override
    public final void i1(vd2 vd2Var, float f, float f2) {
    }

    @Override
    public final void i2(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(vd2 vd2Var, int i, int i2) {
    }

    @Override
    public final void u1(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
