package defpackage;

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class wt3 implements Runnable {
    public final byte a;
    public final au3 b;

    public wt3(au3 au3Var, byte b) {
        this.a = b;
        this.b = au3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        au3 au3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    au3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = au3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, b6f.h(au3Var.currentAccount).n);
                                xa7 xa7Var = new xa7(au3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(xa7Var);
                                if (intValue == 0) {
                                    arrayList.add(xa7Var);
                                } else {
                                    arrayList2.add(xa7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                au3Var.getFileLoader().m(arrayList);
                au3Var.getFileLoader().m(arrayList2);
                nm.h3(new u03(au3Var, arrayList, arrayList2, (byte) 12));
                return;
            case 1:
                au3Var.getNotificationCenter().a(au3Var, 146);
                au3Var.getNotificationCenter().a(au3Var, 145);
                au3Var.getNotificationCenter().a(au3Var, 144);
                au3Var.getNotificationCenter().a(au3Var, 143);
                au3Var.getNotificationCenter().a(au3Var, 138);
                au3Var.getNotificationCenter().a(au3Var, 139);
                au3Var.s(false);
                return;
            default:
                try {
                    au3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
    }
}
