package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class xzc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xzc(c cVar, boolean[] zArr, c8 c8Var, xzc xzcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = zArr;
        this.d = c8Var;
        this.e = xzcVar;
    }

    @Override
    public final void run() {
        z5d g;
        Object putIfAbsent;
        String str;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((k1d) this.c).H0((LinearLayout) this.d, (c) this.b, (t06) this.e);
                return;
            case 1:
                boolean[] zArr = (boolean[]) this.c;
                c8 c8Var = (c8) this.d;
                xzc xzcVar = (xzc) this.e;
                n73 n73Var = ((c) this.b).h;
                if (n73Var.f() != null && !zArr[0]) {
                    c8Var.setSubtext(n73Var.i());
                    xzcVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 2:
                ((WalletEngine2) this.c).lambda$signMessage$13((smc) this.d, (String) this.b, (String) this.e);
                return;
            case 3:
                ((WalletEngine2) this.c).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.b, (smc) this.e);
                return;
            case 4:
                ((WalletEngine2) this.c).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.b, (wmc) this.e);
                return;
            case 5:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.c, (smc) this.d, (TL_wallet.walletTransaction) this.b, (String) this.e);
                return;
            case 6:
                l6d l6dVar = (l6d) this.c;
                zo5 zo5Var = (zo5) this.b;
                k6d k6dVar = (k6d) this.e;
                ConcurrentHashMap concurrentHashMap = n6d.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.d)) {
                    g = n6d.c();
                } else {
                    String a = zo5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = n6d.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = n6d.g(n6d.b(zo5Var));
                    }
                }
                bm.f3(new j6d(l6dVar, g, k6dVar));
                return;
            case 7:
                l6d l6dVar2 = (l6d) this.c;
                TLObject tLObject = (TLObject) this.d;
                k6d k6dVar2 = (k6d) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    k6dVar2.e = document;
                    k6dVar2.f = tL_wallPaper;
                    l6dVar2.c(k6dVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = k6dVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(l6dVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(o40.j("rejected_", str2), System.currentTimeMillis()).apply();
                }
                l6dVar2.a(k6dVar2, null);
                return;
            default:
                q9d q9dVar = (q9d) this.c;
                ((ArrayDeque) q9dVar.a).addLast(new p9d((ff1) this.d, (p69) this.b, (RequestTimeDelegate) this.e));
                q9dVar.r();
                return;
        }
    }

    public xzc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
    }
}
