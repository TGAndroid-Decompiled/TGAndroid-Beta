package defpackage;

import java.util.ArrayList;
public final class zaa implements Runnable {
    public final byte a;
    public final cda b;
    public final long c;
    public final ArrayList d;

    public zaa(cda cdaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        cda cdaVar = this.b;
        switch (b) {
            case 0:
                cdaVar.getMessagesController().s3(arrayList, j);
                return;
            case 1:
                cdaVar.getMessagesController().s3(arrayList, j);
                return;
            default:
                cdaVar.getMessagesController().s3(arrayList, j);
                return;
        }
    }
}
