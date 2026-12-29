package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
public final class wt3 implements Runnable {
    public final byte a;
    public final bu3 b;
    public final dc7 c;

    public wt3(bu3 bu3Var, dc7 dc7Var, byte b) {
        this.a = b;
        this.b = bu3Var;
        this.c = dc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dc7 dc7Var = this.c;
        bu3 bu3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = bu3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, dc7Var.I0().dc_id);
                    executeFast.bindLong(2, dc7Var.I0().id);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    long currentTimeMillis = System.currentTimeMillis();
                    int i = dc7Var.I0().dc_id;
                    long j = dc7Var.I0().id;
                    bu3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + currentTimeMillis + " WHERE hash = " + i + " AND id = " + j).stepThis().dispose();
                    bu3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dc7Var.k.getObjectSize());
                    dc7Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = bu3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, dc7Var.I0().dc_id);
                    executeFast2.bindLong(3, dc7Var.I0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    return;
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    return;
                }
        }
    }
}
