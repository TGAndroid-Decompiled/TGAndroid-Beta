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
public final class vv9 implements RequestDelegate {
    public final byte a;
    public final Object b;

    public vv9(Object obj, byte b) {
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
                bm.f3(new fq9((wv9) obj, tLObject, tL_error, (byte) 4));
                return;
            case 1:
                cz9 cz9Var = (cz9) obj;
                int i2 = cz9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    mj7.s1(i2).k4(groupcall.users, false);
                    mj7.s1(i2).d4(groupcall.chats, false);
                    if (cz9Var.P != null && !cz9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (si3.n(groupcall.participants.get(i).peer) == cz9Var.b) {
                                    cz9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = cz9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = cz9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = cz9.J(tL_groupCallParticipantVideo);
                            cz9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, cz9Var.Q, si3.n(cz9Var.y.peer));
                            bm.f3(new uy9(cz9Var, cz9Var.y.video.endpoint, (byte) 1));
                            return;
                        }
                        bm.f3(new xy9(cz9Var, (byte) 2));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                bm.f3(new uy9((raa) obj, tLObject, (byte) 15));
                return;
            case 3:
                bm.f3(new fq9((era) obj, tL_error, tLObject, (byte) 25));
                return;
            case 4:
                bm.f3(new bra(tLObject, (ip9) obj, (byte) 21));
                return;
            case 5:
                bm.f3(new bra((v6b) obj, tLObject, (byte) 23));
                return;
            case 6:
                bab babVar = (bab) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    am7.a0(babVar.i1).n1(new ArrayList(Arrays.asList(babVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    return;
                }
                return;
            case 7:
                bm.f3(new wdb((StickersActivity) obj, (byte) 1));
                return;
            case 8:
                bm.f3(new kza((qeb) obj, tL_error, tLObject, (byte) 16));
                return;
            case 9:
                bm.f3(new teb((Object) ((ex1) obj), (Object) tL_error, (byte) 1));
                return;
            case 10:
                bm.f3(new y8b((mjb) obj, (byte) 9));
                return;
            case 11:
                bm.f3(new teb((Object) ((qfb) obj), tLObject, (byte) 2));
                return;
            case 12:
                bm.f3(new teb((Object) ((rfb) obj), tLObject, (byte) 4));
                return;
            case 13:
                bm.f3(new teb((Object) ((gib) obj), tLObject, (byte) 20));
                return;
            case 14:
                bm.f3(new teb((Object) ((vib) obj), tLObject, (byte) 21));
                return;
            case 15:
                l7c l7cVar = (l7c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (l7cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        if (currentTime < 30) {
                            G = ii6.G(currentTime, "Days", new Object[0]);
                        } else if (currentTime < 365) {
                            G = ii6.G(currentTime / 30, "Months", new Object[0]);
                        } else {
                            G = ii6.G(currentTime / 365, "Years", new Object[0]);
                        }
                        if (bf2.n0(chat)) {
                            arrayList.add(ii6.a0("InactiveChatSignature", null, 2131748932, ii6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (bf2.T(chat)) {
                            arrayList.add(ii6.a0("InactiveChannelSignature", null, 2131748933, G));
                        } else {
                            arrayList.add(ii6.a0("InactiveChatSignature", null, 2131748932, ii6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    bm.f3(new hub(l7cVar, arrayList, tL_messages_inactiveChats, (byte) 7));
                    return;
                }
                return;
            case 16:
                b9c b9cVar = (b9c) obj;
                if (tLObject != null) {
                    b9cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    b9cVar.getClass();
                    return;
                }
            case 17:
                tbc tbcVar = (tbc) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    mj7.s1(tbcVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        bm.g3(new apb(tbcVar, updates, (byte) 17), 1000L);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                bm.f3(new apb((zdc) obj, tLObject, (byte) 20));
                return;
            case 19:
                lgc lgcVar = (lgc) obj;
                lgcVar.getClass();
                bm.f3(new hub(lgcVar, tL_error, tLObject, (byte) 11));
                return;
            case 20:
                int i4 = UndoView.j0;
                bm.f3(new apb((UndoView) obj, tLObject, (byte) 28));
                return;
            case 21:
                glc glcVar = (glc) obj;
                glcVar.getClass();
                bm.f3(new flc(glcVar, tLObject, (byte) 0));
                return;
            case 22:
                klc klcVar = (klc) obj;
                klcVar.getClass();
                bm.f3(new flc(klcVar, tLObject, (byte) 1));
                return;
            case 23:
                bm.f3(new flc((amc) obj, tLObject, (byte) 2));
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
                bm.f3(new b3d(wallpapersListActivity, (byte) 6));
                return;
            case 27:
                e7d e7dVar = (e7d) obj;
                if (tLObject != null) {
                    bm.f3(new iwc(e7dVar, tLObject, (byte) 26));
                    return;
                }
                return;
            case 28:
                bm.f3(new j8d((u8d) obj, tLObject, (byte) 1));
                return;
            default:
                bm.f3(new j8d(tLObject, (obd) obj, (byte) 12));
                return;
        }
    }
}
