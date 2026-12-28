package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class x19 implements Runnable {
    public final byte a;
    public final loa b;

    public x19(loa loaVar, byte b) {
        this.a = b;
        this.b = loaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        loa loaVar = this.b;
        switch (b) {
            case 0:
                e5b e5bVar = loaVar.e;
                e5bVar.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.order = new ArrayList<>();
                int i = e5bVar.a;
                tLMethod.peer = gj7.w1(i).n1(e5bVar.b);
                ArrayList arrayList = e5bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    tLMethod.order.add(Integer.valueOf(((iqc) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
                e5bVar.j();
                return;
            case 1:
                loaVar.setReorderingCollections(true);
                return;
            case 2:
                loaVar.a();
                return;
            default:
                loaVar.s();
                return;
        }
    }
}
