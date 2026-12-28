package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
public final class wz8 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public wz8(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        qkb qkbVar = ((hkb) this.c).d;
        gkb gkbVar = qkbVar.r0;
        int i = qkbVar.h;
        gkbVar.E0 = (ArrayList) this.d;
        gkbVar.C0 = i;
        gkbVar.setAdapter(null);
        gkbVar.setAdapter(gkbVar.D0);
        gkbVar.setCurrentItem(this.b);
        gkbVar.G0 = true;
    }

    private final void b() {
        enb enbVar = (enb) this.c;
        String str = (String) this.d;
        ArrayList arrayList = new ArrayList(1);
        ?? obj = new Object();
        obj.a = str;
        obj.b = null;
        arrayList.add(obj);
        sy6.e0(enbVar.a).R(arrayList, 15, false, false, new yma((Object) enbVar, this.b, str, (Object) arrayList, (byte) 11));
    }

    private final void c() {
        dfe dfeVar = (dfe) this.c;
        xl7 xl7Var = (xl7) this.d;
        ArrayList arrayList = new ArrayList();
        xo6 xo6Var = new xo6();
        xo6 xo6Var2 = new xo6();
        try {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            SQLiteDatabase sQLiteDatabase = xl7Var.b;
            Locale locale = Locale.US;
            int i = 0;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
            while (queryFinalized.next()) {
                long longValue = queryFinalized.longValue(0);
                if (!fj3.B(longValue)) {
                    arrayList.add(Long.valueOf(longValue));
                    if (fj3.D(longValue)) {
                        arrayList2.add(Long.valueOf(longValue));
                    } else {
                        arrayList3.add(Long.valueOf(-longValue));
                    }
                }
            }
            queryFinalized.dispose();
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                xl7Var.n0(arrayList2, arrayList4, false);
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    qzc qzcVar = (qzc) obj;
                    xo6Var.k(qzcVar.id, qzcVar);
                }
            }
            if (!arrayList3.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                xl7Var.S(TextUtils.join(",", arrayList3), arrayList5);
                int size2 = arrayList5.size();
                while (i < size2) {
                    Object obj2 = arrayList5.get(i);
                    i++;
                    tub tubVar = (tub) obj2;
                    xo6Var2.k(tubVar.id, tubVar);
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        nm.h3(new dbb(dfeVar, this.b, arrayList, xo6Var, xo6Var2));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz8.run():void");
    }

    public wz8(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public wz8(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
