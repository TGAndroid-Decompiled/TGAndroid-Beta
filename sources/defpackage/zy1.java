package defpackage;

import android.animation.Animator;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.c;
import org.telegram.ui.Components.f;
import org.telegram.ui.Components.l;
import org.telegram.ui.PremiumPreviewFragment;
public final class zy1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public zy1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        hn[] hnVarArr;
        hn[] hnVarArr2;
        boolean z = false;
        switch (this.a) {
            case 0:
                ((oqc) this.b).setPillAlpha(1.0f);
                hm.B2((FrameLayout) this.c);
                return;
            case 1:
                ((qqc) this.b).a((jn3) this.c);
                return;
            case 2:
                c cVar = (c) this.b;
                cVar.getClass();
                hm.B2((xqc) this.c);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.t1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    return;
                }
                return;
            case 3:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                return;
            case 4:
                zo1 zo1Var = (zo1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = ((l) this.b).W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - chatActivityEnterView2.i1.getAudioLeftMs();
                MediaController z2 = MediaController.z();
                long audioLeftMs = chatActivityEnterView2.i1.getAudioLeftMs();
                long audioRightMs = chatActivityEnterView2.i1.getAudioRightMs();
                if (z2.I1) {
                    u30 u30Var = z2.G1;
                    if (u30Var != null) {
                        h40 h40Var = u30Var.b;
                        h40Var.getClass();
                        h40.q();
                        if (h40Var.G == 5) {
                            long j = h40Var.j();
                            long max = Math.max(0L, Math.min(j, audioLeftMs));
                            long max2 = Math.max(max, Math.min(j, audioRightMs));
                            if (max2 - max >= Math.min(h40Var.c, j)) {
                                h40Var.r = max;
                                h40Var.s = max2;
                                v74 v74Var = h40Var.A;
                                if (v74Var != null) {
                                    v74Var.k1(max);
                                }
                                h40Var.f.getClass();
                                h40Var.m();
                                hm.c3(zo1Var);
                                return;
                            }
                        }
                    }
                    um8.q(audioRightMs, um8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                    hm.c3(zo1Var);
                    return;
                } else if (z2.k1 == null) {
                    hm.c3(zo1Var);
                    return;
                } else {
                    z2.N1.c(new zw4(z2, new up6(ad4.z(1), System.currentTimeMillis() + "_" + ad4.r(null, z2.g1), (byte) 0), audioLeftMs, audioRightMs, zo1Var, (byte) 5));
                    return;
                }
            case 5:
                ((o22) this.b).b.removeView((ei5) this.c);
                return;
            case 6:
                e eVar = (e) this.c;
                ((o22) this.b).a(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    return;
                }
                return;
            case 7:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!((o22) this.b).J && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    hm.E3(editTextBoldCursor);
                    return;
                }
                return;
            case 8:
                o22 o22Var = (o22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((h22) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                o22Var.y1(tL_attachMenuBot.bot_id, null, false, true);
                iu6 d0 = iu6.d0(o22Var.G3);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.c(new u97(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    return;
                }
                return;
            case 9:
                o22 o22Var2 = (o22) this.b;
                iu6.d0(o22Var2.G3).H0(false, true, null);
                if (o22Var2.v2 == o22Var2.u2.get(((TLRPC.TL_attachMenuBot) this.c).bot_id)) {
                    o22Var2.B1(o22Var2.d2);
                    return;
                }
                return;
            case 10:
                y22 y22Var = (y22) this.b;
                y22Var.H = false;
                y22Var.I = (ArrayList) this.c;
                y22Var.S();
                return;
            case 11:
                k32 k32Var = (k32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!k32Var.U) {
                    if (tL_error != null) {
                        k32Var.b.dismiss();
                        return;
                    } else {
                        hm.d3(k32Var.V, 60000L);
                        return;
                    }
                }
                return;
            case 12:
                k32 k32Var2 = (k32) this.b;
                v31 Q = new d41(k32Var2.b.c, k32Var2.a).Q(2131623990, 36, hm.S2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 13:
                hm.c3(new zy1((b42) this.b, ((a42) this.c).run(), (byte) 14));
                return;
            case 14:
                ((b42) this.b).setStatus((CharSequence) this.c);
                return;
            case 15:
                u42 u42Var = (u42) this.b;
                String str = (String) this.c;
                u42Var.getClass();
                ArrayList arrayList = new ArrayList(u42Var.Y.w.e);
                if (u42Var.Y.w.f.isEmpty()) {
                    arrayList.addAll(0, (ArrayList) u42Var.Y.w.h);
                }
                Utilities.g.c(new lh(u42Var, str, !u42Var.S.isEmpty(), arrayList, (byte) 8));
                return;
            case 16:
                u42 u42Var2 = (u42) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                v42 v42Var = u42Var2.Y;
                boolean z3 = v42Var.c0;
                j42 j42Var = v42Var.r;
                if (z3) {
                    aa9 adapter = j42Var.getAdapter();
                    u42 u42Var3 = v42Var.E;
                    if (adapter != u42Var3) {
                        j42Var.setAdapter(u42Var3);
                    }
                }
                u42Var2.s = arrayList2;
                u42Var2.f();
                return;
            case 17:
                o22 o22Var3 = ((i52) this.b).b;
                o22Var3.dismiss();
                o22Var3.Z1.presentFragment(zv1.ha(((TLRPC.User) this.c).id));
                return;
            case 18:
                ht2.v(null, 2131742820, new d41((i52) this.b, (wqb) this.c), 2131623994, 36);
                return;
            case 19:
                float[] fArr = (float[]) this.c;
                ((t52) this.b).g0(fArr[0], fArr[1]);
                return;
            case 20:
                g22 g22Var = (g22) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.x1;
                int currentItemTop = g22Var.getCurrentItemTop();
                int listTopPadding = g22Var.getListTopPadding();
                j62 j62Var = ((ChatAttachAlertPhotoLayout) this.b).F;
                if (currentItemTop > hm.L(8.0f)) {
                    listTopPadding -= currentItemTop;
                }
                j62Var.scrollBy(0, listTopPadding);
                return;
            case 21:
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z5 = ChatAttachAlertPhotoLayout.x1;
                t62 t62Var = ((ChatAttachAlertPhotoLayout) this.b).Q;
                if (t62Var != null) {
                    t62Var.setLayoutParams(layoutParams);
                    return;
                }
                return;
            case 22:
                g22 g22Var2 = (g22) this.c;
                int currentItemTop2 = g22Var2.getCurrentItemTop();
                int listTopPadding2 = g22Var2.getListTopPadding();
                fv fvVar = ((f72) this.b).r;
                if (currentItemTop2 > hm.L(7.0f)) {
                    listTopPadding2 -= currentItemTop2;
                }
                fvVar.scrollBy(0, listTopPadding2);
                return;
            case 23:
                w92 w92Var = (w92) this.b;
                hn hnVar = (hn) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(w92Var.h.getText());
                for (hn hnVar2 : (hn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hn.class)) {
                    if (hnVar2 == hnVar) {
                        int editTextSelectionEnd = w92Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(hnVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(hnVar2);
                        w92Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        t92 t92Var = w92Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        t92Var.setSelection(editTextSelectionEnd);
                        return;
                    }
                }
                return;
            case 24:
                w92 w92Var2 = (w92) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (w92Var2.X != null && tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    o79.f(-w92Var2.T, w92Var2.Y, w92Var2.X);
                    return;
                }
                String str2 = tL_error2.text;
                if (str2.equals("REACTIONS_TOO_MANY")) {
                    str2 = nd6.G(w92Var2.O, "ReactionMaxCountError", new Object[0]);
                }
                d41.b0(w92Var2).t(str2, null).j();
                return;
            case 25:
                hn hnVar3 = (hn) this.c;
                w92 w92Var3 = ((u92) this.b).g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(w92Var3.h.getText());
                for (hn hnVar4 : (hn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), hn.class)) {
                    if (hnVar4 == hnVar3) {
                        int editTextSelectionEnd2 = w92Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(hnVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(hnVar4);
                        w92Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        t92 t92Var2 = w92Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        t92Var2.setSelection(editTextSelectionEnd2);
                        return;
                    }
                }
                return;
            case 26:
                ja2 ja2Var = (ja2) this.b;
                ja2Var.getClass();
                ja2Var.presentFragment(q4b.e0((TLRPC.Chat) this.c, true));
                return;
            case 27:
                ya2 ya2Var = (ya2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                z = (tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) ? true : true;
                ya2Var.d0 = z;
                if (!z && ya2Var.getUserConfig().p() && !ya2Var.e0 && ya2Var.y != null) {
                    ya2Var.e0 = true;
                    ya2Var.h0();
                    ya2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new ka2(ya2Var, (byte) 1));
                    return;
                }
                return;
            case 28:
                ya2 ya2Var2 = (ya2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = ya2Var2.getMessagesController().i1(ya2Var2.a0);
                ya2Var2.i0 = ya2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new fo0(ya2Var2, str3, tL_channels_checkUsername, (byte) 18), 2);
                return;
            default:
                ((ab2) this.b).c.d();
                ((z41) this.c).run();
                return;
        }
    }
}
