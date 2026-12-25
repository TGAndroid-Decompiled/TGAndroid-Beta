package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_toncenter_performApiRequest;
import org.telegram.tlgen.TLMethod_wallet_getTransactionsByMsgHash;
import org.telegram.ui.Wallet.c;
public final class ye5 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final td5 d;
    public final td5 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public int i = -1;
    public int k = -1;
    public final we5 l = new Runnable(this) {
        public final ye5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final ye5 ye5Var = this.b;
            switch (b) {
                case 0:
                    int i = ye5Var.a;
                    if (ye5Var.f) {
                        StringBuilder l = bxb.l(i, "[gram-wallet-polling] account=", " msg_hash=");
                        l.append(ye5Var.b);
                        l.append(" no answer in 45000 ms");
                        rk4.b(l.toString());
                        ye5Var.g++;
                        if (ye5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(ye5Var.i, true);
                            ye5Var.i = -1;
                        }
                        ye5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = ye5Var.a;
                    if (ye5Var.f && ye5Var.k < 0) {
                        final int i3 = ye5Var.j + 1;
                        ye5Var.j = i3;
                        TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
                        tLMethod_toncenter_performApiRequest.endpoint = "/api/v3/traces";
                        tLMethod_toncenter_performApiRequest.query = "msg_hash=" + Uri.encode(ye5Var.b) + "&include_actions=false";
                        ye5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_toncenter_performApiRequest, new oc((byte) 0), new vwc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i4 = i3;
                                ye5 ye5Var2 = ye5Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ye5Var2.f && ye5Var2.g == i4) {
                                            ye5Var2.i = -1;
                                            cn.r(ye5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ye5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ye5Var2.b);
                                            sb.append(" transactions=");
                                            if (wallettransactions == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(wallettransactions.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            rk4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                td5 td5Var = ye5Var2.d;
                                                c cVar = td5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = td5Var.b;
                                                int i5 = cVar.a;
                                                c.q(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    cq7.w1(i5).p4(wallettransactions.users, false);
                                                    cq7.w1(i5).i4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ye5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ye5Var2.f && ye5Var2.g == i4) {
                                                ye5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ye5Var2.b;
                                        if (ye5Var2.f && ye5Var2.j == i4) {
                                            ye5Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = ye5Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    rk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = k09.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                rk4.b(p.toString());
                                            }
                                            if (z) {
                                                ye5Var2.c();
                                                return;
                                            }
                                            we5 we5Var = ye5Var2.m;
                                            if (ye5Var2.f) {
                                                cn.r(we5Var);
                                                cn.h3(we5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, cq7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (ye5Var.f) {
                        final int i4 = ye5Var.g + 1;
                        ye5Var.g = i4;
                        TLMethod_wallet_getTransactionsByMsgHash tLMethod_wallet_getTransactionsByMsgHash = new TLMethod_wallet_getTransactionsByMsgHash();
                        tLMethod_wallet_getTransactionsByMsgHash.msg_hash.add(ye5Var.b);
                        cn.h3(ye5Var.l, 45000L);
                        ye5Var.i = ConnectionsManager.getInstance(ye5Var.a).sendRequestTyped(tLMethod_wallet_getTransactionsByMsgHash, new oc((byte) 0), new vwc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                ye5 ye5Var2 = ye5Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ye5Var2.f && ye5Var2.g == i42) {
                                            ye5Var2.i = -1;
                                            cn.r(ye5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ye5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ye5Var2.b);
                                            sb.append(" transactions=");
                                            if (wallettransactions == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(wallettransactions.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            rk4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                td5 td5Var = ye5Var2.d;
                                                c cVar = td5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = td5Var.b;
                                                int i5 = cVar.a;
                                                c.q(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    cq7.w1(i5).p4(wallettransactions.users, false);
                                                    cq7.w1(i5).i4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ye5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ye5Var2.f && ye5Var2.g == i42) {
                                                ye5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ye5Var2.b;
                                        if (ye5Var2.f && ye5Var2.j == i42) {
                                            ye5Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = ye5Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    rk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = k09.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                rk4.b(p.toString());
                                            }
                                            if (z) {
                                                ye5Var2.c();
                                                return;
                                            }
                                            we5 we5Var = ye5Var2.m;
                                            if (ye5Var2.f) {
                                                cn.r(we5Var);
                                                cn.h3(we5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
            }
        }
    };
    public final we5 m = new Runnable(this) {
        public final ye5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final ye5 ye5Var = this.b;
            switch (b) {
                case 0:
                    int i = ye5Var.a;
                    if (ye5Var.f) {
                        StringBuilder l = bxb.l(i, "[gram-wallet-polling] account=", " msg_hash=");
                        l.append(ye5Var.b);
                        l.append(" no answer in 45000 ms");
                        rk4.b(l.toString());
                        ye5Var.g++;
                        if (ye5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(ye5Var.i, true);
                            ye5Var.i = -1;
                        }
                        ye5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = ye5Var.a;
                    if (ye5Var.f && ye5Var.k < 0) {
                        final int i3 = ye5Var.j + 1;
                        ye5Var.j = i3;
                        TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
                        tLMethod_toncenter_performApiRequest.endpoint = "/api/v3/traces";
                        tLMethod_toncenter_performApiRequest.query = "msg_hash=" + Uri.encode(ye5Var.b) + "&include_actions=false";
                        ye5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_toncenter_performApiRequest, new oc((byte) 0), new vwc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                ye5 ye5Var2 = ye5Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ye5Var2.f && ye5Var2.g == i42) {
                                            ye5Var2.i = -1;
                                            cn.r(ye5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ye5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ye5Var2.b);
                                            sb.append(" transactions=");
                                            if (wallettransactions == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(wallettransactions.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            rk4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                td5 td5Var = ye5Var2.d;
                                                c cVar = td5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = td5Var.b;
                                                int i5 = cVar.a;
                                                c.q(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    cq7.w1(i5).p4(wallettransactions.users, false);
                                                    cq7.w1(i5).i4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ye5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ye5Var2.f && ye5Var2.g == i42) {
                                                ye5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ye5Var2.b;
                                        if (ye5Var2.f && ye5Var2.j == i42) {
                                            ye5Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = ye5Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    rk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = k09.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                rk4.b(p.toString());
                                            }
                                            if (z) {
                                                ye5Var2.c();
                                                return;
                                            }
                                            we5 we5Var = ye5Var2.m;
                                            if (ye5Var2.f) {
                                                cn.r(we5Var);
                                                cn.h3(we5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, cq7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (ye5Var.f) {
                        final int i4 = ye5Var.g + 1;
                        ye5Var.g = i4;
                        TLMethod_wallet_getTransactionsByMsgHash tLMethod_wallet_getTransactionsByMsgHash = new TLMethod_wallet_getTransactionsByMsgHash();
                        tLMethod_wallet_getTransactionsByMsgHash.msg_hash.add(ye5Var.b);
                        cn.h3(ye5Var.l, 45000L);
                        ye5Var.i = ConnectionsManager.getInstance(ye5Var.a).sendRequestTyped(tLMethod_wallet_getTransactionsByMsgHash, new oc((byte) 0), new vwc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                ye5 ye5Var2 = ye5Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ye5Var2.f && ye5Var2.g == i42) {
                                            ye5Var2.i = -1;
                                            cn.r(ye5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ye5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ye5Var2.b);
                                            sb.append(" transactions=");
                                            if (wallettransactions == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(wallettransactions.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            rk4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                td5 td5Var = ye5Var2.d;
                                                c cVar = td5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = td5Var.b;
                                                int i5 = cVar.a;
                                                c.q(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    cq7.w1(i5).p4(wallettransactions.users, false);
                                                    cq7.w1(i5).i4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ye5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ye5Var2.f && ye5Var2.g == i42) {
                                                ye5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ye5Var2.b;
                                        if (ye5Var2.f && ye5Var2.j == i42) {
                                            ye5Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = ye5Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    rk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = k09.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                rk4.b(p.toString());
                                            }
                                            if (z) {
                                                ye5Var2.c();
                                                return;
                                            }
                                            we5 we5Var = ye5Var2.m;
                                            if (ye5Var2.f) {
                                                cn.r(we5Var);
                                                cn.h3(we5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
            }
        }
    };
    public final we5 n = new Runnable(this) {
        public final ye5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final ye5 ye5Var = this.b;
            switch (b) {
                case 0:
                    int i = ye5Var.a;
                    if (ye5Var.f) {
                        StringBuilder l = bxb.l(i, "[gram-wallet-polling] account=", " msg_hash=");
                        l.append(ye5Var.b);
                        l.append(" no answer in 45000 ms");
                        rk4.b(l.toString());
                        ye5Var.g++;
                        if (ye5Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(ye5Var.i, true);
                            ye5Var.i = -1;
                        }
                        ye5Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = ye5Var.a;
                    if (ye5Var.f && ye5Var.k < 0) {
                        final int i3 = ye5Var.j + 1;
                        ye5Var.j = i3;
                        TLMethod_toncenter_performApiRequest tLMethod_toncenter_performApiRequest = new TLMethod_toncenter_performApiRequest();
                        tLMethod_toncenter_performApiRequest.endpoint = "/api/v3/traces";
                        tLMethod_toncenter_performApiRequest.query = "msg_hash=" + Uri.encode(ye5Var.b) + "&include_actions=false";
                        ye5Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_toncenter_performApiRequest, new oc((byte) 0), new vwc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                ye5 ye5Var2 = ye5Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ye5Var2.f && ye5Var2.g == i42) {
                                            ye5Var2.i = -1;
                                            cn.r(ye5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ye5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ye5Var2.b);
                                            sb.append(" transactions=");
                                            if (wallettransactions == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(wallettransactions.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            rk4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                td5 td5Var = ye5Var2.d;
                                                c cVar = td5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = td5Var.b;
                                                int i5 = cVar.a;
                                                c.q(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    cq7.w1(i5).p4(wallettransactions.users, false);
                                                    cq7.w1(i5).i4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ye5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ye5Var2.f && ye5Var2.g == i42) {
                                                ye5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ye5Var2.b;
                                        if (ye5Var2.f && ye5Var2.j == i42) {
                                            ye5Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = ye5Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    rk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = k09.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                rk4.b(p.toString());
                                            }
                                            if (z) {
                                                ye5Var2.c();
                                                return;
                                            }
                                            we5 we5Var = ye5Var2.m;
                                            if (ye5Var2.f) {
                                                cn.r(we5Var);
                                                cn.h3(we5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, cq7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (ye5Var.f) {
                        final int i4 = ye5Var.g + 1;
                        ye5Var.g = i4;
                        TLMethod_wallet_getTransactionsByMsgHash tLMethod_wallet_getTransactionsByMsgHash = new TLMethod_wallet_getTransactionsByMsgHash();
                        tLMethod_wallet_getTransactionsByMsgHash.msg_hash.add(ye5Var.b);
                        cn.h3(ye5Var.l, 45000L);
                        ye5Var.i = ConnectionsManager.getInstance(ye5Var.a).sendRequestTyped(tLMethod_wallet_getTransactionsByMsgHash, new oc((byte) 0), new vwc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                ye5 ye5Var2 = ye5Var;
                                switch (b2) {
                                    case 0:
                                        TL_wallet.walletTransactions wallettransactions = (TL_wallet.walletTransactions) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (ye5Var2.f && ye5Var2.g == i42) {
                                            ye5Var2.i = -1;
                                            cn.r(ye5Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(ye5Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(ye5Var2.b);
                                            sb.append(" transactions=");
                                            if (wallettransactions == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(wallettransactions.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (tL_error != null) {
                                                obj3 = Integer.valueOf(tL_error.code);
                                            }
                                            sb.append(obj3);
                                            rk4.b(sb.toString());
                                            if (tL_error == null && wallettransactions != null) {
                                                td5 td5Var = ye5Var2.d;
                                                c cVar = td5Var.a;
                                                TL_wallet.walletTransaction wallettransaction = td5Var.b;
                                                int i5 = cVar.a;
                                                c.q(wallettransactions.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = wallettransactions.transactions.iterator();
                                                if (it.hasNext()) {
                                                    cq7.w1(i5).p4(wallettransactions.users, false);
                                                    cq7.w1(i5).i4(wallettransactions.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    ye5Var2.c();
                                                    return;
                                                }
                                            }
                                            if (ye5Var2.f && ye5Var2.g == i42) {
                                                ye5Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        String str = ye5Var2.b;
                                        if (ye5Var2.f && ye5Var2.j == i42) {
                                            ye5Var2.k = -1;
                                            if (apiresponse != null && apiresponse.response != null) {
                                                try {
                                                    z = ye5Var2.a(new JSONObject(apiresponse.response.data));
                                                } catch (Exception e) {
                                                    rk4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = k09.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (tL_error2 != null) {
                                                    obj3 = Integer.valueOf(tL_error2.code);
                                                }
                                                p.append(obj3);
                                                rk4.b(p.toString());
                                            }
                                            if (z) {
                                                ye5Var2.c();
                                                return;
                                            }
                                            we5 we5Var = ye5Var2.m;
                                            if (ye5Var2.f) {
                                                cn.r(we5Var);
                                                cn.h3(we5Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
            }
        }
    };

    public ye5(int i, String str, String str2, td5 td5Var, td5 td5Var2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = td5Var;
        this.e = td5Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        String optString;
        boolean z;
        JSONObject jSONObject2;
        JSONObject optJSONObject2;
        boolean z2;
        String optString2;
        pe5 pe5Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        if (optJSONArray == null) {
            optJSONObject = null;
        } else {
            optJSONObject = optJSONArray.optJSONObject(0);
        }
        String str = this.b;
        if (optJSONObject == null) {
            rk4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
            return false;
        }
        JSONObject optJSONObject3 = optJSONObject.optJSONObject("trace_info");
        if (optJSONObject3 == null) {
            optString = "";
        } else {
            optString = optJSONObject3.optString("trace_state");
        }
        if (!optJSONObject.optBoolean("is_incomplete", true) && "complete".equals(optString) && (optJSONObject3 == null || optJSONObject3.optInt("pending_messages", 0) == 0)) {
            z = true;
        } else {
            z = false;
        }
        JSONObject optJSONObject4 = optJSONObject.optJSONObject("transactions");
        JSONArray optJSONArray2 = optJSONObject.optJSONArray("transactions_order");
        if (optJSONObject4 != null && optJSONArray2 != null) {
            jSONObject2 = null;
            for (int i = 0; i < optJSONArray2.length() && jSONObject2 == null; i++) {
                JSONObject optJSONObject5 = optJSONObject4.optJSONObject(optJSONArray2.optString(i));
                if (optJSONObject5 != null && c.b(optJSONObject5.optString("account"), this.c)) {
                    jSONObject2 = optJSONObject5;
                }
            }
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 == null) {
            StringBuilder p = k09.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            hd9.r(", no transaction of the wallet yet", p);
            return false;
        }
        JSONObject optJSONObject6 = jSONObject2.optJSONObject("description");
        if (optJSONObject6 == null) {
            optJSONObject2 = null;
        } else {
            optJSONObject2 = optJSONObject6.optJSONObject("compute_ph");
            jSONObject3 = optJSONObject6.optJSONObject("action");
        }
        if (optJSONObject6 != null && !optJSONObject6.optBoolean("aborted", false) && ((optJSONObject2 == null || optJSONObject2.optBoolean("success", true)) && (jSONObject3 == null || jSONObject3.optBoolean("success", true)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        JSONObject optJSONObject7 = jSONObject2.optJSONObject("in_msg");
        String optString3 = jSONObject2.optString("hash");
        String str2 = jSONObject2.optString("lt") + ":" + optString3;
        StringBuilder p2 = k09.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        k09.A(", wallet tx id=", str2, " in_msg=", p2);
        if (optJSONObject7 == null) {
            optString2 = "none";
        } else {
            optString2 = optJSONObject7.optString("hash");
        }
        p2.append(optString2);
        p2.append(" success=");
        p2.append(z2);
        rk4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString3)) {
            return false;
        }
        td5 td5Var = this.e;
        c cVar = td5Var.a;
        TL_wallet.walletTransaction wallettransaction = td5Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        jz6.w(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.V(sb.toString());
        wallettransaction.id = str2;
        cVar.h(wallettransaction, z2, optString3);
        if (wallettransaction.nft != null && (pe5Var = cVar.o) != null) {
            pe5Var.i(wallettransaction);
            cVar.o.d();
        }
        cVar.O();
        return true;
    }

    public final void b() {
        if (!this.f) {
            return;
        }
        int i = this.h;
        long j = o[i];
        if (i < 4) {
            this.h = i + 1;
        }
        cn.h3(this.n, j);
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        cn.r(this.n);
        cn.r(this.l);
        cn.r(this.m);
        int i = this.i;
        int i2 = this.a;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.i, true);
            this.i = -1;
        }
        if (this.k >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.k, true);
            this.k = -1;
        }
    }
}
