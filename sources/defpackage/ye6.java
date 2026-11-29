package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class ye6 implements Runnable {
    public final byte a;
    public final hf6 b;

    public ye6(hf6 hf6Var, byte b) {
        this.a = b;
        this.b = hf6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hf6 hf6Var = this.b;
        switch (b) {
            case 0:
                hf6 hf6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = hf6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = hf6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            s67 s67Var = new s67(hf6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = s67Var;
                            nh7.d(s67Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = fh3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (fh3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        hf6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    hf6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    hm.c3(new y75(hf6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    return;
                }
                return;
            case 1:
                hf6Var.J.clear();
                hf6Var.K.b();
                hf6.s();
                op7.e().k(284, new Object[0]);
                return;
            case 2:
                hf6Var.I = 0L;
                hf6Var.G.clear();
                hf6Var.a.b();
                hf6Var.b.clear();
                hf6Var.s = null;
                hf6Var.r(true);
                return;
            case 3:
                hf6Var.L = Boolean.FALSE;
                try {
                    ((m9d) ((a54) hf6Var.N).b).d();
                    hf6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                hf6 f = hf6.f(hf6Var.getAccountInstance().a);
                hf6Var.getNotificationCenter().a(f, 1);
                hf6Var.getNotificationCenter().a(f, 7);
                hf6Var.getNotificationCenter().a(f, 50);
                return;
            case 5:
                ArrayList arrayList6 = hf6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    gf6 gf6Var = (gf6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = hf6Var.getMessagesController().k1(gf6Var.a);
                    tL_messages_editMessage.id = gf6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    hf6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new ze6(hf6Var, (byte) 0));
                }
                arrayList6.clear();
                hf6Var.a.b();
                hf6Var.l(null, 2);
                hf6Var.r(true);
                hm.c3(new ye6(hf6Var, (byte) 1));
                return;
            default:
                hf6Var.a(true);
                return;
        }
    }
}
