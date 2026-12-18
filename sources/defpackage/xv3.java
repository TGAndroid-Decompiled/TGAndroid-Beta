package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class xv3 implements Runnable {
    public final byte a;
    public final bw3 b;

    public xv3(bw3 bw3Var, byte b) {
        this.a = b;
        this.b = bw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bw3 bw3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    bw3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = bw3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, ztc.h(bw3Var.currentAccount).n);
                                ug7 ug7Var = new ug7(bw3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(ug7Var);
                                if (intValue == 0) {
                                    arrayList.add(ug7Var);
                                } else {
                                    arrayList2.add(ug7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                bw3Var.getFileLoader().m(arrayList);
                bw3Var.getFileLoader().m(arrayList2);
                cm.f3(new l43(bw3Var, arrayList, arrayList2, (byte) 11));
                return;
            case 1:
                bw3Var.getNotificationCenter().a(bw3Var, 146);
                bw3Var.getNotificationCenter().a(bw3Var, 145);
                bw3Var.getNotificationCenter().a(bw3Var, 144);
                bw3Var.getNotificationCenter().a(bw3Var, 143);
                bw3Var.getNotificationCenter().a(bw3Var, 138);
                bw3Var.getNotificationCenter().a(bw3Var, 139);
                bw3Var.s(false);
                return;
            default:
                try {
                    bw3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
        }
    }
}
