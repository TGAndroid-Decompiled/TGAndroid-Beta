package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class xz8 implements Runnable {
    public final byte a;
    public final ana b;

    public xz8(ana anaVar, byte b) {
        this.a = b;
        this.b = anaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ana anaVar = this.b;
        switch (b) {
            case 0:
                e4b e4bVar = anaVar.e;
                e4bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = e4bVar.a;
                reorderstargiftcollections.peer = kh7.s1(i).j1(e4bVar.b);
                ArrayList arrayList = e4bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                e4bVar.j();
                return;
            case 1:
                anaVar.setReorderingCollections(true);
                return;
            case 2:
                anaVar.a();
                return;
            default:
                anaVar.r();
                return;
        }
    }
}
