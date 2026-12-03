package defpackage;

import java.util.ArrayList;
public final class ys3 implements Runnable {
    public final byte a;
    public final pic b;
    public final ArrayList c;

    public ys3(pic picVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = picVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        pic picVar = this.b;
        switch (b) {
            case 0:
                picVar.a(arrayList);
                return;
            default:
                if (picVar != null) {
                    picVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
