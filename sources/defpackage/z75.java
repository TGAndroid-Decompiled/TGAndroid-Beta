package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class z75 {
    public static final long[] o = {500, 1000, 3000, 5000, 10000};
    public final int a;
    public final String b;
    public final String c;
    public final t65 d;
    public final t65 e;
    public boolean f;
    public int g;
    public int h;
    public int j;
    public int i = -1;
    public int k = -1;
    public final x75 l = new Runnable(this) {
        public final z75 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final z75 z75Var = this.b;
            switch (b) {
                case 0:
                    int i = z75Var.a;
                    if (z75Var.f) {
                        StringBuilder n = loa.n(i, "[gram-wallet-polling] account=", " msg_hash=");
                        n.append(z75Var.b);
                        n.append(" no answer in 45000 ms");
                        qe4.b(n.toString());
                        z75Var.g++;
                        if (z75Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(z75Var.i, true);
                            z75Var.i = -1;
                        }
                        z75Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = z75Var.a;
                    if (z75Var.f && z75Var.k < 0) {
                        final int i3 = z75Var.j + 1;
                        z75Var.j = i3;
                        ?? tLMethod = new TLMethod();
                        tLMethod.endpoint = "/api/v3/traces";
                        tLMethod.query = "msg_hash=" + Uri.encode(z75Var.b) + "&include_actions=false";
                        z75Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new mc((byte) 0), new rjf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                nub nubVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i4 = i3;
                                z75 z75Var2 = z75Var;
                                switch (b2) {
                                    case 0:
                                        hvd hvdVar = (hvd) obj;
                                        jxb jxbVar = (jxb) obj2;
                                        if (z75Var2.f && z75Var2.g == i4) {
                                            z75Var2.i = -1;
                                            pm.r(z75Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(z75Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(z75Var2.b);
                                            sb.append(" transactions=");
                                            if (hvdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(hvdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (jxbVar != null) {
                                                obj3 = Integer.valueOf(jxbVar.code);
                                            }
                                            sb.append(obj3);
                                            qe4.b(sb.toString());
                                            if (jxbVar == null && hvdVar != null) {
                                                t65 t65Var = z75Var2.d;
                                                c cVar = t65Var.a;
                                                TL_wallet.walletTransaction wallettransaction = t65Var.b;
                                                int i5 = cVar.a;
                                                c.q(hvdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = hvdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    gg7.w1(i5).o4(hvdVar.users, false);
                                                    gg7.w1(i5).h4(hvdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    z75Var2.c();
                                                    return;
                                                }
                                            }
                                            if (z75Var2.f && z75Var2.g == i4) {
                                                z75Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        otd otdVar = (otd) obj;
                                        jxb jxbVar2 = (jxb) obj2;
                                        String str = z75Var2.b;
                                        if (z75Var2.f && z75Var2.j == i4) {
                                            z75Var2.k = -1;
                                            if (otdVar != null && (nubVar = otdVar.response) != null) {
                                                try {
                                                    z = z75Var2.a(l8i.c(nubVar.data));
                                                } catch (Exception e) {
                                                    qe4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = qp8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (jxbVar2 != null) {
                                                    obj3 = Integer.valueOf(jxbVar2.code);
                                                }
                                                p.append(obj3);
                                                qe4.b(p.toString());
                                            }
                                            if (z) {
                                                z75Var2.c();
                                                return;
                                            }
                                            x75 x75Var = z75Var2.m;
                                            if (z75Var2.f) {
                                                pm.r(x75Var);
                                                pm.i3(x75Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, gg7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (z75Var.f) {
                        final int i4 = z75Var.g + 1;
                        z75Var.g = i4;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.msg_hash = new ArrayList<>();
                        tLMethod2.msg_hash.add(z75Var.b);
                        pm.i3(z75Var.l, 45000L);
                        z75Var.i = ConnectionsManager.getInstance(z75Var.a).sendRequestTyped(tLMethod2, new mc((byte) 0), new rjf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                nub nubVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                z75 z75Var2 = z75Var;
                                switch (b2) {
                                    case 0:
                                        hvd hvdVar = (hvd) obj;
                                        jxb jxbVar = (jxb) obj2;
                                        if (z75Var2.f && z75Var2.g == i42) {
                                            z75Var2.i = -1;
                                            pm.r(z75Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(z75Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(z75Var2.b);
                                            sb.append(" transactions=");
                                            if (hvdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(hvdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (jxbVar != null) {
                                                obj3 = Integer.valueOf(jxbVar.code);
                                            }
                                            sb.append(obj3);
                                            qe4.b(sb.toString());
                                            if (jxbVar == null && hvdVar != null) {
                                                t65 t65Var = z75Var2.d;
                                                c cVar = t65Var.a;
                                                TL_wallet.walletTransaction wallettransaction = t65Var.b;
                                                int i5 = cVar.a;
                                                c.q(hvdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = hvdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    gg7.w1(i5).o4(hvdVar.users, false);
                                                    gg7.w1(i5).h4(hvdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    z75Var2.c();
                                                    return;
                                                }
                                            }
                                            if (z75Var2.f && z75Var2.g == i42) {
                                                z75Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        otd otdVar = (otd) obj;
                                        jxb jxbVar2 = (jxb) obj2;
                                        String str = z75Var2.b;
                                        if (z75Var2.f && z75Var2.j == i42) {
                                            z75Var2.k = -1;
                                            if (otdVar != null && (nubVar = otdVar.response) != null) {
                                                try {
                                                    z = z75Var2.a(l8i.c(nubVar.data));
                                                } catch (Exception e) {
                                                    qe4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = qp8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (jxbVar2 != null) {
                                                    obj3 = Integer.valueOf(jxbVar2.code);
                                                }
                                                p.append(obj3);
                                                qe4.b(p.toString());
                                            }
                                            if (z) {
                                                z75Var2.c();
                                                return;
                                            }
                                            x75 x75Var = z75Var2.m;
                                            if (z75Var2.f) {
                                                pm.r(x75Var);
                                                pm.i3(x75Var, 10000L);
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
    public final x75 m = new Runnable(this) {
        public final z75 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final z75 z75Var = this.b;
            switch (b) {
                case 0:
                    int i = z75Var.a;
                    if (z75Var.f) {
                        StringBuilder n = loa.n(i, "[gram-wallet-polling] account=", " msg_hash=");
                        n.append(z75Var.b);
                        n.append(" no answer in 45000 ms");
                        qe4.b(n.toString());
                        z75Var.g++;
                        if (z75Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(z75Var.i, true);
                            z75Var.i = -1;
                        }
                        z75Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = z75Var.a;
                    if (z75Var.f && z75Var.k < 0) {
                        final int i3 = z75Var.j + 1;
                        z75Var.j = i3;
                        ?? tLMethod = new TLMethod();
                        tLMethod.endpoint = "/api/v3/traces";
                        tLMethod.query = "msg_hash=" + Uri.encode(z75Var.b) + "&include_actions=false";
                        z75Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new mc((byte) 0), new rjf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                nub nubVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                z75 z75Var2 = z75Var;
                                switch (b2) {
                                    case 0:
                                        hvd hvdVar = (hvd) obj;
                                        jxb jxbVar = (jxb) obj2;
                                        if (z75Var2.f && z75Var2.g == i42) {
                                            z75Var2.i = -1;
                                            pm.r(z75Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(z75Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(z75Var2.b);
                                            sb.append(" transactions=");
                                            if (hvdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(hvdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (jxbVar != null) {
                                                obj3 = Integer.valueOf(jxbVar.code);
                                            }
                                            sb.append(obj3);
                                            qe4.b(sb.toString());
                                            if (jxbVar == null && hvdVar != null) {
                                                t65 t65Var = z75Var2.d;
                                                c cVar = t65Var.a;
                                                TL_wallet.walletTransaction wallettransaction = t65Var.b;
                                                int i5 = cVar.a;
                                                c.q(hvdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = hvdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    gg7.w1(i5).o4(hvdVar.users, false);
                                                    gg7.w1(i5).h4(hvdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    z75Var2.c();
                                                    return;
                                                }
                                            }
                                            if (z75Var2.f && z75Var2.g == i42) {
                                                z75Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        otd otdVar = (otd) obj;
                                        jxb jxbVar2 = (jxb) obj2;
                                        String str = z75Var2.b;
                                        if (z75Var2.f && z75Var2.j == i42) {
                                            z75Var2.k = -1;
                                            if (otdVar != null && (nubVar = otdVar.response) != null) {
                                                try {
                                                    z = z75Var2.a(l8i.c(nubVar.data));
                                                } catch (Exception e) {
                                                    qe4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = qp8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (jxbVar2 != null) {
                                                    obj3 = Integer.valueOf(jxbVar2.code);
                                                }
                                                p.append(obj3);
                                                qe4.b(p.toString());
                                            }
                                            if (z) {
                                                z75Var2.c();
                                                return;
                                            }
                                            x75 x75Var = z75Var2.m;
                                            if (z75Var2.f) {
                                                pm.r(x75Var);
                                                pm.i3(x75Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, gg7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (z75Var.f) {
                        final int i4 = z75Var.g + 1;
                        z75Var.g = i4;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.msg_hash = new ArrayList<>();
                        tLMethod2.msg_hash.add(z75Var.b);
                        pm.i3(z75Var.l, 45000L);
                        z75Var.i = ConnectionsManager.getInstance(z75Var.a).sendRequestTyped(tLMethod2, new mc((byte) 0), new rjf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                nub nubVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                z75 z75Var2 = z75Var;
                                switch (b2) {
                                    case 0:
                                        hvd hvdVar = (hvd) obj;
                                        jxb jxbVar = (jxb) obj2;
                                        if (z75Var2.f && z75Var2.g == i42) {
                                            z75Var2.i = -1;
                                            pm.r(z75Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(z75Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(z75Var2.b);
                                            sb.append(" transactions=");
                                            if (hvdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(hvdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (jxbVar != null) {
                                                obj3 = Integer.valueOf(jxbVar.code);
                                            }
                                            sb.append(obj3);
                                            qe4.b(sb.toString());
                                            if (jxbVar == null && hvdVar != null) {
                                                t65 t65Var = z75Var2.d;
                                                c cVar = t65Var.a;
                                                TL_wallet.walletTransaction wallettransaction = t65Var.b;
                                                int i5 = cVar.a;
                                                c.q(hvdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = hvdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    gg7.w1(i5).o4(hvdVar.users, false);
                                                    gg7.w1(i5).h4(hvdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    z75Var2.c();
                                                    return;
                                                }
                                            }
                                            if (z75Var2.f && z75Var2.g == i42) {
                                                z75Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        otd otdVar = (otd) obj;
                                        jxb jxbVar2 = (jxb) obj2;
                                        String str = z75Var2.b;
                                        if (z75Var2.f && z75Var2.j == i42) {
                                            z75Var2.k = -1;
                                            if (otdVar != null && (nubVar = otdVar.response) != null) {
                                                try {
                                                    z = z75Var2.a(l8i.c(nubVar.data));
                                                } catch (Exception e) {
                                                    qe4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = qp8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (jxbVar2 != null) {
                                                    obj3 = Integer.valueOf(jxbVar2.code);
                                                }
                                                p.append(obj3);
                                                qe4.b(p.toString());
                                            }
                                            if (z) {
                                                z75Var2.c();
                                                return;
                                            }
                                            x75 x75Var = z75Var2.m;
                                            if (z75Var2.f) {
                                                pm.r(x75Var);
                                                pm.i3(x75Var, 10000L);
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
    public final x75 n = new Runnable(this) {
        public final z75 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            final z75 z75Var = this.b;
            switch (b) {
                case 0:
                    int i = z75Var.a;
                    if (z75Var.f) {
                        StringBuilder n = loa.n(i, "[gram-wallet-polling] account=", " msg_hash=");
                        n.append(z75Var.b);
                        n.append(" no answer in 45000 ms");
                        qe4.b(n.toString());
                        z75Var.g++;
                        if (z75Var.i >= 0) {
                            ConnectionsManager.getInstance(i).cancelRequest(z75Var.i, true);
                            z75Var.i = -1;
                        }
                        z75Var.b();
                        return;
                    }
                    return;
                case 1:
                    int i2 = z75Var.a;
                    if (z75Var.f && z75Var.k < 0) {
                        final int i3 = z75Var.j + 1;
                        z75Var.j = i3;
                        ?? tLMethod = new TLMethod();
                        tLMethod.endpoint = "/api/v3/traces";
                        tLMethod.query = "msg_hash=" + Uri.encode(z75Var.b) + "&include_actions=false";
                        z75Var.k = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod, new mc((byte) 0), new rjf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                nub nubVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i3;
                                z75 z75Var2 = z75Var;
                                switch (b2) {
                                    case 0:
                                        hvd hvdVar = (hvd) obj;
                                        jxb jxbVar = (jxb) obj2;
                                        if (z75Var2.f && z75Var2.g == i42) {
                                            z75Var2.i = -1;
                                            pm.r(z75Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(z75Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(z75Var2.b);
                                            sb.append(" transactions=");
                                            if (hvdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(hvdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (jxbVar != null) {
                                                obj3 = Integer.valueOf(jxbVar.code);
                                            }
                                            sb.append(obj3);
                                            qe4.b(sb.toString());
                                            if (jxbVar == null && hvdVar != null) {
                                                t65 t65Var = z75Var2.d;
                                                c cVar = t65Var.a;
                                                TL_wallet.walletTransaction wallettransaction = t65Var.b;
                                                int i5 = cVar.a;
                                                c.q(hvdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = hvdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    gg7.w1(i5).o4(hvdVar.users, false);
                                                    gg7.w1(i5).h4(hvdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    z75Var2.c();
                                                    return;
                                                }
                                            }
                                            if (z75Var2.f && z75Var2.g == i42) {
                                                z75Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        otd otdVar = (otd) obj;
                                        jxb jxbVar2 = (jxb) obj2;
                                        String str = z75Var2.b;
                                        if (z75Var2.f && z75Var2.j == i42) {
                                            z75Var2.k = -1;
                                            if (otdVar != null && (nubVar = otdVar.response) != null) {
                                                try {
                                                    z = z75Var2.a(l8i.c(nubVar.data));
                                                } catch (Exception e) {
                                                    qe4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = qp8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (jxbVar2 != null) {
                                                    obj3 = Integer.valueOf(jxbVar2.code);
                                                }
                                                p.append(obj3);
                                                qe4.b(p.toString());
                                            }
                                            if (z) {
                                                z75Var2.c();
                                                return;
                                            }
                                            x75 x75Var = z75Var2.m;
                                            if (z75Var2.f) {
                                                pm.r(x75Var);
                                                pm.i3(x75Var, 10000L);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, gg7.w1(i2).x3, 0);
                        return;
                    }
                    return;
                default:
                    if (z75Var.f) {
                        final int i4 = z75Var.g + 1;
                        z75Var.g = i4;
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.msg_hash = new ArrayList<>();
                        tLMethod2.msg_hash.add(z75Var.b);
                        pm.i3(z75Var.l, 45000L);
                        z75Var.i = ConnectionsManager.getInstance(z75Var.a).sendRequestTyped(tLMethod2, new mc((byte) 0), new rjf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                Integer valueOf;
                                nub nubVar;
                                byte b2 = r3;
                                Object obj3 = "none";
                                boolean z = false;
                                int i42 = i4;
                                z75 z75Var2 = z75Var;
                                switch (b2) {
                                    case 0:
                                        hvd hvdVar = (hvd) obj;
                                        jxb jxbVar = (jxb) obj2;
                                        if (z75Var2.f && z75Var2.g == i42) {
                                            z75Var2.i = -1;
                                            pm.r(z75Var2.l);
                                            StringBuilder sb = new StringBuilder("[gram-wallet-polling] account=");
                                            sb.append(z75Var2.a);
                                            sb.append(" msg_hash=");
                                            sb.append(z75Var2.b);
                                            sb.append(" transactions=");
                                            if (hvdVar == null) {
                                                valueOf = "none";
                                            } else {
                                                valueOf = Integer.valueOf(hvdVar.transactions.size());
                                            }
                                            sb.append(valueOf);
                                            sb.append(" errorCode=");
                                            if (jxbVar != null) {
                                                obj3 = Integer.valueOf(jxbVar.code);
                                            }
                                            sb.append(obj3);
                                            qe4.b(sb.toString());
                                            if (jxbVar == null && hvdVar != null) {
                                                t65 t65Var = z75Var2.d;
                                                c cVar = t65Var.a;
                                                TL_wallet.walletTransaction wallettransaction = t65Var.b;
                                                int i5 = cVar.a;
                                                c.q(hvdVar.transactions);
                                                Iterator<TL_wallet.walletTransaction> it = hvdVar.transactions.iterator();
                                                if (it.hasNext()) {
                                                    gg7.w1(i5).o4(hvdVar.users, false);
                                                    gg7.w1(i5).h4(hvdVar.chats, false);
                                                    cVar.c(wallettransaction, it.next());
                                                    cVar.O();
                                                    z75Var2.c();
                                                    return;
                                                }
                                            }
                                            if (z75Var2.f && z75Var2.g == i42) {
                                                z75Var2.b();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        otd otdVar = (otd) obj;
                                        jxb jxbVar2 = (jxb) obj2;
                                        String str = z75Var2.b;
                                        if (z75Var2.f && z75Var2.j == i42) {
                                            z75Var2.k = -1;
                                            if (otdVar != null && (nubVar = otdVar.response) != null) {
                                                try {
                                                    z = z75Var2.a(l8i.c(nubVar.data));
                                                } catch (Exception e) {
                                                    qe4.e("[gram-wallet-polling] chain: bad traces response for msg_hash=" + str, e);
                                                }
                                            } else {
                                                StringBuilder p = qp8.p("[gram-wallet-polling] chain: msg_hash=", str, " errorCode=");
                                                if (jxbVar2 != null) {
                                                    obj3 = Integer.valueOf(jxbVar2.code);
                                                }
                                                p.append(obj3);
                                                qe4.b(p.toString());
                                            }
                                            if (z) {
                                                z75Var2.c();
                                                return;
                                            }
                                            x75 x75Var = z75Var2.m;
                                            if (z75Var2.f) {
                                                pm.r(x75Var);
                                                pm.i3(x75Var, 10000L);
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

    public z75(int i, String str, String str2, t65 t65Var, t65 t65Var2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = t65Var;
        this.e = t65Var2;
    }

    public final boolean a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        String optString;
        boolean z;
        JSONObject jSONObject2;
        JSONObject optJSONObject2;
        boolean z2;
        String optString2;
        q75 q75Var;
        JSONArray optJSONArray = jSONObject.optJSONArray("traces");
        JSONObject jSONObject3 = null;
        if (optJSONArray == null) {
            optJSONObject = null;
        } else {
            optJSONObject = optJSONArray.optJSONObject(0);
        }
        String str = this.b;
        if (optJSONObject == null) {
            qe4.b("[gram-wallet-polling] chain: msg_hash=" + str + " not on chain yet");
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
            StringBuilder p = qp8.p("[gram-wallet-polling] chain: msg_hash=", str, " trace=");
            p.append(optJSONObject.optString("trace_id"));
            p.append(" state=");
            p.append(optString);
            dd8.q(", no transaction of the wallet yet", p);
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
        StringBuilder p2 = qp8.p("[gram-wallet-polling] chain: expected msg_hash=", str, ", trace=");
        p2.append(optJSONObject.optString("trace_id"));
        p2.append(" (external ");
        p2.append(optJSONObject.optString("external_hash"));
        p2.append(") state=");
        p2.append(optString);
        p2.append(" complete=");
        p2.append(z);
        qp8.A(", wallet tx id=", str2, " in_msg=", p2);
        if (optJSONObject7 == null) {
            optString2 = "none";
        } else {
            optString2 = optJSONObject7.optString("hash");
        }
        p2.append(optString2);
        p2.append(" success=");
        p2.append(z2);
        qe4.b(p2.toString());
        if (!z || TextUtils.isEmpty(optString3)) {
            return false;
        }
        t65 t65Var = this.e;
        c cVar = t65Var.a;
        TL_wallet.walletTransaction wallettransaction = t65Var.b;
        if (!wallettransaction.pending) {
            return true;
        }
        StringBuilder sb = new StringBuilder("send completed by the chain: msg_hash=");
        dd8.r(sb, wallettransaction.messageHash, ", id=", str2, ", success=");
        sb.append(z2);
        c.V(sb.toString());
        wallettransaction.id = str2;
        cVar.h(wallettransaction, z2, optString3);
        if (wallettransaction.nft != null && (q75Var = cVar.o) != null) {
            q75Var.i(wallettransaction);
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
        pm.i3(this.n, j);
    }

    public final void c() {
        this.f = false;
        this.g++;
        this.j++;
        pm.r(this.n);
        pm.r(this.l);
        pm.r(this.m);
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
