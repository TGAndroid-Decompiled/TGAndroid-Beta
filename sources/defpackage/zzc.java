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
public final class zzc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zzc(c cVar, boolean[] zArr, c8 c8Var, zzc zzcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = zArr;
        this.d = c8Var;
        this.e = zzcVar;
    }

    @Override
    public final void run() {
        b6d g;
        Object putIfAbsent;
        String str;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((m1d) this.c).H0((LinearLayout) this.d, (c) this.b, (v06) this.e);
                return;
            case 1:
                boolean[] zArr = (boolean[]) this.c;
                c8 c8Var = (c8) this.d;
                zzc zzcVar = (zzc) this.e;
                n73 n73Var = ((c) this.b).h;
                if (n73Var.f() != null && !zArr[0]) {
                    c8Var.setSubtext(n73Var.i());
                    zzcVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 2:
                ((WalletEngine2) this.c).lambda$signMessage$13((vmc) this.d, (String) this.b, (String) this.e);
                return;
            case 3:
                ((WalletEngine2) this.c).lambda$decryptTransactionComment$48((String) this.d, (byte[]) this.b, (vmc) this.e);
                return;
            case 4:
                ((WalletEngine2) this.c).lambda$prepareRotateKey$38((byte[]) this.d, (String) this.b, (zmc) this.e);
                return;
            case 5:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.c, (vmc) this.d, (TL_wallet.walletTransaction) this.b, (String) this.e);
                return;
            case 6:
                n6d n6dVar = (n6d) this.c;
                bp5 bp5Var = (bp5) this.b;
                m6d m6dVar = (m6d) this.e;
                ConcurrentHashMap concurrentHashMap = p6d.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.d)) {
                    g = p6d.c();
                } else {
                    String a = bp5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = p6d.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = p6d.g(p6d.b(bp5Var));
                    }
                }
                bm.f3(new l6d(n6dVar, g, m6dVar));
                return;
            case 7:
                n6d n6dVar2 = (n6d) this.c;
                TLObject tLObject = (TLObject) this.d;
                m6d m6dVar2 = (m6d) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    m6dVar2.e = document;
                    m6dVar2.f = tL_wallPaper;
                    n6dVar2.c(m6dVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = m6dVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(n6dVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(o40.j("rejected_", str2), System.currentTimeMillis()).apply();
                }
                n6dVar2.a(m6dVar2, null);
                return;
            default:
                s9d s9dVar = (s9d) this.c;
                ((ArrayDeque) s9dVar.a).addLast(new r9d((ff1) this.d, (r69) this.b, (RequestTimeDelegate) this.e));
                s9dVar.r();
                return;
        }
    }

    public zzc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
    }
}
