package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class wl implements Runnable {
    public final byte a;
    public final zl b;
    public final ArrayList c;
    public final HashSet d;

    public wl(zl zlVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = zlVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        zl zlVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new wl(zlVar, arrayList, hashSet, (byte) 1));
                return;
            default:
                zlVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    TLRPC.TL_messages_getCustomEmojiDocuments tL_messages_getCustomEmojiDocuments = new TLRPC.TL_messages_getCustomEmojiDocuments();
                    tL_messages_getCustomEmojiDocuments.document_id = arrayList2;
                    ConnectionsManager.getInstance(zlVar.e).sendRequest(tL_messages_getCustomEmojiDocuments, new xl(zlVar, arrayList2, (byte) 0));
                    return;
                }
                return;
        }
    }
}
