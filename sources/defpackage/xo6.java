package defpackage;

import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class xo6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public xo6(i57 i57Var, g47 g47Var, Runnable runnable) {
        this.a = (byte) 17;
        this.b = i57Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        vh7 vh7Var;
        long U;
        long S;
        float f;
        float N;
        float f2;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        int i;
        x07 x07Var;
        z00 z00Var;
        d73 d73Var;
        int i2;
        boolean z;
        dfc dfcVar;
        mla mlaVar;
        boolean z2;
        float f3 = 1.0f;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        int i3 = 2;
        int i4 = 0;
        switch (this.a) {
            case 0:
                bp6 bp6Var = (bp6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (bp6Var.o()) {
                    de deVar = new de(3, null, bp6Var.getContext());
                    deVar.setOnCancelListener(new ht0(cancellationTokenSource, (byte) 12));
                    deVar.show();
                    bp6Var.e0 = deVar;
                    return;
                }
                return;
            case 1:
                ((fp6) this.b).a0((de) this.c);
                return;
            case 2:
                or6 or6Var = (or6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                or6Var.d0 = false;
                if (tL_error == null) {
                    gr6 l0 = or6Var.l0();
                    or6Var.k0.clear();
                    or6Var.n0(l0);
                    return;
                }
                return;
            case 3:
                or6 or6Var2 = ((fr6) this.b).a;
                gr6 l02 = or6Var2.l0();
                or6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) ((TLObject) this.c));
                TLRPC.ChatFull chatFull = or6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    or6Var2.getMessagesStorage().A1(or6Var2.d.invitesCount, or6Var2.n);
                }
                or6Var2.n0(l02);
                return;
            case 4:
                File file = (File) this.b;
                byte[] bArr = (byte[]) this.c;
                File file2 = new File(file.getPath() + ".tmp");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    fileOutputStream.write(bArr);
                    fileOutputStream.close();
                    file2.renameTo(file);
                    return;
                } catch (IOException e) {
                    zf4.g(e, true);
                    return;
                }
            case 5:
                bu6 bu6Var = (bu6) this.b;
                if (!((boolean[]) this.c)[0] && (vh7Var = bu6Var.R) != null) {
                    vh7Var.run();
                }
                bu6Var.R = null;
                return;
            case 6:
                MediaController mediaController = (MediaController) this.b;
                File file3 = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                try {
                    int i5 = mediaController.l0 + 1;
                    mediaController.l0 = i5;
                    ctc ctcVar = mediaController.k0;
                    if (ctcVar != null) {
                        ctcVar.l0();
                    }
                    ctc ctcVar2 = new ctc(false, false);
                    mediaController.k0 = ctcVar2;
                    ctcVar2.K = new qd(mediaController, i5, (byte) 9);
                    ctcVar2.i0(Uri.fromFile(file3), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    ctc ctcVar3 = mediaController.k0;
                    if (ctcVar3 != null) {
                        ctcVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
            case 7:
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                uf4.I(((k5) this.b).a).a0((TLRPC.TL_document) this.c, null, 1, 1);
                return;
            case 8:
                ConcurrentHashMap concurrentHashMap3 = MediaController.K1;
                ((MediaController) this.b).P((fc7) this.c, true);
                return;
            case 9:
                w03 w03Var = (w03) this.b;
                fc7 fc7Var = (fc7) this.c;
                MediaController mediaController2 = (MediaController) w03Var.c;
                ctc ctcVar4 = mediaController2.j0;
                if ((ctcVar4 != null || mediaController2.F0 != null) && !mediaController2.h0) {
                    try {
                        ctc ctcVar5 = mediaController2.F0;
                        if (ctcVar5 != null) {
                            U = ctcVar5.U();
                            S = ((MediaController) w03Var.c).F0.S();
                            if (S >= 0 && U > 0) {
                                float f4 = (float) U;
                                N = ((float) ((MediaController) w03Var.c).F0.N()) / f4;
                                f2 = ((float) S) / f4;
                                if (f2 >= 1.0f) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            U = ctcVar4.U();
                            S = ((MediaController) w03Var.c).j0.S();
                            if (U >= 0) {
                                f = ((float) S) / ((float) U);
                            } else {
                                f = 0.0f;
                            }
                            N = ((float) ((MediaController) w03Var.c).j0.N()) / ((float) U);
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) w03Var.c).u0 == 0.0f) {
                                f2 = f;
                            } else {
                                return;
                            }
                        }
                        MediaController mediaController3 = (MediaController) w03Var.c;
                        fc7Var.j0 = (int) (U / 1000);
                        fc7Var.b0 = f2;
                        fc7Var.i0 = (int) (S / 1000);
                        fc7Var.e0 = S;
                        fc7Var.f0 = U;
                        fc7Var.g0 = N;
                        if (f2 >= 0.0f && mediaController3.o0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController4 = (MediaController) w03Var.c;
                            if (elapsedRealtime - mediaController4.p0 >= 1000) {
                                String str = mediaController4.o0;
                                mediaController4.p0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new jv6(str, f2, (byte) 0));
                            }
                        }
                        xw7.f(fc7Var.K1).k(151, Integer.valueOf(fc7Var.i1()), Float.valueOf(f2));
                        return;
                    } catch (Exception e3) {
                        zf4.g(e3, true);
                        return;
                    }
                }
                return;
            case 10:
                sv6 sv6Var = (sv6) this.b;
                fc7 fc7Var2 = (fc7) this.c;
                TLRPC.Document I0 = fc7Var2.I0();
                TLRPC.Document document = fc7Var2.m3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    sv6Var.d.put(uf4.t(null, I0), fc7Var2);
                    uf4 I = uf4.I(sv6Var.a.a);
                    if (!fc7.d6(fc7Var2.k)) {
                        i3 = 0;
                    }
                    I.a0(I0, fc7Var2, 3, i3);
                    return;
                }
                return;
            case 11:
                Runnable runnable = (Runnable) this.c;
                if (((AtomicInteger) this.b).decrementAndGet() == 0 && runnable != null) {
                    bm.g3(runnable);
                    return;
                }
                return;
            case 12:
                boolean[] zArr = (boolean[]) this.b;
                ly6 ly6Var = (ly6) this.c;
                if (!zArr[0]) {
                    ly6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 13:
                uz6 uz6Var = (uz6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = uz6Var.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        uz6Var.P0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        bm.g3(new pw6(uz6Var, tL_messages_stickerSet, (byte) 1));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    zf4.g(th, true);
                    return;
                }
            case 14:
                uz6 uz6Var2 = (uz6) this.b;
                TLRPC.TL_contacts_topPeers tL_contacts_topPeers = (TLRPC.TL_contacts_topPeers) this.c;
                try {
                    uz6Var2.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    uz6Var2.getMessagesStorage().b.beginTransaction();
                    uz6Var2.getMessagesStorage().q1(tL_contacts_topPeers.users, tL_contacts_topPeers.chats, false, false);
                    SQLitePreparedStatement executeFast = uz6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i6 = 0; i6 < tL_contacts_topPeers.categories.size(); i6++) {
                        TLRPC.TL_topPeerCategoryPeers tL_topPeerCategoryPeers = tL_contacts_topPeers.categories.get(i6);
                        TLRPC.TopPeerCategory topPeerCategory = tL_topPeerCategoryPeers.category;
                        if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsInline) {
                            i = 1;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsApp) {
                            i = 2;
                        } else if (topPeerCategory instanceof TLRPC.TL_topPeerCategoryBotsGuestChat) {
                            i = 3;
                        } else {
                            i = 0;
                        }
                        for (int i7 = 0; i7 < tL_topPeerCategoryPeers.peers.size(); i7++) {
                            TLRPC.TL_topPeer tL_topPeer = tL_topPeerCategoryPeers.peers.get(i7);
                            executeFast.requery();
                            executeFast.bindLong(1, fc7.F1(tL_topPeer.peer));
                            executeFast.bindInteger(2, i);
                            executeFast.bindDouble(3, tL_topPeer.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    uz6Var2.getMessagesStorage().b.commitTransaction();
                    bm.g3(new tw6(uz6Var2, (byte) 6));
                    return;
                } catch (Exception e4) {
                    zf4.g(e4, true);
                    return;
                }
            case 15:
                ArrayList arrayList = ((uz6) ((dx4) this.b).c).B0;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.c);
                return;
            case 16:
                ArrayList arrayList2 = ((uz6) ((jr) this.b).d).B0;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.c);
                xw7.e().k(306, new Object[0]);
                return;
            case 17:
                ((i57) this.b).getClass();
                ((Runnable) this.c).run();
                return;
            case 18:
                i57 i57Var = (i57) this.b;
                br8 br8Var = (br8) this.c;
                z57 z57Var = i57Var.h;
                i57Var.t = br8Var;
                tv6 tv6Var = new tv6(i57Var, br8Var);
                br8Var.y(tv6Var);
                i57Var.u = tv6Var;
                try {
                    z57Var.l.p(0, br8Var);
                } catch (RemoteException e5) {
                    rtd.d("MediaSessionImpl", "Exception in using media1 API", e5);
                }
                ((q47) z57Var.p.b).a.setActive(true);
                a94 U2 = br8Var.U();
                hla R0 = br8Var.R0();
                pq8 Q0 = br8Var.Q0();
                pq8 Q02 = br8Var.Q0();
                bq8 f5 = br8Var.f();
                int x0 = br8Var.x0();
                boolean F0 = br8Var.F0();
                buc B = br8Var.B();
                y4c T0 = br8Var.T0();
                if (br8Var.m0(18)) {
                    x07Var = br8Var.g0();
                } else {
                    x07Var = x07.M;
                }
                x07 x07Var2 = x07Var;
                if (br8Var.m0(22)) {
                    f3 = br8Var.D();
                }
                float f6 = f3;
                if (br8Var.m0(21)) {
                    z00Var = br8Var.F();
                } else {
                    z00Var = z00.i;
                }
                z00 z00Var2 = z00Var;
                if (br8Var.m0(28)) {
                    d73Var = br8Var.h0();
                } else {
                    d73Var = d73.d;
                }
                d73 d73Var2 = d73Var;
                ph3 H = br8Var.H();
                if (br8Var.m0(23)) {
                    i2 = br8Var.l();
                } else {
                    i2 = 0;
                }
                if (br8Var.m0(23) && br8Var.z0()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean s = br8Var.s();
                int v0 = br8Var.v0();
                int h = br8Var.h();
                boolean i8 = br8Var.i();
                boolean g = br8Var.g();
                x07 U0 = br8Var.U0();
                long O0 = br8Var.O0();
                long X = br8Var.X();
                long x = br8Var.x();
                if (br8Var.m0(30)) {
                    dfcVar = br8Var.f0();
                } else {
                    dfcVar = dfc.b;
                }
                i57Var.s = new xq8(U2, 0, R0, Q0, Q02, 0, f5, x0, F0, B, T0, 0, x07Var2, f6, 1.0f, z00Var2, 0, d73Var2, H, i2, z, s, 1, v0, h, i8, g, U0, O0, X, x, dfcVar, br8Var.G0());
                i57Var.f(br8Var.q());
                return;
            case 19:
                zu5 zu5Var = (zu5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    mlaVar = (mla) zu5Var.a;
                    vaf.l(mlaVar, "SessionResult must not be null");
                } catch (InterruptedException e6) {
                    e = e6;
                    rtd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    mlaVar = new mla(-1);
                } catch (CancellationException e7) {
                    rtd.g("MediaSessionLegacyStub", "Custom command cancelled", e7);
                    mlaVar = new mla(1);
                } catch (ExecutionException e8) {
                    e = e8;
                    rtd.g("MediaSessionLegacyStub", "Custom command failed", e);
                    mlaVar = new mla(-1);
                }
                resultReceiver.send(mlaVar.a, mlaVar.b);
                return;
            case 20:
                ((cw2) this.b).accept((j77) this.c);
                return;
            case 21:
                n7 n7Var = (n7) this.c;
                ((n02) this.b).s0(true);
                n7Var.requestFocus();
                bm.g3(new b06(n7Var, (byte) 3));
                return;
            case 22:
                p87 p87Var = (p87) this.b;
                d87 d87Var = (d87) this.c;
                int i9 = p87Var.k;
                e eVar = p87Var.g;
                TLRPC.TL_chatInviteImporter importer = d87Var.getImporter();
                p87Var.r = importer;
                LongSparseArray longSparseArray = p87Var.d;
                TLRPC.User user = (TLRPC.User) longSparseArray.get(importer.user_id);
                if (user != null) {
                    eVar.getMessagesController().l4(user, false, false);
                    Point point = bm.q;
                    if (point.x > point.y) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (user.photo != null && !z2) {
                        if (p87Var.s == null) {
                            o87 o87Var = new o87(p87Var, eVar.getParentActivity(), (bi9) d87Var.getParent(), eVar.getResourceProvider(), p87Var.a);
                            p87Var.s = o87Var;
                            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = p87Var.r;
                            mf0 avatarImageView = d87Var.getAvatarImageView();
                            TextView textView = o87Var.e;
                            y39 y39Var = o87Var.h;
                            o87Var.r = tL_chatInviteImporter;
                            o87Var.w = avatarImageView;
                            TLRPC.User Z1 = pk7.u1(i9).Z1(Long.valueOf(tL_chatInviteImporter.user_id));
                            gu5 m = gu5.m(i9, 0, Z1);
                            gu5 m2 = gu5.m(i9, 1, Z1);
                            if (pk7.u1(i9).a2(tL_chatInviteImporter.user_id) == null) {
                                pk7.u1(i9).q3(0, Z1, false);
                            }
                            y39Var.setParentAvatarImage(avatarImageView);
                            y39Var.M(tL_chatInviteImporter.user_id, true);
                            y39Var.H(null, m, m2, true);
                            o87Var.d.setText(moc.r((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id)));
                            textView.setText(tL_chatInviteImporter.about);
                            if (TextUtils.isEmpty(tL_chatInviteImporter.about)) {
                                i4 = 8;
                            }
                            textView.setVisibility(i4);
                            o87Var.E.requestLayout();
                            p87Var.s.setOnDismissListener(new o1(p87Var, (byte) 27));
                            p87Var.s.show();
                            return;
                        }
                        return;
                    }
                    p87Var.b = true;
                    eVar.dismissCurrentDialog();
                    Bundle bundle = new Bundle();
                    ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                    bundle.putLong("user_id", user.id);
                    bundle.putBoolean("removeFragmentOnChatOpen", false);
                    eVar.presentFragment(profileActivity);
                    return;
                }
                return;
            case 23:
                fc7 fc7Var3 = (fc7) this.b;
                fc7Var3.n = (TLRPC.Document) this.c;
                xw7.f(fc7Var3.K1).k(119, fc7Var3);
                return;
            case 24:
                pe7 pe7Var = (pe7) this.b;
                TL_stats.TL_statsGraphError tL_statsGraphError = (TL_stats.TL_statsGraphError) this.c;
                if (pe7Var.getParentActivity() != null) {
                    Toast.makeText(pe7Var.getParentActivity(), tL_statsGraphError.error, 1).show();
                    return;
                }
                return;
            case 25:
                TL_update.TL_updateServiceNotification tL_updateServiceNotification = (TL_update.TL_updateServiceNotification) this.c;
                ((pk7) this.b).getNotificationCenter().k(78, 2, tL_updateServiceNotification.message, tL_updateServiceNotification.type);
                return;
            case 26:
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) this.c;
                ((pk7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.FALSE);
                return;
            case 27:
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) this.c;
                ((pk7) this.b).getNotificationCenter().k(179, Long.valueOf(tL_updateDeleteGroupCallMessages.call.id), tL_updateDeleteGroupCallMessages, Boolean.FALSE);
                return;
            case 28:
                TL_update.TL_updateUserTyping tL_updateUserTyping = (TL_update.TL_updateUserTyping) this.c;
                ((pk7) this.b).getNotificationCenter().k(305, Long.valueOf(tL_updateUserTyping.user_id), tL_updateUserTyping.action);
                return;
            default:
                TL_update.TL_updateChatUserTyping tL_updateChatUserTyping = (TL_update.TL_updateChatUserTyping) this.c;
                ((pk7) this.b).getNotificationCenter().k(305, Long.valueOf(-tL_updateChatUserTyping.chat_id), tL_updateChatUserTyping.action);
                return;
        }
    }

    public xo6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
