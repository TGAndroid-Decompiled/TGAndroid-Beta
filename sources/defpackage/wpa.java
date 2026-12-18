package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class wpa implements ServiceConnection {
    public final byte a;
    public Object b;

    public wpa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        o97 o97Var;
        fu5 fu5Var = null;
        f0e f0eVar = null;
        switch (this.a) {
            case 0:
                int i = eu5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof fu5)) {
                        fu5Var = (fu5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        fu5Var = obj;
                    }
                }
                o97 o97Var2 = new o97(fu5Var, componentName, false);
                if (((j21) ((WeakReference) this.b).get()) != null) {
                    l21.b = o97Var2;
                    if (ep7.s1(ztc.w0).U2() && (o97Var = l21.b) != null) {
                        try {
                            ((du5) ((fu5) o97Var.a)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                npd npdVar = (npd) this.b;
                npdVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                npdVar.a().post(new lpd(this, iBinder));
                return;
            default:
                z6e.g("BillingClientTesting", "Billing Override Service connected.");
                n8e n8eVar = (n8e) this.b;
                int i2 = rzd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof f0e) {
                        f0eVar = (f0e) queryLocalInterface2;
                    } else {
                        f0eVar = new kpd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                n8eVar.E = f0eVar;
                n8eVar.D = (byte) 2;
                int i3 = a9e.a;
                g8f c = a9e.c(26, eaf.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                iga igaVar = n8eVar.h;
                igaVar.getClass();
                try {
                    igaVar.Y(c, (mbf) igaVar.b);
                    return;
                } catch (Throwable th) {
                    z6e.i("BillingLogger", "Unable to log.", th);
                    return;
                }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                if (((j21) ((WeakReference) this.b).get()) != null) {
                    l21.b = null;
                    return;
                }
                return;
            case 1:
                npd npdVar = (npd) this.b;
                npdVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                npdVar.a().post(new mpd(this, (byte) 0));
                return;
            default:
                z6e.h("BillingClientTesting", "Billing Override Service disconnected.");
                n8e n8eVar = (n8e) this.b;
                n8eVar.E = null;
                n8eVar.D = (byte) 0;
                return;
        }
    }

    public wpa() {
        this.a = (byte) 0;
    }
}
