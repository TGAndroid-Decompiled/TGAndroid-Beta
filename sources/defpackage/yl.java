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
public final class yl implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public yl(String str, ArrayList arrayList) {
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
                am amVar = (am) this.b;
                es7.f(amVar.e).d(new zl(amVar, (ArrayList) this.c, tLObject, (byte) 0));
                return;
            case 1:
                pl.e3(new bw6((g30) this.b, (qd) this.c, tLObject, (byte) 10));
                return;
            case 2:
                pl.e3(new bw6(tLObject, (ah7) this.b, (c8a) this.c));
                return;
            case 3:
                ah7 ah7Var = (ah7) this.b;
                v65 v65Var = (v65) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    ah7Var.k4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_contacts_found.users.size(); i2++) {
                        TLRPC.User user = tL_contacts_found.users.get(i2);
                        if (!user.self && !mhc.z(user) && !mhc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    pl.e3(new x30(v65Var, arrayList, (byte) 11));
                    return;
                }
                return;
            case 4:
                pl.e3(new dd7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                return;
            case 5:
                pl.e3(new bw6((byte) 26, (zt0) this.b, (Context) this.c, tLObject));
                return;
            case 6:
                pl.e3(new dd7((yt0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                return;
            case 7:
                pl.e3(new bw6((byte) 27, (boolean[]) this.b, (pu0) this.c, tLObject));
                return;
            case 8:
                pl.e3(new sv0((q51) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 7));
                return;
            case 9:
                pl.e3(new dd7((k91) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                return;
            case 10:
                ph1 ph1Var = (ph1) this.b;
                ph1Var.getClass();
                pl.e3(new sv0(ph1Var, tLObject, (qd) this.c, (byte) 18));
                return;
            case 11:
                pl.e3(new sv0((wi1) this.b, tLObject, (vtb) this.c, (byte) 19));
                return;
            case 12:
                pl.e3(new sv0((kk1) this.b, tLObject, (Activity) this.c, (byte) 22));
                return;
            case 13:
                cw1 cw1Var = (cw1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                cw1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    if (!messages_messages.messages.isEmpty()) {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset;
                    } else {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset;
                    }
                    pl.e3(new xm1(cw1Var, i, (byte) 4));
                    return;
                }
                return;
            case 14:
                pl.e3(new ko1((cw1) this.b, tLObject, (TLRPC.User) this.c, (byte) 2));
                return;
            case 15:
                pl.e3(new ep1((cw1) this.b, tLObject, tL_error, (pj7) this.c, (byte) 0));
                return;
            case 16:
                cw1 cw1Var2 = (cw1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                cw1Var2.getClass();
                if (tL_error == null) {
                    cw1Var2.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new lk1(cw1Var2, tL_messages_sendScheduledMessages, (byte) 10));
                    return;
                } else if (tL_error.text != null) {
                    pl.e3(new lk1(cw1Var2, tL_error, (byte) 11));
                    return;
                } else {
                    return;
                }
            case 17:
                pl.e3(new ko1((fu1) this.b, tLObject, (u87) this.c, (byte) 5));
                return;
            case 18:
                pl.e3(new gz1((x22) this.b, (m22) this.c, (byte) 7));
                return;
            case 19:
                pl.e3(new gz1((x22) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 8));
                return;
            case 20:
                va2 va2Var = (va2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = va2Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    va2Var.getMessagesStorage().m2(va2Var.E0, false);
                }
                pl.e3(new qa2(va2Var, (byte) 2));
                return;
            case 21:
                pl.e3(new gz1((dc2) this.b, (qd[]) this.c, (byte) 28));
                return;
            case 22:
                hf2 hf2Var = (hf2) this.b;
                hf2Var.getClass();
                pl.e3(new ep1(hf2Var, tL_error, tLObject, (TwoStepVerificationActivity) this.c, false, (byte) 9));
                return;
            case 23:
                pl.e3(new ko1((dg2) this.b, tLObject, (vtb) this.c, (byte) 21));
                return;
            case 24:
                pl.e3(new yb2((uh2) this.b, (oi7) this.c, (byte) 16));
                return;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (jic) this.c, tLObject, tL_error);
                return;
            case 26:
                jx2 jx2Var = (jx2) this.b;
                ws8 ws8Var = (ws8) this.c;
                if (tL_error == null) {
                    jx2Var.a0.clear();
                    jx2Var.Z.clear();
                    jx2Var.n0 = 0;
                    jx2Var.s = false;
                    jx2Var.e = false;
                    jx2Var.h = false;
                    jx2Var.b = false;
                    jx2Var.r = false;
                    jx2Var.w = "";
                    pl.e3(new yb2(jx2Var, ws8Var, (byte) 28));
                    return;
                }
                pl.e3(ws8Var);
                return;
            case 27:
                jx2 jx2Var2 = (jx2) this.b;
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
                    jx2Var2.getMessagesController().Z3(updates, false);
                    for (int i4 = 0; i4 < updates.users.size(); i4++) {
                        TLRPC.User user3 = updates.users.get(i4);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new yb2(jx2Var2, user3, (byte) 29));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            jx2Var2.getMessagesStorage().e1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                jx2.m(0, user3.first_name, user3.last_name);
                                jx2Var2.getMessagesStorage().e(user3.phone, "");
                                gx2 gx2Var = (gx2) jx2Var2.a0.get(user3.phone);
                                if (gx2Var != null && (indexOf = gx2Var.g.indexOf(user3.phone)) != -1) {
                                    gx2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    pl.e3(new ko1(jx2Var2, updates, user2, (byte) 29));
                    return;
                }
                return;
            case 28:
                jx2 jx2Var3 = (jx2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    pl.e3(new ex2(jx2Var3, editor, (Vector) tLObject, (byte) 0));
                    return;
                }
                return;
            default:
                pl.e3(new ex2((xx3) this.b, tLObject, (u87) this.c, (byte) 18));
                return;
        }
    }

    public yl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
