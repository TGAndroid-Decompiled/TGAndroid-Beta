package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class zg6 implements Runnable {
    public final byte a;
    public final ih6 b;

    public zg6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                ih6 ih6Var2 = this.b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SQLiteCursor queryFinalized = ih6Var2.getMessagesStorage().b.queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        ?? obj = new Object();
                        obj.a = queryFinalized.longValue(0);
                        obj.b = queryFinalized.intValue(1);
                        obj.c = queryFinalized.intValue(2);
                        obj.d = queryFinalized.intValue(3);
                        obj.f = queryFinalized.intValue(5);
                        obj.e = ih6Var2.currentAccount;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(4);
                        if (byteBufferValue != null) {
                            s87 s87Var = new s87(ih6Var2.currentAccount, TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), false, false);
                            obj.h = s87Var;
                            oj7.d(s87Var.k, arrayList4, arrayList5, null);
                            byteBufferValue.reuse();
                        }
                        arrayList.add(obj);
                        boolean y = uh3.y(obj.a);
                        long j = obj.a;
                        if (y) {
                            if (!arrayList5.contains(Long.valueOf(-j))) {
                                arrayList5.add(Long.valueOf(-obj.a));
                            }
                        } else if (uh3.D(j) && !arrayList4.contains(Long.valueOf(obj.a))) {
                            arrayList4.add(Long.valueOf(obj.a));
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList5.isEmpty()) {
                        ih6Var2.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                    }
                    ih6Var2.getMessagesStorage().m0(arrayList4, arrayList2, false);
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                if (!arrayList.isEmpty()) {
                    ol.d3(new y95(ih6Var2, arrayList2, arrayList3, arrayList, (byte) 14));
                    return;
                }
                return;
            case 1:
                ih6Var.J.clear();
                ih6Var.K.b();
                ih6.s();
                ds7.e().k(284, new Object[0]);
                return;
            case 2:
                ih6Var.I = 0L;
                ih6Var.G.clear();
                ih6Var.a.b();
                ih6Var.b.clear();
                ih6Var.s = null;
                ih6Var.r(true);
                return;
            case 3:
                ih6Var.L = Boolean.FALSE;
                try {
                    ((ucd) ((fj4) ih6Var.N).b).d();
                    ih6Var.p();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 4:
                ih6 f = ih6.f(ih6Var.getAccountInstance().a);
                ih6Var.getNotificationCenter().a(f, 1);
                ih6Var.getNotificationCenter().a(f, 7);
                ih6Var.getNotificationCenter().a(f, 50);
                return;
            case 5:
                ArrayList arrayList6 = ih6Var.b;
                for (int i = 0; i < arrayList6.size(); i++) {
                    hh6 hh6Var = (hh6) arrayList6.get(i);
                    TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                    tL_messages_editMessage.peer = ih6Var.getMessagesController().j1(hh6Var.a);
                    tL_messages_editMessage.id = hh6Var.b;
                    tL_messages_editMessage.flags |= 16384;
                    TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                    tL_messages_editMessage.media = tL_inputMediaGeoLive;
                    tL_inputMediaGeoLive.stopped = true;
                    tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
                    ih6Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new ah6(ih6Var, (byte) 0));
                }
                arrayList6.clear();
                ih6Var.a.b();
                ih6Var.l(null, 2);
                ih6Var.r(true);
                ol.d3(new zg6(ih6Var, (byte) 1));
                return;
            default:
                ih6Var.a(true);
                return;
        }
    }
}
