package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.widget.ImageView;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class zh4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public zh4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        String str;
        byte b = this.a;
        SurfaceTexture surfaceTexture = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                vi4 vi4Var = (vi4) obj2;
                wd wdVar = (wd) obj;
                wg7 wg7Var = vi4Var.r;
                if (wdVar != null) {
                    try {
                        wdVar.dismiss();
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                vi4Var.getMessagesController().t4(wg7Var);
                gk7 messagesStorage = vi4Var.getMessagesStorage();
                messagesStorage.a.b(new od7(messagesStorage, wg7Var, (byte) 24));
                vi4Var.finishFragment();
                return;
            case 1:
                vi4 vi4Var2 = (vi4) obj2;
                vi4Var2.getClass();
                vi4Var2.s0(((TL_chatlists.TL_chatlists_exportedChatlistInvite) obj).invite);
                return;
            case 2:
                zi4 zi4Var = (zi4) obj2;
                tfb tfbVar = (tfb) obj;
                zi4Var.a();
                zi4Var.e(tfbVar);
                cj4 cj4Var = zi4Var.K;
                cj4Var.h1 = tfbVar;
                cj4Var.j();
                return;
            case 3:
                ((zi4) obj2).K.f1 = (bj4) obj;
                return;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLRPC.TL_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.f0(new jk4(filtersSetupActivity, (byte) 3));
                    return;
                }
                return;
            case 5:
                FiltersSetupActivity filtersSetupActivity2 = ((pk4) obj2).e;
                filtersSetupActivity2.getMessagesController().O0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(186, new Object[0]);
                return;
            case 6:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    return;
                } catch (Exception e2) {
                    taskCompletionSource.setException(e2);
                    return;
                }
            case 7:
                ((un4) obj2).e(0.0f, 240L, (Runnable) obj);
                return;
            case 8:
                ap4 ap4Var = (ap4) obj2;
                hl8 hl8Var = (hl8) obj;
                dl8 dl8Var = ap4Var.b;
                if (ap4Var.l == hl8Var) {
                    ImageView imageView = ap4Var.n;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        hl8Var.setFirstFrameCallback(new qo4(ap4Var, (byte) 4));
                    }
                    if (dl8Var.e0()) {
                        dl8Var.i();
                        return;
                    } else if (!dl8Var.g()) {
                        dl8Var.f(dl8Var.k());
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                ap4 ap4Var2 = (ap4) obj2;
                mkc mkcVar = (mkc) obj;
                ap4Var2.m();
                hl8 hl8Var2 = ap4Var2.l;
                ap4Var2.l = null;
                if (hl8Var2 != null) {
                    ul.D2(hl8Var2);
                    SurfaceTexture surfaceTexture2 = hl8Var2.a;
                    hl8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                mkcVar.a(surfaceTexture);
                return;
            case 10:
                ((tq4) obj2).q2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                return;
            case 11:
                ((yy1) obj2).a((e) obj);
                return;
            case 12:
                ((k15) obj2).j().g0((TLRPC.TL_error) obj, false);
                return;
            case 13:
                q15 q15Var = (q15) obj2;
                q15Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    q15Var.G.setVisibility(8);
                    return;
                }
                return;
            case 14:
                x55 x55Var = (x55) obj2;
                TLObject tLObject = (TLObject) obj;
                int i = x55Var.a;
                if (y55.b[i] == x55Var) {
                    if (tLObject instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                        qh7.s1(i).k4(starsStatus.users, false);
                        qh7.s1(i).d4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList = starsStatus.history;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str2 = x55Var.g;
                                if (str2 != null) {
                                    if (str2.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= x55Var.d - 120 && !y55.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (x55Var.g == null) {
                                String str3 = starsTransaction.id;
                                x55Var.g = str3;
                                HashSet e3 = y55.e(i);
                                if (e3.add(str3)) {
                                    if (e3.size() > 100) {
                                        Iterator it = e3.iterator();
                                        while (e3.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str3)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    qh7.s1(i).a4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e3)).apply();
                                }
                            }
                            x4b v = x4b.v(i, true);
                            int[] iArr = {0, 2};
                            for (int i3 = 0; i3 < 2; i3++) {
                                ArrayList arrayList2 = v.q[iArr[i3]];
                                int i4 = 0;
                                while (true) {
                                    if (i4 < arrayList2.size()) {
                                        if (starsTransaction.id.equals(((TL_stars.StarsTransaction) arrayList2.get(i4)).id)) {
                                            arrayList2.set(i4, starsTransaction);
                                        } else {
                                            i4++;
                                        }
                                    } else {
                                        arrayList2.add(0, starsTransaction);
                                    }
                                }
                            }
                            yt7.f(i).k(226, new Object[0]);
                            if (!starsTransaction.pending) {
                                x55Var.h = true;
                                x4b.v(i, true).L();
                                ou0.g(i).j(uic.h(i).e(), true);
                                c.D(i).M();
                                e eVar = (e) x55Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.Q() == eVar) {
                                    long j = x55Var.c;
                                    h41 b0 = h41.b0(eVar);
                                    String a0 = fg6.a0(null, null, 2131749264, c.w(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131749263, null));
                                    y55.f(spannableStringBuilder, "⚙", 2131232368, -1);
                                    y55.f(spannableStringBuilder, "💎", 2131231962, svb.v6);
                                    z31 L = b0.L(2131623990, a0, spannableStringBuilder, fg6.M0(2131747492, null), new fx1(eVar, (byte) 2));
                                    L.j = 5000;
                                    L.j();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    ul.f3(new t55(x55Var, (byte) 1), 4000L);
                    return;
                }
                return;
            case 15:
                c cVar = (c) obj2;
                c.S("enable backup: ready! getting secret phrase...");
                cVar.F(false, true, false, new lg2(cVar, (e1d) obj, (byte) 17));
                return;
            case 16:
                qh7.s1(((c) obj2).a).Z3((TLRPC.Updates) obj, false);
                return;
            case 17:
                c cVar2 = (c) obj2;
                p pVar = (p) obj;
                c.S("emulate disable backup: ready");
                if (cVar2.A() <= 0) {
                    pVar.a(500000L, null);
                    return;
                }
                WalletEngine2 walletEngine2 = cVar2.b;
                if (walletEngine2 == null) {
                    c.m("emulate disable backup: no engine!");
                    pVar.a(null, "NULL_ENGINE");
                    return;
                }
                walletEngine2.emulateRotateKey(new ox4(cVar2, pVar));
                return;
            case 18:
                boolean[] zArr = (boolean[]) obj2;
                c65 c65Var = (c65) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    c65Var.run();
                    return;
                }
                return;
            case 19:
                ((o75) obj2).h((TL_wallet.walletStakingInfo) obj);
                return;
            case 20:
                qh7.s1(((h95) obj2).a).Z3((TLRPC.Updates) obj, false);
                return;
            case 21:
                u95 u95Var = (u95) obj2;
                mp7 mp7Var = (mp7) obj;
                if (!u95Var.e) {
                    mp7Var.c0 = true;
                    Runnable runnable = u95Var.g;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = ((td5) obj2).N3;
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    if (((te5) arrayList4.get(i5)).x != null) {
                        arrayList3.remove(((te5) arrayList4.get(i5)).x);
                    }
                }
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    re2 re2Var = (re2) arrayList3.get(i6);
                    if (re2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, re2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(re2Var.a, re2Var.b);
                    }
                }
                return;
            case 23:
                td5 td5Var = (td5) obj2;
                yt7.f(td5Var.j1.a).k(78, 6, ((TLRPC.TL_error) obj).text);
                td5Var.dismiss();
                return;
            case 24:
                ((GroupCallMessagesController) obj2).lambda$sendCallMessage$5((String) obj);
                return;
            case 25:
                te5 te5Var = (te5) obj2;
                Bitmap bitmap = (Bitmap) obj;
                HashMap hashMap = te5Var.G.h;
                re2 re2Var2 = te5Var.x;
                boolean z = re2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = re2Var2.a;
                if (z) {
                    str = groupCallParticipant.presentationEndpoint;
                } else {
                    str = groupCallParticipant.videoEndpoint;
                }
                hashMap.put(str, bitmap);
                return;
            case 26:
                te5 te5Var2 = (te5) obj;
                ((vf5) obj2).getClass();
                te5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new re5(te5Var2, (byte) 4)).setDuration(150L).start();
                return;
            case 27:
                ((wh5) obj2).g0((TLRPC.TL_error) obj);
                return;
            case 28:
                TLObject tLObject2 = (TLObject) obj;
                wh5 wh5Var = ((rh5) obj2).a.h;
                if (tLObject2 != null) {
                    wh5Var.i0((TLRPC.TL_messages_stickerSet) tLObject2);
                    return;
                } else {
                    wh5Var.i0(null);
                    return;
                }
            default:
                rh5 rh5Var = (rh5) obj2;
                String str4 = (String) obj;
                sh5 sh5Var = rh5Var.a;
                sh5Var.e = str4;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str4;
                sh5Var.c = sh5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new vy3(rh5Var, str4, (byte) 10), 66);
                return;
        }
    }
}
