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
public final class yt9 implements RequestDelegate {
    public final byte a;
    public final Object b;

    public yt9(Object obj, byte b) {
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
                ul.e3(new et9((zt9) obj, tLObject, tL_error, (byte) 1));
                return;
            case 1:
                fx9 fx9Var = (fx9) obj;
                int i2 = fx9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    qh7.s1(i2).k4(groupcall.users, false);
                    qh7.s1(i2).d4(groupcall.chats, false);
                    if (fx9Var.P != null && !fx9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (ai3.n(groupcall.participants.get(i).peer) == fx9Var.b) {
                                    fx9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = fx9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = fx9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = fx9.J(tL_groupCallParticipantVideo);
                            fx9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, fx9Var.Q, ai3.n(fx9Var.y.peer));
                            ul.e3(new si9(fx9Var, fx9Var.y.video.endpoint, (byte) 22));
                            return;
                        }
                        ul.e3(new zw9(fx9Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ul.e3(new b4a((v8a) obj, tLObject, (byte) 6));
                return;
            case 3:
                ul.e3(new et9((cpa) obj, tL_error, tLObject, (byte) 22));
                return;
            case 4:
                ul.e3(new yza(tLObject, (ax9) obj, (byte) 10));
                return;
            case 5:
                ul.e3(new yza((o4b) obj, tLObject, (byte) 12));
                return;
            case 6:
                t7b t7bVar = (t7b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    gk7.a0(t7bVar.i1).l1(new ArrayList(Arrays.asList(t7bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 7:
                ul.e3(new obb((StickersActivity) obj, (byte) 1));
                return;
            case 8:
                ul.e3(new vza((icb) obj, tL_error, tLObject, (byte) 13));
                return;
            case 9:
                ul.e3(new yza((dx1) obj, tL_error, (byte) 20));
                return;
            case 10:
                ul.e3(new rcb((ahb) obj, (byte) 2));
                return;
            case 11:
                ul.e3(new yza((jdb) obj, tLObject, (byte) 21));
                return;
            case 12:
                ul.e3(new yza((kdb) obj, tLObject, (byte) 23));
                return;
            case 13:
                ul.e3(new geb((ufb) obj, tLObject, (byte) 9));
                return;
            case 14:
                ul.e3(new geb((jgb) obj, tLObject, (byte) 10));
                return;
            case 15:
                v4c v4cVar = (v4c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (v4cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = fg6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = fg6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = fg6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (se2.n0(chat)) {
                            arrayList.add(fg6.a0("InactiveChatSignature", null, 2131748958, fg6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (se2.T(chat)) {
                            arrayList.add(fg6.a0("InactiveChannelSignature", null, 2131748959, G));
                        } else {
                            arrayList.add(fg6.a0("InactiveChatSignature", null, 2131748958, fg6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    ul.e3(new oyb(v4cVar, arrayList, tL_messages_inactiveChats, (byte) 4));
                    return;
                }
                return;
            case 16:
                l6c l6cVar = (l6c) obj;
                if (tLObject != null) {
                    l6cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    l6cVar.getClass();
                    return;
                }
            case 17:
                d9c d9cVar = (d9c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    qh7.s1(d9cVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        ul.f3(new x0c(d9cVar, updates, (byte) 6), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ul.e3(new x0c((jbc) obj, tLObject, (byte) 9));
                return;
            case 19:
                udc udcVar = (udc) obj;
                udcVar.getClass();
                ul.e3(new oyb((Object) udcVar, tL_error, (Object) tLObject, (byte) 8));
                return;
            case 20:
                int i4 = UndoView.j0;
                ul.e3(new x0c((UndoView) obj, tLObject, (byte) 17));
                return;
            case 21:
                uic uicVar = (uic) obj;
                uicVar.getClass();
                ul.e3(new x0c(uicVar, tLObject, (byte) 19));
                return;
            case 22:
                yic yicVar = (yic) obj;
                yicVar.getClass();
                ul.e3(new x0c(yicVar, tLObject, (byte) 20));
                return;
            case 23:
                ul.e3(new x0c((pjc) obj, tLObject, (byte) 21));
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
                ul.e3(new unc(wallpapersListActivity, (byte) 29));
                return;
            case 27:
                o4d o4dVar = (o4d) obj;
                if (tLObject != null) {
                    ul.e3(new pxc(o4dVar, tLObject, (byte) 15));
                    return;
                }
                return;
            case 28:
                ul.e3(new pxc((d6d) obj, tLObject, (byte) 20));
                return;
            default:
                ul.e3(new u8d(tLObject, (y8d) obj, (byte) 1));
                return;
        }
    }
}
