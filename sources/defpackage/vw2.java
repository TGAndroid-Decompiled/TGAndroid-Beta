package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vw2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;

    public vw2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ix2 ix2Var = (ix2) obj;
                ArrayList arrayList = ix2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        ix2Var.h = true;
                        if (!arrayList.isEmpty() && ix2Var.r) {
                            ix2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        ix2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        ix2Var.getUserConfig().u(false);
                        ol.d3(new mw2(ix2Var, (byte) 7));
                        if (d21.a) {
                            ue4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    ix2Var.getUserConfig().h = contacts_contacts.saved_count;
                    ix2Var.getUserConfig().u(false);
                    ol.d3(new xw2(ix2Var, contacts_contacts.users, 0, contacts_contacts.contacts, (byte) 0));
                    return;
                }
                return;
            case 1:
                ug6 ug6Var = (ug6) obj;
                if (tLObject != null) {
                    ol.d3(new kg2(ug6Var, tLObject, this.b, (byte) 28));
                    return;
                }
                return;
            case 2:
                ih6 ih6Var = (ih6) obj;
                if (tL_error == null) {
                    ol.d3(new kg2(ih6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 3:
                ol.d3(new yt6((wy9) obj, tLObject, this.b, (byte) 24));
                return;
            case 4:
                g3a g3aVar = (g3a) obj;
                if (j != 0) {
                    g3aVar.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 5:
                cda cdaVar = (cda) obj;
                if (tL_error == null) {
                    cdaVar.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    cdaVar.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 6:
                ol.d3(new dbb((wbb) obj, this.b, tLObject, (byte) 0));
                return;
            default:
                p4c p4cVar = (p4c) obj;
                p4cVar.getClass();
                ol.d3(new dbb(p4cVar, this.b, tLObject, (byte) 7));
                return;
        }
    }
}
