package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.Executor;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.TwoStepVerificationActivity;
public final class xl implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public xl(String str, ArrayList arrayList) {
        this.a = (byte) 4;
        this.c = arrayList;
        this.b = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        int indexOf;
        switch (this.a) {
            case 0:
                zl zlVar = (zl) this.b;
                es7.f(zlVar.e).d(new yl(zlVar, (ArrayList) this.c, tLObject, (byte) 0));
                return;
            case 1:
                ol.d3(new aw6((f30) this.b, (pd) this.c, tLObject, (byte) 10));
                return;
            case 2:
                ol.d3(new aw6(tLObject, (zg7) this.b, (c8a) this.c));
                return;
            case 3:
                zg7 zg7Var = (zg7) this.b;
                u65 u65Var = (u65) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    zg7Var.i4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_contacts_found.users.size(); i2++) {
                        TLRPC.User user = tL_contacts_found.users.get(i2);
                        if (!user.self && !mhc.z(user) && !mhc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    ol.d3(new w30(u65Var, arrayList, (byte) 11));
                    return;
                }
                return;
            case 4:
                ol.d3(new rd7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                return;
            case 5:
                ol.d3(new aw6((byte) 26, (yt0) this.b, (Context) this.c, tLObject));
                return;
            case 6:
                ol.d3(new rd7((xt0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                return;
            case 7:
                ol.d3(new aw6((byte) 27, (boolean[]) this.b, (ou0) this.c, tLObject));
                return;
            case 8:
                ol.d3(new rv0((p51) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 7));
                return;
            case 9:
                ol.d3(new rd7((j91) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                return;
            case 10:
                oh1 oh1Var = (oh1) this.b;
                oh1Var.getClass();
                ol.d3(new rv0(oh1Var, tLObject, (pd) this.c, (byte) 18));
                return;
            case 11:
                ol.d3(new rv0((vi1) this.b, tLObject, (wtb) this.c, (byte) 19));
                return;
            case 12:
                ol.d3(new rv0((jk1) this.b, tLObject, (Activity) this.c, (byte) 22));
                return;
            case 13:
                bw1 bw1Var = (bw1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                bw1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    if (!messages_messages.messages.isEmpty()) {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset;
                    } else {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset;
                    }
                    ol.d3(new vm1(bw1Var, i, (byte) 4));
                    return;
                }
                return;
            case 14:
                ol.d3(new po1((bw1) this.b, tLObject, (TLRPC.User) this.c, (byte) 0));
                return;
            case 15:
                ol.d3(new cp1((bw1) this.b, tLObject, tL_error, (pj7) this.c, (byte) 0));
                return;
            case 16:
                bw1 bw1Var2 = (bw1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                bw1Var2.getClass();
                if (tL_error == null) {
                    bw1Var2.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new kk1(bw1Var2, tL_messages_sendScheduledMessages, (byte) 11));
                    return;
                } else if (tL_error.text != null) {
                    ol.d3(new kk1(bw1Var2, tL_error, (byte) 12));
                    return;
                } else {
                    return;
                }
            case 17:
                ol.d3(new po1((eu1) this.b, tLObject, (t87) this.c, (byte) 5));
                return;
            case 18:
                ol.d3(new fz1((w22) this.b, (l22) this.c, (byte) 7));
                return;
            case 19:
                ol.d3(new fz1((w22) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 8));
                return;
            case 20:
                ua2 ua2Var = (ua2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = ua2Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    ua2Var.getMessagesStorage().l2(ua2Var.E0, false);
                }
                ol.d3(new pa2(ua2Var, (byte) 2));
                return;
            case 21:
                ol.d3(new fz1((cc2) this.b, (pd[]) this.c, (byte) 28));
                return;
            case 22:
                gf2 gf2Var = (gf2) this.b;
                gf2Var.getClass();
                ol.d3(new cp1(gf2Var, tL_error, tLObject, (TwoStepVerificationActivity) this.c, false, (byte) 9));
                return;
            case 23:
                ol.d3(new po1((cg2) this.b, tLObject, (wtb) this.c, (byte) 21));
                return;
            case 24:
                ol.d3(new xb2((th2) this.b, (ni7) this.c, (byte) 16));
                return;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (jic) this.c, tLObject, tL_error);
                return;
            case 26:
                ix2 ix2Var = (ix2) this.b;
                ws8 ws8Var = (ws8) this.c;
                if (tL_error == null) {
                    ix2Var.a0.clear();
                    ix2Var.Z.clear();
                    ix2Var.n0 = 0;
                    ix2Var.s = false;
                    ix2Var.e = false;
                    ix2Var.h = false;
                    ix2Var.b = false;
                    ix2Var.r = false;
                    ix2Var.w = "";
                    ol.d3(new xb2(ix2Var, ws8Var, (byte) 28));
                    return;
                }
                ol.d3(ws8Var);
                return;
            case 27:
                ix2 ix2Var2 = (ix2) this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    TLRPC.UserProfilePhoto userProfilePhoto = user2.photo;
                    if (userProfilePhoto != null && userProfilePhoto.personal) {
                        for (int i3 = 0; i3 < updates.users.size(); i3++) {
                            if (updates.users.get(i3).id == user2.id) {
                                updates.users.get(i3).photo = user2.photo;
                            }
                        }
                    }
                    ix2Var2.getMessagesController().X3(updates, false);
                    for (int i4 = 0; i4 < updates.users.size(); i4++) {
                        TLRPC.User user3 = updates.users.get(i4);
                        if (user3.id == user2.id) {
                            Utilities.h.c(new xb2(ix2Var2, user3, (byte) 29));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            ix2Var2.getMessagesStorage().d1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                ix2.m(0, user3.first_name, user3.last_name);
                                ix2Var2.getMessagesStorage().e(user3.phone, "");
                                fx2 fx2Var = (fx2) ix2Var2.a0.get(user3.phone);
                                if (fx2Var != null && (indexOf = fx2Var.g.indexOf(user3.phone)) != -1) {
                                    fx2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    ol.d3(new po1(ix2Var2, updates, user2, (byte) 29));
                    return;
                }
                return;
            case 28:
                ix2 ix2Var3 = (ix2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    ol.d3(new dx2(ix2Var3, editor, (Vector) tLObject, (byte) 0));
                    return;
                }
                return;
            default:
                ol.d3(new dx2((wx3) this.b, tLObject, (t87) this.c, (byte) 18));
                return;
        }
    }

    public xl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
