package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class xm implements Runnable {
    public final byte a;
    public final an b;
    public final ArrayList c;
    public final HashSet d;

    public xm(an anVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = anVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        an anVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new xm(anVar, arrayList, hashSet, (byte) 1));
                return;
            default:
                anVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    s9e s9eVar = new s9e();
                    s9eVar.document_id = arrayList2;
                    ConnectionsManager.getInstance(anVar.e).sendRequest(s9eVar, new ym(anVar, arrayList2, (byte) 0));
                    return;
                }
                return;
        }
    }
}
