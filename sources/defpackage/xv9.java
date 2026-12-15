package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.WallpapersListActivity;
public final class xv9 implements RequestDelegate {
    public final byte a;
    public final Object b;

    public xv9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        String G;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.f3(new hq9((yv9) obj, tLObject, tL_error, (byte) 4));
                return;
            case 1:
                ez9 ez9Var = (ez9) obj;
                int i2 = ez9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    oj7.s1(i2).k4(groupcall.users, false);
                    oj7.s1(i2).d4(groupcall.chats, false);
                    if (ez9Var.P != null && !ez9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (si3.n(groupcall.participants.get(i).peer) == ez9Var.b) {
                                    ez9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = ez9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = ez9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = ez9.J(tL_groupCallParticipantVideo);
                            ez9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, ez9Var.Q, si3.n(ez9Var.y.peer));
                            bm.f3(new wy9(ez9Var, ez9Var.y.video.endpoint, (byte) 1));
                            return;
                        }
                        bm.f3(new zy9(ez9Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                bm.f3(new wy9((taa) obj, tLObject, (byte) 15));
                return;
            case 3:
                bm.f3(new hq9((gra) obj, tL_error, tLObject, (byte) 25));
                return;
            case 4:
                bm.f3(new dra(tLObject, (kp9) obj, (byte) 21));
                return;
            case 5:
                bm.f3(new dra((x6b) obj, tLObject, (byte) 23));
                return;
            case 6:
                dab dabVar = (dab) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    cm7.a0(dabVar.i1).n1(new ArrayList(Arrays.asList(dabVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 7:
                bm.f3(new ydb((StickersActivity) obj, (byte) 1));
                return;
            case 8:
                bm.f3(new mza((seb) obj, tL_error, tLObject, (byte) 16));
                return;
            case 9:
                bm.f3(new veb((Object) ((ex1) obj), (Object) tL_error, (byte) 1));
                return;
            case 10:
                bm.f3(new g8b((ojb) obj, (byte) 10));
                return;
            case 11:
                bm.f3(new veb((Object) ((sfb) obj), tLObject, (byte) 2));
                return;
            case 12:
                bm.f3(new veb((Object) ((tfb) obj), tLObject, (byte) 4));
                return;
            case 13:
                bm.f3(new veb((Object) ((iib) obj), tLObject, (byte) 20));
                return;
            case 14:
                bm.f3(new veb((Object) ((xib) obj), tLObject, (byte) 21));
                return;
            case 15:
                n7c n7cVar = (n7c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (n7cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = ki6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = ki6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = ki6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (bf2.n0(chat)) {
                            arrayList.add(ki6.a0("InactiveChatSignature", null, 2131748932, ki6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (bf2.T(chat)) {
                            arrayList.add(ki6.a0("InactiveChannelSignature", null, 2131748933, G));
                        } else {
                            arrayList.add(ki6.a0("InactiveChatSignature", null, 2131748932, ki6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    bm.f3(new jub(n7cVar, arrayList, tL_messages_inactiveChats, (byte) 7));
                    return;
                }
                return;
            case 16:
                d9c d9cVar = (d9c) obj;
                if (tLObject != null) {
                    d9cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    d9cVar.getClass();
                    return;
                }
            case 17:
                vbc vbcVar = (vbc) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    oj7.s1(vbcVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        bm.g3(new cpb(vbcVar, updates, (byte) 17), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                bm.f3(new cpb((bec) obj, tLObject, (byte) 20));
                return;
            case 19:
                ngc ngcVar = (ngc) obj;
                ngcVar.getClass();
                bm.f3(new jub(ngcVar, tL_error, tLObject, (byte) 11));
                return;
            case 20:
                int i4 = UndoView.j0;
                bm.f3(new cpb((UndoView) obj, tLObject, (byte) 28));
                return;
            case 21:
                ilc ilcVar = (ilc) obj;
                ilcVar.getClass();
                bm.f3(new hlc(ilcVar, tLObject, (byte) 0));
                return;
            case 22:
                mlc mlcVar = (mlc) obj;
                mlcVar.getClass();
                bm.f3(new hlc(mlcVar, tLObject, (byte) 1));
                return;
            case 23:
                bm.f3(new hlc((dmc) obj, tLObject, (byte) 2));
                return;
            case 24:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                return;
            case 25:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                return;
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                bm.f3(new i2d(wallpapersListActivity, (byte) 7));
                return;
            case 27:
                g7d g7dVar = (g7d) obj;
                if (tLObject != null) {
                    bm.f3(new kwc(g7dVar, tLObject, (byte) 26));
                    return;
                }
                return;
            case 28:
                bm.f3(new l8d((w8d) obj, tLObject, (byte) 1));
                return;
            default:
                bm.f3(new l8d(tLObject, (qbd) obj, (byte) 12));
                return;
        }
    }
}
