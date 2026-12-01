package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class yx8 implements Runnable {
    public final byte a;
    public final cla b;

    public yx8(cla claVar, byte b) {
        this.a = b;
        this.b = claVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cla claVar = this.b;
        switch (b) {
            case 0:
                z1b z1bVar = claVar.e;
                z1bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = z1bVar.a;
                reorderstargiftcollections.peer = fg7.s1(i).j1(z1bVar.b);
                ArrayList arrayList = z1bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                z1bVar.j();
                return;
            case 1:
                claVar.setReorderingCollections(true);
                return;
            case 2:
                claVar.a();
                return;
            default:
                claVar.p();
                return;
        }
    }
}
