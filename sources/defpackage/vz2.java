package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vz2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;

    public vz2(Object obj, long j, byte b) {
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
                h03 h03Var = (h03) obj;
                ArrayList arrayList = h03Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        h03Var.h = true;
                        if (!arrayList.isEmpty() && h03Var.r) {
                            h03Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        h03Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        h03Var.getUserConfig().u(false);
                        cn.g3(new mz2(h03Var, (byte) 7));
                        if (e41.a) {
                            rk4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    h03Var.getUserConfig().h = contacts_contacts.saved_count;
                    h03Var.getUserConfig().u(false);
                    cn.g3(new xz2(h03Var, contacts_contacts.users, 0, contacts_contacts.contacts, (byte) 0));
                    return;
                }
                return;
            case 1:
                bq6 bq6Var = (bq6) obj;
                if (tLObject != null) {
                    cn.g3(new dp6(bq6Var, tLObject, this.b, (byte) 0));
                    return;
                }
                return;
            case 2:
                pq6 pq6Var = (pq6) obj;
                if (tL_error == null) {
                    cn.g3(new gj2(pq6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 3:
                cn.g3(new dp6((qaa) obj, tLObject, this.b, (byte) 29));
                return;
            case 4:
                bfa bfaVar = (bfa) obj;
                if (j != 0) {
                    bfaVar.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 5:
                epa epaVar = (epa) obj;
                if (tL_error == null) {
                    epaVar.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    epaVar.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 6:
                cn.g3(new wxa((uob) obj, this.b, tLObject, (byte) 5));
                return;
            default:
                gic gicVar = (gic) obj;
                gicVar.getClass();
                cn.g3(new wxa(gicVar, this.b, tLObject, (byte) 12));
                return;
        }
    }
}
