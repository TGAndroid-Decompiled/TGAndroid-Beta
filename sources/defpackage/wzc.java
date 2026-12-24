package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_phone_checkGroupCall;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class wzc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public wzc(u9d u9dVar, TLObject tLObject, t9d t9dVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 8;
        this.b = u9dVar;
        this.d = tLObject;
        this.e = t9dVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        i9d g;
        Object putIfAbsent;
        String str;
        TLRPC.TL_wallPaper tL_wallPaper;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.c, (TLObject) this.d, (TLMethod_phone_checkGroupCall) this.e);
                return;
            case 1:
                ((s4d) this.b).H0((LinearLayout) this.c, (c) this.d, (g16) this.e);
                return;
            case 2:
                boolean[] zArr = (boolean[]) this.c;
                c8 c8Var = (c8) this.d;
                wzc wzcVar = (wzc) this.e;
                i73 i73Var = ((c) this.b).h;
                if (i73Var.f() != null && !zArr[0]) {
                    c8Var.setSubtext(i73Var.i());
                    wzcVar.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 3:
                ((WalletEngine2) this.b).lambda$signMessage$13((vpc) this.c, (String) this.d, (String) this.e);
                return;
            case 4:
                ((WalletEngine2) this.b).lambda$decryptTransactionComment$48((String) this.c, (byte[]) this.d, (vpc) this.e);
                return;
            case 5:
                ((WalletEngine2) this.b).lambda$prepareRotateKey$38((byte[]) this.c, (String) this.d, (zpc) this.e);
                return;
            case 6:
                WalletEngine2.lambda$emulateSend$18((AtomicBoolean) this.b, (vpc) this.c, (TL_wallet.walletTransaction) this.d, (String) this.e);
                return;
            case 7:
                u9d u9dVar = (u9d) this.b;
                mp5 mp5Var = (mp5) this.d;
                t9d t9dVar = (t9d) this.e;
                ConcurrentHashMap concurrentHashMap = w9d.a;
                if ("fqv01SQemVIBAAAApND8LDRUhRU".equals((String) this.c)) {
                    g = w9d.c();
                } else {
                    String a = mp5Var.a();
                    ConcurrentHashMap concurrentHashMap2 = w9d.a;
                    Object obj = concurrentHashMap2.get(a);
                    if (obj == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a, (obj = new Object()))) != null) {
                        obj = putIfAbsent;
                    }
                    synchronized (obj) {
                        g = w9d.g(w9d.b(mp5Var));
                    }
                }
                bm.g3(new s9d(u9dVar, g, t9dVar));
                return;
            case 8:
                u9d u9dVar2 = (u9d) this.b;
                TLObject tLObject = (TLObject) this.d;
                t9d t9dVar2 = (t9d) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if ((tLObject instanceof TLRPC.TL_wallPaper) && (document = (tL_wallPaper = (TLRPC.TL_wallPaper) tLObject).document) != null) {
                    t9dVar2.e = document;
                    t9dVar2.f = tL_wallPaper;
                    u9dVar2.c(t9dVar2);
                    return;
                }
                if (tL_error != null) {
                    String str2 = t9dVar2.b;
                    boolean isTestBackend = ConnectionsManager.getInstance(u9dVar2.a).isTestBackend();
                    Context context = a.b;
                    if (isTestBackend) {
                        str = "wallpaper_patterns_test";
                    } else {
                        str = "wallpaper_patterns";
                    }
                    context.getSharedPreferences(str, 0).edit().putLong(o40.j("rejected_", str2), System.currentTimeMillis()).apply();
                }
                u9dVar2.a(t9dVar2, null);
                return;
            default:
                xcd xcdVar = (xcd) this.b;
                ((ArrayDeque) xcdVar.a).addLast(new wcd((uv2) this.c, (l89) this.d, (RequestTimeDelegate) this.e));
                xcdVar.r();
                return;
        }
    }

    public wzc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
