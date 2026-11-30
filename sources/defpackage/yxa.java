package defpackage;

import java.util.ArrayList;
public final class yxa implements Runnable {
    public final byte a;
    public final zxa b;

    public yxa(zxa zxaVar, byte b) {
        this.a = b;
        this.b = zxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                zxaVar.r = false;
                zxaVar.invalidate();
                zxaVar.a();
                zxaVar.c();
                return;
            case 1:
                zxaVar.invalidate();
                return;
            default:
                zxaVar.setMessageCell(null);
                ArrayList arrayList = zxaVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((j49) obj).x(true);
                }
                arrayList.clear();
                return;
        }
    }
}
