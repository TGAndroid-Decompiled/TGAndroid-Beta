package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
public final class zx9 implements Runnable {
    public final byte a;
    public final cy9 b;

    public zx9(cy9 cy9Var, byte b) {
        this.a = b;
        this.b = cy9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cy9 cy9Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = rg7.a0(cy9Var.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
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
                    Collections.sort(arrayList, new sn7((byte) 20));
                    gl.d3(new hp9(cy9Var, arrayList, hashMap, (byte) 8));
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            default:
                try {
                    rg7.a0(cy9Var.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
        }
    }
}
