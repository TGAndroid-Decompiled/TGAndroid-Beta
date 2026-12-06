package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class yfa implements ServiceConnection {
    public final byte a;
    public Object b;

    public yfa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        fj2 fj2Var;
        kn5 kn5Var = null;
        fnd fndVar = null;
        switch (this.a) {
            case 0:
                int i = jn5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof kn5)) {
                        kn5Var = (kn5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        kn5Var = obj;
                    }
                }
                fj2 fj2Var2 = new fj2(kn5Var, componentName, (byte) 18);
                if (((o11) ((WeakReference) this.b).get()) != null) {
                    q11.b = fj2Var2;
                    if (qh7.s1(uic.t0).U2() && (fj2Var = q11.b) != null) {
                        try {
                            ((in5) ((kn5) fj2Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            if4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                kcd kcdVar = (kcd) this.b;
                kcdVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                kcdVar.a().post(new icd(this, iBinder));
                return;
            default:
                bud.g("BillingClientTesting", "Billing Override Service connected.");
                pvd pvdVar = (pvd) this.b;
                int i2 = rmd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof fnd) {
                        fndVar = (fnd) queryLocalInterface2;
                    } else {
                        fndVar = new hcd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                pvdVar.E = fndVar;
                pvdVar.D = (byte) 2;
                int i3 = cwd.a;
                hve c = cwd.c(26, fxe.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                bec becVar = pvdVar.h;
                becVar.getClass();
                try {
                    becVar.H(c, (nye) becVar.b);
                    return;
                } catch (Throwable th) {
                    bud.i("BillingLogger", "Unable to log.", th);
                    return;
                }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                if (((o11) ((WeakReference) this.b).get()) != null) {
                    q11.b = null;
                    return;
                }
                return;
            case 1:
                kcd kcdVar = (kcd) this.b;
                kcdVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                kcdVar.a().post(new jcd(this, (byte) 0));
                return;
            default:
                bud.h("BillingClientTesting", "Billing Override Service disconnected.");
                pvd pvdVar = (pvd) this.b;
                pvdVar.E = null;
                pvdVar.D = (byte) 0;
                return;
        }
    }

    public yfa() {
        this.a = (byte) 0;
    }
}
