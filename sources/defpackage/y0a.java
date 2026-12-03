package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class y0a implements Runnable {
    public final byte a;
    public final b1a b;

    public y0a(b1a b1aVar, byte b) {
        this.a = b;
        this.b = b1aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b1a b1aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = oj7.a0(b1aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.stringValue(0);
                        obj.b = queryFinalized.intValue(1);
                        arrayList.add(obj);
                        hashMap.put(obj.a, obj);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new oq7((byte) 20));
                    ol.d3(new hs9(b1aVar, arrayList, hashMap, (byte) 8));
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            default:
                try {
                    oj7.a0(b1aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
        }
    }
}
