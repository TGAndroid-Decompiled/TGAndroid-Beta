package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
public final class wh2 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public wh2(bi2 bi2Var, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = bi2Var;
        this.e = iArr;
        this.b = arrayList;
        this.c = z;
        this.f = user;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        TL_iv.TL_inputRichMessage tL_inputRichMessage;
        switch (this.a) {
            case 0:
                bi2 bi2Var = (bi2) this.d;
                bi2Var.getClass();
                ol.d3(new oba(bi2Var, tL_error, tLObject, (int[]) this.e, (ArrayList) this.b, this.c, (TLRPC.User) this.f));
                return;
            case 1:
                ix2 ix2Var = (ix2) this.d;
                ArrayList arrayList = (ArrayList) this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    ix2Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    pj7 messagesStorage = ix2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList.isEmpty()) {
                        messagesStorage.a.c(new o51(messagesStorage, arrayList, (byte) 20));
                    }
                    Utilities.h.c(new ww2(ix2Var, arrayList2, (byte) 1));
                    for (int i = 0; i < arrayList2.size(); i++) {
                        TLRPC.User user = (TLRPC.User) arrayList2.get(i);
                        if (!TextUtils.isEmpty(user.phone)) {
                            ix2Var.getMessagesStorage().e(user.phone, "");
                            fx2 fx2Var = (fx2) ix2Var.a0.get(user.phone);
                            if (fx2Var != null && (indexOf = fx2Var.g.indexOf(user.phone)) != -1) {
                                fx2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    ol.d3(new sg(ix2Var, arrayList2, z, str, (byte) 14));
                    return;
                }
                return;
            case 2:
                c57 c57Var = (c57) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z2 = this.c;
                TLRPC.User user2 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    zg7.s1(c57Var.k).X3((TLRPC.TL_updates) tLObject, false);
                }
                ol.d3(new oba(c57Var, tL_error, tLObject, tL_chatInviteImporter, z2, user2, tL_messages_hideChatJoinRequest));
                return;
            case 3:
                ol.d3(new jca((dda) this.d, tLObject, (TLRPC.TL_messages_requestUrlAuth) this.e, (bw1) this.b, (String) this.f, this.c, (byte) 0));
                return;
            case 4:
                dda ddaVar = (dda) this.d;
                boolean z3 = this.c;
                t87 t87Var = (t87) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z3 && t87Var != null) {
                        t87Var.A2 = true;
                    }
                    ddaVar.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new du1(ddaVar, t87Var));
                    return;
                }
                if (qf4.r(tL_error.text)) {
                    String str2 = tL_error.text;
                    ze7 ze7Var = new ze7(ddaVar, tL_messages_editMessage, t87Var, eVar, z3);
                    if (t87Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                        ArrayList arrayList3 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                        arrayList3.addAll(tL_inputRichMessage.photos);
                        arrayList3.addAll(tL_inputRichMessage.documents);
                        if (!arrayList3.isEmpty()) {
                            int c = qf4.c(str2);
                            ddaVar.getFileRefController().u(new Object[]{arrayList3.get((c < 0 || c >= arrayList3.size()) ? 0 : 0), ze7Var}, t87Var);
                            return;
                        }
                    }
                }
                ol.d3(new kca(ddaVar, t87Var, (byte) 0));
                if (eVar != null) {
                    ol.d3(new lca(ddaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                    return;
                }
                return;
            default:
                ol.d3(new oba((pdc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                return;
        }
    }

    public wh2(ix2 ix2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = ix2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    public wh2(c57 c57Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = c57Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public wh2(dda ddaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, bw1 bw1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = ddaVar;
        this.e = tL_messages_requestUrlAuth;
        this.b = bw1Var;
        this.f = str;
        this.c = z;
    }

    public wh2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
