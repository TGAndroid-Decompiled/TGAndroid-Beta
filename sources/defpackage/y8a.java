package defpackage;

import java.util.ArrayList;
public final class y8a implements Runnable {
    public final byte a;
    public final hba b;
    public final long c;
    public final ArrayList d;

    public y8a(hba hbaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.getMessagesController().w3(arrayList, j);
                return;
            case 1:
                hbaVar.getMessagesController().w3(arrayList, j);
                return;
            default:
                hbaVar.getMessagesController().w3(arrayList, j);
                return;
        }
    }
}
