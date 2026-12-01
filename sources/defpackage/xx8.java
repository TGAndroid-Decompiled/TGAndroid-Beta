package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class xx8 implements Runnable {
    public final byte a;
    public final bla b;

    public xx8(bla blaVar, byte b) {
        this.a = b;
        this.b = blaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bla blaVar = this.b;
        switch (b) {
            case 0:
                x1b x1bVar = blaVar.e;
                x1bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = x1bVar.a;
                reorderstargiftcollections.peer = fg7.s1(i).j1(x1bVar.b);
                ArrayList arrayList = x1bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                x1bVar.j();
                return;
            case 1:
                blaVar.setReorderingCollections(true);
                return;
            case 2:
                blaVar.a();
                return;
            default:
                blaVar.p();
                return;
        }
    }
}
