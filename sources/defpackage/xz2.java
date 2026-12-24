package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xz2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;

    public xz2(Object obj, long j, byte b) {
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
                j03 j03Var = (j03) obj;
                ArrayList arrayList = j03Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        j03Var.h = true;
                        if (!arrayList.isEmpty() && j03Var.r) {
                            j03Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        j03Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        j03Var.getUserConfig().u(false);
                        cn.g3(new oz2(j03Var, (byte) 7));
                        if (g41.a) {
                            tk4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    j03Var.getUserConfig().h = contacts_contacts.saved_count;
                    j03Var.getUserConfig().u(false);
                    cn.g3(new zz2(j03Var, contacts_contacts.users, 0, contacts_contacts.contacts, (byte) 0));
                    return;
                }
                return;
            case 1:
                eq6 eq6Var = (eq6) obj;
                if (tLObject != null) {
                    cn.g3(new gp6(eq6Var, tLObject, this.b, (byte) 0));
                    return;
                }
                return;
            case 2:
                sq6 sq6Var = (sq6) obj;
                if (tL_error == null) {
                    cn.g3(new ij2(sq6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 3:
                cn.g3(new gp6((qba) obj, tLObject, this.b, (byte) 29));
                return;
            case 4:
                bga bgaVar = (bga) obj;
                if (j != 0) {
                    bgaVar.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 5:
                eqa eqaVar = (eqa) obj;
                if (tL_error == null) {
                    eqaVar.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    eqaVar.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 6:
                cn.g3(new wya((upb) obj, this.b, tLObject, (byte) 5));
                return;
            default:
                qjc qjcVar = (qjc) obj;
                qjcVar.getClass();
                cn.g3(new wya(qjcVar, this.b, tLObject, (byte) 12));
                return;
        }
    }
}
