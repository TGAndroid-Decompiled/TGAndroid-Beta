package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class yw3 implements Runnable {
    public final byte a;
    public final cx3 b;

    public yw3(cx3 cx3Var, byte b) {
        this.a = b;
        this.b = cx3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cx3 cx3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    cx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = cx3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, mfe.h(cx3Var.currentAccount).n);
                                vh7 vh7Var = new vh7(cx3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(vh7Var);
                                if (intValue == 0) {
                                    arrayList.add(vh7Var);
                                } else {
                                    arrayList2.add(vh7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                cx3Var.getFileLoader().m(arrayList);
                cx3Var.getFileLoader().m(arrayList2);
                an.h3(new p33(cx3Var, arrayList, arrayList2, (byte) 12));
                return;
            case 1:
                cx3Var.getNotificationCenter().a(cx3Var, 146);
                cx3Var.getNotificationCenter().a(cx3Var, 145);
                cx3Var.getNotificationCenter().a(cx3Var, 144);
                cx3Var.getNotificationCenter().a(cx3Var, 143);
                cx3Var.getNotificationCenter().a(cx3Var, 138);
                cx3Var.getNotificationCenter().a(cx3Var, 139);
                cx3Var.s(false);
                return;
            default:
                try {
                    cx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
        }
    }
}
