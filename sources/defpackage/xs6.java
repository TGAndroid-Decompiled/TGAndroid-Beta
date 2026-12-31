package defpackage;

import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class xs6 implements Runnable {
    public final byte a;
    public final cw6 b;
    public final dpd c;

    public xs6(cw6 cw6Var, dpd dpdVar, byte b) {
        this.a = b;
        this.b = cw6Var;
        this.c = dpdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "";
        dpd dpdVar = this.c;
        cw6 cw6Var = this.b;
        switch (b) {
            case 0:
                cw6Var.Q.k(dpdVar.set.id, dpdVar);
                cw6Var.getNotificationCenter().k(67, Long.valueOf(dpdVar.set.id), dpdVar);
                return;
            case 1:
                cw6Var.Q.k(dpdVar.set.id, dpdVar);
                cw6Var.getNotificationCenter().k(67, Long.valueOf(dpdVar.set.id), dpdVar);
                return;
            case 2:
                bm6 bm6Var = cw6Var.L[4];
                for (int i = 0; i < dpdVar.documents.size(); i++) {
                    TLRPC.Document document = dpdVar.documents.get(i);
                    bm6Var.k(document.id, document);
                }
                return;
            case 3:
                try {
                    SQLitePreparedStatement executeFast = cw6Var.getMessagesStorage().b.executeFast("REPLACE INTO web_recent_v3 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast.requery();
                    executeFast.bindString(1, "s_" + dpdVar.set.id);
                    executeFast.bindInteger(2, 6);
                    executeFast.bindString(3, "");
                    executeFast.bindString(4, "");
                    executeFast.bindString(5, "");
                    executeFast.bindInteger(6, 0);
                    executeFast.bindInteger(7, 0);
                    executeFast.bindInteger(8, 0);
                    executeFast.bindInteger(9, 0);
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dpdVar.getObjectSize());
                    dpdVar.serializeToStream(nativeByteBuffer);
                    executeFast.bindByteBuffer(10, nativeByteBuffer);
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            default:
                try {
                    SQLitePreparedStatement executeFast2 = cw6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickersets2 VALUES(?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(dpdVar.getObjectSize());
                    dpdVar.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindLong(1, dpdVar.set.id);
                    executeFast2.bindByteBuffer(2, nativeByteBuffer2);
                    executeFast2.bindInteger(3, dpdVar.set.hash);
                    executeFast2.bindLong(4, System.currentTimeMillis());
                    String str2 = dpdVar.set.short_name;
                    if (str2 != null) {
                        str = str2.toLowerCase();
                    }
                    executeFast2.bindString(5, str);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }
}
