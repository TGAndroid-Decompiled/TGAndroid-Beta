package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class wac implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public wac(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }

    @Override
    public final Object call() {
        vac vacVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                km7 km7Var = (km7) this.d;
                jm4 jm4Var = (jm4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                sm4 sm4Var = (sm4) this.g;
                synchronized (vac.class) {
                    WeakReference weakReference = vac.d;
                    if (weakReference != null) {
                        vacVar = (vac) weakReference.get();
                    } else {
                        vacVar = null;
                    }
                    if (vacVar == null) {
                        vac vacVar2 = new vac(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        vacVar2.b();
                        vac.d = new WeakReference(vacVar2);
                        vacVar = vacVar2;
                    }
                }
                return new xac(km7Var, vacVar, new cn9(jm4Var, firebaseMessaging, sm4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (smc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}
