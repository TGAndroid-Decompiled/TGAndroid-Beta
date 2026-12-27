package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
public final class xw3 implements Runnable {
    public final byte a;
    public final cx3 b;
    public final vh7 c;

    public xw3(cx3 cx3Var, vh7 vh7Var, byte b) {
        this.a = b;
        this.b = cx3Var;
        this.c = vh7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vh7 vh7Var = this.c;
        cx3 cx3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = cx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, vh7Var.I0().dc_id);
                    executeFast.bindLong(2, vh7Var.I0().id);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    long currentTimeMillis = System.currentTimeMillis();
                    int i = vh7Var.I0().dc_id;
                    long j = vh7Var.I0().id;
                    cx3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + currentTimeMillis + " WHERE hash = " + i + " AND id = " + j).stepThis().dispose();
                    cx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(vh7Var.k.getObjectSize());
                    vh7Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = cx3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, vh7Var.I0().dc_id);
                    executeFast2.bindLong(3, vh7Var.I0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    return;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    return;
                }
        }
    }
}
