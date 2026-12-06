package defpackage;

import java.util.ArrayList;
public final class z2b implements Runnable {
    public final byte a;
    public final a3b b;

    public z2b(a3b a3bVar, byte b) {
        this.a = b;
        this.b = a3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        a3b a3bVar = this.b;
        switch (b) {
            case 0:
                a3bVar.r = false;
                a3bVar.invalidate();
                a3bVar.a();
                a3bVar.c();
                return;
            case 1:
                a3bVar.invalidate();
                return;
            default:
                a3bVar.setMessageCell(null);
                ArrayList arrayList = a3bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((d99) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
