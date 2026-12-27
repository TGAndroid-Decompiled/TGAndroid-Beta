package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class y20 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public y20(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        y50 y50Var = (y50) this.b;
        File file = (File) this.c;
        synchronized (y50Var.m) {
            int i = 0;
            while (true) {
                int size = y50Var.m.size();
                ArrayList arrayList = y50Var.m;
                if (i < size) {
                    File file2 = (File) arrayList.get(i);
                    if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                        g50 g50Var = y50Var.h;
                        g50Var.b("temporary file deletion failed: " + file2.getName());
                    }
                    i++;
                } else {
                    arrayList.clear();
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y20.run():void");
    }
}
