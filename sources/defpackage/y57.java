package defpackage;

import android.graphics.Point;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class y57 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public y57(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        gka gkaVar;
        boolean z;
        byte b = this.a;
        int i = 8;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ResultReceiver resultReceiver = (ResultReceiver) obj;
                try {
                    gkaVar = (gka) ((uu5) obj2).a;
                    wyh.l(gkaVar, "SessionResult must not be null");
                } catch (InterruptedException e) {
                    e = e;
                    tgg.h("MediaSessionLegacyStub", "Custom command failed", e);
                    gkaVar = new gka(-1);
                } catch (CancellationException e2) {
                    tgg.h("MediaSessionLegacyStub", "Custom command cancelled", e2);
                    gkaVar = new gka(1);
                } catch (ExecutionException e3) {
                    e = e3;
                    tgg.h("MediaSessionLegacyStub", "Custom command failed", e);
                    gkaVar = new gka(-1);
                }
                resultReceiver.send(gkaVar.a, gkaVar.b);
                return;
            case 1:
                ((ov2) obj2).accept((l77) obj);
                return;
            case 2:
                l7 l7Var = (l7) obj;
                ((s02) obj2).s0(true);
                l7Var.requestFocus();
                nm.h3(new d06(l7Var, (byte) 3));
                return;
            case 3:
                q87 q87Var = (q87) obj2;
                f87 f87Var = (f87) obj;
                int i2 = q87Var.k;
                e eVar = q87Var.g;
                myb importer = f87Var.getImporter();
                q87Var.r = importer;
                LongSparseArray longSparseArray = q87Var.d;
                k2d k2dVar = (k2d) longSparseArray.get(importer.user_id);
                if (k2dVar != null) {
                    eVar.getMessagesController().n4(k2dVar, false, false);
                    Point point = nm.q;
                    if (point.x > point.y) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (k2dVar.photo != null && !z) {
                        if (q87Var.s == null) {
                            p87 p87Var = new p87(q87Var, eVar.getParentActivity(), (ch9) f87Var.getParent(), eVar.getResourceProvider(), q87Var.a);
                            q87Var.s = p87Var;
                            myb mybVar = q87Var.r;
                            cg0 avatarImageView = f87Var.getAvatarImageView();
                            p87Var.r = mybVar;
                            p87Var.w = avatarImageView;
                            k2d b2 = mk7.w1(i2).b2(Long.valueOf(mybVar.user_id));
                            au5 m = au5.m(i2, 0, b2);
                            au5 m2 = au5.m(i2, 1, b2);
                            if (mk7.w1(i2).c2(mybVar.user_id) == null) {
                                mk7.w1(i2).r3(0, b2, false);
                            }
                            j39 j39Var = p87Var.h;
                            j39Var.setParentAvatarImage(avatarImageView);
                            j39Var.M(mybVar.user_id, true);
                            j39Var.H(null, m, m2, true);
                            p87Var.d.setText(faf.r((k2d) longSparseArray.get(mybVar.user_id)));
                            String str = mybVar.about;
                            TextView textView = p87Var.e;
                            textView.setText(str);
                            if (!TextUtils.isEmpty(mybVar.about)) {
                                i = 0;
                            }
                            textView.setVisibility(i);
                            p87Var.H.requestLayout();
                            q87Var.s.setOnDismissListener(new n1(q87Var, (byte) 27));
                            q87Var.s.show();
                            return;
                        }
                        return;
                    }
                    q87Var.b = true;
                    eVar.dismissCurrentDialog();
                    Bundle bundle = new Bundle();
                    ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                    bundle.putLong("user_id", k2dVar.id);
                    bundle.putBoolean("removeFragmentOnChatOpen", false);
                    eVar.presentFragment(profileActivity);
                    return;
                }
                return;
            case 4:
                dc7 dc7Var = (dc7) obj2;
                dc7Var.n = (TLRPC.Document) obj;
                ex7.f(dc7Var.K1).k(119, dc7Var);
                return;
            case 5:
                je7 je7Var = (je7) obj2;
                buc bucVar = (buc) obj;
                if (je7Var.getParentActivity() != null) {
                    Toast.makeText(je7Var.getParentActivity(), bucVar.error, 1).show();
                    return;
                }
                return;
            case 6:
                mk7 mk7Var = (mk7) obj2;
                zkd zkdVar = (zkd) obj;
                mk7Var.n1.clear();
                mk7Var.u1.clear();
                mk7Var.o4(zkdVar.users, false);
                mk7Var.h4(zkdVar.chats, false);
                return;
            case 7:
                mk7 mk7Var2 = (mk7) obj2;
                nyc nycVar = (nyc) obj;
                long[] h2 = mk7Var2.getMessagesStorage().h2(nycVar.random_id, 0L, null, nycVar.id, 0, -1, 0);
                if (h2 != null) {
                    nm.h3(new un6(mk7Var2, h2, nycVar, (byte) 24));
                    return;
                }
                return;
            case 8:
                u0d u0dVar = (u0d) obj;
                ((mk7) obj2).getNotificationCenter().k(78, 2, u0dVar.message, u0dVar.type);
                return;
            case 9:
                eyc eycVar = (eyc) obj;
                ((mk7) obj2).getNotificationCenter().k(179, Long.valueOf(eycVar.call.id), eycVar, Boolean.FALSE);
                return;
            case 10:
                axc axcVar = (axc) obj;
                ((mk7) obj2).getNotificationCenter().k(179, Long.valueOf(axcVar.call.id), axcVar, Boolean.FALSE);
                return;
            case 11:
                p1d p1dVar = (p1d) obj;
                ((mk7) obj2).getNotificationCenter().k(306, Long.valueOf(p1dVar.user_id), p1dVar.action);
                return;
            case 12:
                uwc uwcVar = (uwc) obj;
                ((mk7) obj2).getNotificationCenter().k(306, Long.valueOf(-uwcVar.chat_id), uwcVar.action);
                return;
            case 13:
                mk7 mk7Var3 = (mk7) obj2;
                e9d e9dVar = (e9d) obj;
                mk7Var3.o4(e9dVar.users, false);
                mk7Var3.h4(e9dVar.chats, false);
                return;
            case 14:
                ((mk7) obj2).getNotificationCenter().k(78, 4, ((kcd) obj).terms_of_service);
                return;
            case 15:
                ecd ecdVar = (ecd) obj;
                ((mk7) obj2).q(ecdVar.pending_suggestions, ecdVar.dismissed_suggestions, ecdVar.custom_pending_suggestion);
                return;
            case 16:
                ((mk7) obj2).Y2((fbd) obj);
                return;
            case 17:
                mk7 mk7Var4 = (mk7) obj2;
                vkd vkdVar = (vkd) obj;
                mk7Var4.o4(vkdVar.users, false);
                mk7Var4.h4(vkdVar.chats, false);
                return;
            case 18:
                mk7 mk7Var5 = (mk7) obj2;
                s45 s45Var = (s45) obj;
                if (s45Var != null) {
                    s45Var.run();
                }
                mk7Var5.getNotificationCenter().k(2, 2);
                mk7Var5.getNotificationCenter().k(42, new Object[0]);
                return;
            case 19:
                mk7 mk7Var6 = (mk7) obj2;
                mk7Var6.getClass();
                mk7Var6.L0(((dwc) obj).channel_id, 1, 0L, null);
                return;
            case 20:
                dc7 dc7Var2 = (dc7) obj;
                long E0 = dc7.E0(dc7Var2.k);
                int j1 = dc7Var2.j1();
                sp6 sp6Var = ((mk7) obj2).F0;
                ArrayList arrayList = (ArrayList) sp6Var.f(E0);
                if (arrayList == null) {
                    arrayList = zt6.s(sp6Var, E0);
                }
                if (!arrayList.contains(Integer.valueOf(j1))) {
                    arrayList.add(Integer.valueOf(j1));
                    return;
                }
                return;
            case 21:
                mk7 mk7Var7 = (mk7) obj2;
                y1d y1dVar = (y1d) obj;
                mk7Var7.o4(y1dVar.users, false);
                mk7Var7.h4(y1dVar.chats, false);
                ArrayList<bxb> arrayList2 = y1dVar.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    mk7Var7.getNotificationCenter().k(31, Long.valueOf(y1dVar.chats.get(0).id));
                    return;
                } else {
                    mk7Var7.getNotificationCenter().k(32, new Object[0]);
                    return;
                }
            case 22:
                mk7 mk7Var8 = (mk7) obj2;
                i9d i9dVar = (i9d) obj;
                mk7Var8.o4(i9dVar.users, false);
                mk7Var8.h4(i9dVar.chats, false);
                return;
            case 23:
                mk7 mk7Var9 = (mk7) obj2;
                qgd qgdVar = (qgd) obj;
                mk7Var9.getClass();
                mk7Var9.o4(qgdVar.users, false);
                mk7Var9.h4(qgdVar.chats, false);
                return;
            case 24:
                ubf ubfVar = (ubf) obj2;
                Runnable runnable = (Runnable) obj;
                if (ubfVar != null) {
                    ubfVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 25:
                mk7 mk7Var10 = (mk7) obj2;
                ((mc7) obj).a(mk7Var10.V4);
                mk7Var10.U4 = false;
                return;
            case 26:
                fa2 fa2Var = (fa2) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (fa2Var != null) {
                    fa2Var.a(tL_error);
                    return;
                }
                return;
            case 27:
                pv2 pv2Var = (pv2) obj2;
                k2d k2dVar2 = (k2d) obj;
                if (pv2Var != null) {
                    pv2Var.accept(k2dVar2);
                    return;
                }
                return;
            case 28:
                ((mq2) obj2).a(0, (TLRPC.TL_error) obj);
                return;
            default:
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                connectionsManager.sendRequest((cnd) obj, new yj5(connectionsManager, (byte) 8));
                return;
        }
    }
}
