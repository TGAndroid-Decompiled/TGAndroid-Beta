package defpackage;

import java.util.ArrayList;
public final class zeb implements Runnable {
    public final byte a;
    public final afb b;

    public zeb(afb afbVar, byte b) {
        this.a = b;
        this.b = afbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        afb afbVar = this.b;
        switch (b) {
            case 0:
                afbVar.r = false;
                afbVar.invalidate();
                afbVar.a();
                afbVar.c();
                return;
            case 1:
                afbVar.invalidate();
                return;
            default:
                afbVar.setMessageCell(null);
                ArrayList arrayList = afbVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((vj9) obj).y(true);
                }
                arrayList.clear();
                return;
        }
    }
}
