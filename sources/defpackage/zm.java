package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class zm implements Runnable {
    public final byte a;
    public final an b;
    public final ArrayList c;
    public final TLObject d;

    public zm(an anVar, ArrayList arrayList, TLObject tLObject, byte b) {
        this.a = b;
        this.b = anVar;
        this.c = arrayList;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        ArrayList arrayList = this.c;
        an anVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new zm(anVar, arrayList, tLObject, (byte) 1));
                return;
            default:
                int i = anVar.e;
                HashSet hashSet = new HashSet(arrayList);
                if (tLObject instanceof Vector) {
                    ArrayList arrayList2 = ((Vector) tLObject).objects;
                    wi7.c0(i).a.b(new wm(anVar, arrayList2, (byte) 1));
                    anVar.d(arrayList2);
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        if (arrayList2.get(i2) instanceof TLRPC.Document) {
                            hashSet.remove(Long.valueOf(((TLRPC.Document) arrayList2.get(i2)).id));
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        ArrayList<Long> arrayList3 = new ArrayList<>(hashSet);
                        s9e s9eVar = new s9e();
                        s9eVar.document_id = arrayList3;
                        ConnectionsManager.getInstance(i).sendRequest(s9eVar, new ym(anVar, arrayList3, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
