package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.text.Editable;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;
import org.telegram.ui.o;
public final class wj7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public wj7(vx vxVar, int i, int[] iArr, int[] iArr2) {
        this.a = (byte) 6;
        this.c = vxVar;
        this.b = i;
        this.d = iArr2;
    }

    @Override
    public final void run() {
        int i;
        UndoView undoView = null;
        switch (this.a) {
            case 0:
                gk7 gk7Var = (gk7) this.c;
                int i2 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                try {
                    long j = message.id;
                    if (k97.b4(message)) {
                        i2 = 5;
                    } else if (k97.d5(message)) {
                        i2 = 9;
                    }
                    SQLiteDatabase sQLiteDatabase = gk7Var.b;
                    if (i2 == 9) {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE welcome_messages SET send_state = 2 WHERE mid = " + j + " AND dialog_id = " + k97.B0(message)).stepThis().dispose();
                        return;
                    } else if (i2 == 5) {
                        Locale locale2 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE quick_replies_messages SET send_state = 2 WHERE mid = " + j + " AND topic_id = " + k97.I1(gk7Var.currentAccount, message)).stepThis().dispose();
                        return;
                    } else if (i2 == 1) {
                        Locale locale3 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE scheduled_messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + k97.B0(message)).stepThis().dispose();
                        return;
                    } else {
                        Locale locale4 = Locale.US;
                        sQLiteDatabase.executeFast("UPDATE messages_v2 SET send_state = 2 WHERE mid = " + j + " AND uid = " + k97.B0(message)).stepThis().dispose();
                        gk7Var.b.executeFast("UPDATE messages_topics SET send_state = 2 WHERE mid = " + j + " AND uid = " + k97.B0(message)).stepThis().dispose();
                        return;
                    }
                } catch (Exception e) {
                    gk7Var.p(e, true);
                    return;
                }
            case 1:
                int i3 = this.b;
                Context context = (Context) this.c;
                qy0[] qy0VarArr = (qy0[]) this.d;
                String str = qh7.s1(i3).n4.k3.f;
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    str = "https://".concat(str);
                }
                q11.u(context, str);
                qy0VarArr[0].dismiss();
                return;
            case 2:
                ((int[]) this.c)[0] = this.b;
                ((ie7) this.d).run();
                return;
            case 3:
                o oVar = (o) this.c;
                int i4 = this.b;
                HashMap hashMap = new HashMap(oVar.v0[0].c.x);
                ArrayList arrayList = new ArrayList(oVar.v0[0].c.y);
                oVar.X0 = null;
                Utilities.g.b(new hc7(oVar, arrayList, hashMap, (String) this.d, i4, (byte) 4));
                return;
            case 4:
                int i5 = this.b;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.c;
                qh7.s1(i5).k4(tL_chatInviteJoinResultWebView.users, false);
                er0.b(i5).c(-((TLRPC.Chat) this.d).id, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 5:
                o oVar2 = (o) this.c;
                int i6 = this.b;
                nu nuVar = (nu) this.d;
                if (oVar2.J0 == i6 && oVar2.H0 != 0) {
                    ConnectionsManager.getInstance(oVar2.Y).cancelRequest(oVar2.H0, false);
                    oVar2.H0 = 0;
                }
                if (oVar2.O0 == nuVar) {
                    oVar2.O0 = null;
                    return;
                }
                return;
            case 6:
                vx vxVar = (vx) this.c;
                vxVar.L = this.b;
                vxVar.K = (int[]) this.d;
                vxVar.N.d0();
                return;
            case 7:
                int[] iArr = (int[]) this.c;
                int i7 = this.b;
                ut7[] ut7VarArr = (ut7[]) this.d;
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i7).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                }
                if (ut7VarArr[0] != null) {
                    yt7.f(i7).n(ut7VarArr[0], 62);
                    ut7VarArr[0] = null;
                    return;
                }
                return;
            case 8:
                v51 v51Var = (v51) this.c;
                v51Var.b.add(this.b, (TL_account.TL_businessChatLink) this.d);
                yt7.f(v51Var.a).k(128, new Object[0]);
                return;
            case 9:
                int i8 = this.b;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
                Uri parse = Uri.parse((String) this.c);
                tL_inputGroupCallSlug.slug = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
                xsc.g(LaunchActivity.H1, i8, tL_inputGroupCallSlug, false, null, null);
                ((qy0[]) this.d)[0].dismiss();
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$11(this.b, (SurfaceTexture) this.d);
                return;
            case 11:
                ((CameraView) this.c).lambda$createCamera$10((CameraView.CameraGLThread) this.d, this.b);
                return;
            case 12:
                int i9 = this.b;
                uz uzVar = (uz) this.d;
                ((gw1) this.c).A0.A0(0, i9, null);
                if (!ul.G3(uzVar)) {
                    uzVar.clearFocus();
                    uzVar.requestFocus();
                }
                ul.f3(new up1(uzVar, (byte) 0), 100L);
                return;
            case 13:
                int i10 = this.b;
                k97 messageObject = ((km1) this.d).getMessageObject();
                gw1 gw1Var = ((ku1) this.c).a.R;
                int f1 = messageObject.f1();
                if (k97.B0(messageObject.k) == gw1Var.d7) {
                    i = 1;
                } else {
                    i = 0;
                }
                gw1Var.k(i10, f1, true, i, true, 0);
                return;
            case 14:
                w32 w32Var = (w32) this.c;
                TLObject tLObject = (TLObject) this.d;
                int i11 = this.b;
                if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                    TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                    w32Var.N = tL_webViewResultUrl.query_id;
                    w32Var.J.q(i11, tL_webViewResultUrl.url, tL_webViewResultUrl.same_origin);
                    ul.e3(w32Var.h0);
                    return;
                }
                return;
            case 15:
                wyc.O0(this.b, (nvb) this.d, ((u52) this.c).getContext());
                return;
            case 16:
                t82 t82Var = (t82) this.c;
                int i12 = this.b;
                View view = (View) this.d;
                t82Var.k0 = 0;
                t82Var.j0 = i12;
                if (view instanceof ksb) {
                    t82Var.i0((ksb) view, true);
                    return;
                } else {
                    t82Var.K.g(t82Var.U0);
                    return;
                }
            case 17:
                ma2 ma2Var = (ma2) this.c;
                um umVar = (um) this.d;
                int i13 = this.b;
                Editable text = ma2Var.h.getText();
                int spanStart = text.getSpanStart(umVar);
                int spanEnd = text.getSpanEnd(umVar);
                int i14 = spanEnd - spanStart;
                if (spanStart != -1 && spanEnd != -1) {
                    ma2Var.h.getText().delete(spanStart, spanEnd);
                    ja2 ja2Var = ma2Var.h;
                    ja2Var.setSelection(Math.min(i13 - i14, ja2Var.getText().length()));
                    return;
                }
                return;
            case 18:
                int i15 = this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                xl3 xl3Var = ((zk3) this.c).k0;
                ArrayList arrayList2 = xl3Var.T1;
                if (arrayList2 != null && i15 >= 0 && i15 < arrayList2.size()) {
                    xl3Var.T1.add(i15, dialog);
                    xl3Var.f0[0].b(true);
                    return;
                }
                return;
            case 19:
                vl3 vl3Var = (vl3) this.c;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) this.d;
                int i16 = this.b;
                wl3 wl3Var = vl3Var.h;
                xl3 xl3Var2 = vl3Var.i;
                xl3Var2.U1 = true;
                xl3Var2.getMessagesController().b(0, i16, dialog2.id);
                xl3Var2.U1 = false;
                ArrayList W0 = xl3Var2.getMessagesController().W0(0);
                int indexOf = W0.indexOf(dialog2);
                if (indexOf >= 0) {
                    ArrayList W02 = xl3Var2.getMessagesController().W0(1);
                    if (!W02.isEmpty() || indexOf != 1) {
                        xl3Var2.U4(true, true);
                        wl3Var.y.D();
                        wl3Var.b(true);
                        xl3Var2.H2();
                    }
                    if (W02.isEmpty()) {
                        W0.remove(0);
                        if (indexOf == 1) {
                            xl3Var2.U4(true, true);
                            wl3Var.b(true);
                            xl3Var2.H2();
                            return;
                        }
                        if (!xl3Var2.T1.isEmpty()) {
                            xl3Var2.T1.remove(0);
                        }
                        wl3Var.y.D();
                        wl3Var.b(true);
                        return;
                    }
                    return;
                }
                wl3Var.b(false);
                return;
            case 20:
                j4a j4aVar = (j4a) this.c;
                int i17 = this.b;
                String str2 = (String) this.d;
                int i18 = j4aVar.t0;
                j4aVar.r = null;
                if (i17 == j4aVar.e0) {
                    if (j4aVar.n >= 0) {
                        ConnectionsManager.getInstance(i18).cancelRequest(j4aVar.n, true);
                    }
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 3;
                    tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    j4aVar.n = ConnectionsManager.getInstance(i18).sendRequest(tL_channels_searchPosts, new dg7(j4aVar, i17, str2, (byte) 4));
                    return;
                }
                return;
            case 21:
                int i19 = this.b;
                int[] iArr2 = (int[]) this.c;
                up3 up3Var = (up3) this.d;
                yt7 f = yt7.f(i19);
                for (int i20 : iArr2) {
                    f.n(up3Var, i20);
                }
                return;
            case 22:
                ss3 ss3Var = (ss3) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = ss3Var.H;
                TLRPC.Document F0 = ((k97) this.d).F0();
                for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                    TLRPC.Document F02 = ((k97) arrayList3.get(i22)).F0();
                    if (F02 == null || (F0 != null && F02.id == F0.id)) {
                        arrayList3.remove(i22);
                        ss3Var.getNotificationCenter().k(310, new Object[0]);
                        if (i21 == 0) {
                            yt7.e().k(298, 1, fg6.a0("MessageNotFound", null, 2131748296, new Object[0]));
                            return;
                        } else if (i21 == -1) {
                            LaunchActivity.E(2);
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 23:
                qm6 qm6Var = (qm6) this.d;
                int i23 = this.b;
                e eVar = ((i04) this.c).Q2.i1;
                if (eVar instanceof gw1) {
                    gw1 gw1Var2 = (gw1) eVar;
                    gw1Var2.i6();
                    undoView = gw1Var2.N3;
                } else if (eVar instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar).M;
                }
                UndoView undoView2 = undoView;
                if (undoView2 != null) {
                    if (qm6Var.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) qm6Var.n(0)).id, Integer.valueOf(i23), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i23), Integer.valueOf(qm6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                t34 t34Var = (t34) this.c;
                wd[] wdVarArr = (wd[]) this.d;
                int i24 = this.b;
                wd wdVar = wdVarArr[0];
                if (wdVar != null) {
                    wdVar.setOnCancelListener(new ku0(t34Var, i24, (byte) 5));
                    wdVarArr[0].show();
                    return;
                }
                return;
            case 25:
                FfmpegAudioWaveformLoader.b((FfmpegAudioWaveformLoader) this.c, (String) this.d, this.b);
                return;
            case 26:
                FfmpegAudioWaveformLoader.c((FfmpegAudioWaveformLoader) this.c, (short[]) this.d, this.b);
                return;
            case 27:
                int i25 = this.b;
                e eVar2 = (e) this.c;
                TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions tL_chatlists_getLeaveChatlistSuggestions = new TL_chatlists.TL_chatlists_getLeaveChatlistSuggestions();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_getLeaveChatlistSuggestions.chatlist = tL_inputChatlistDialogFilter;
                tL_inputChatlistDialogFilter.filter_id = i25;
                eVar2.getConnectionsManager().sendRequest(tL_chatlists_getLeaveChatlistSuggestions, new dg7(eVar2, i25, (mkc) this.d, (byte) 7));
                return;
            case 28:
                ((View) this.d).postOnAnimation(new kn3((r34) this.c, this.b, (byte) 10));
                return;
            default:
                int i26 = this.b;
                b85 b85Var = ((a85) this.c).c;
                if (b85Var.c((e7d) this.d, i26)) {
                    b85Var.f("invalid streaming JSON");
                    return;
                }
                return;
        }
    }

    public wj7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    public wj7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public wj7(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
