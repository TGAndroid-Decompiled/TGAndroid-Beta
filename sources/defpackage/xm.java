package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class xm implements Runnable {
    public final byte a;
    public final ym b;
    public final ArrayList c;
    public final TLObject d;

    public xm(ym ymVar, ArrayList arrayList, TLObject tLObject, byte b) {
        this.a = b;
        this.b = ymVar;
        this.c = arrayList;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        ArrayList arrayList = this.c;
        ym ymVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new xm(ymVar, arrayList, tLObject, (byte) 1));
                return;
            default:
                int i = ymVar.e;
                HashSet hashSet = new HashSet(arrayList);
                if (tLObject instanceof Vector) {
                    ArrayList arrayList2 = ((Vector) tLObject).objects;
                    cn7.c0(i).a.b(new um(ymVar, arrayList2, (byte) 1));
                    ymVar.d(arrayList2);
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        if (arrayList2.get(i2) instanceof TLRPC.Document) {
                            hashSet.remove(Long.valueOf(((TLRPC.Document) arrayList2.get(i2)).id));
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        ArrayList<Long> arrayList3 = new ArrayList<>(hashSet);
                        q0e q0eVar = new q0e();
                        q0eVar.document_id = arrayList3;
                        ConnectionsManager.getInstance(i).sendRequest(q0eVar, new wm(ymVar, arrayList3, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
