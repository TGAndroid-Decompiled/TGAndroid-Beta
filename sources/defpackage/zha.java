package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class zha implements ServiceConnection {
    public final byte a;
    public Object b;

    public zha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        vj2 vj2Var;
        np5 np5Var = null;
        xpd xpdVar = null;
        switch (this.a) {
            case 0:
                int i = mp5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof np5)) {
                        np5Var = (np5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        np5Var = obj;
                    }
                }
                vj2 vj2Var2 = new vj2(np5Var, componentName, (byte) 18);
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = vj2Var2;
                    if (oj7.s1(ilc.t0).U2() && (vj2Var = v11.b) != null) {
                        try {
                            ((lp5) ((np5) vj2Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                bfd bfdVar = (bfd) this.b;
                bfdVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                bfdVar.a().post(new zed(this, iBinder));
                return;
            default:
                swd.g("BillingClientTesting", "Billing Override Service connected.");
                hyd hydVar = (hyd) this.b;
                int i2 = jpd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof xpd) {
                        xpdVar = (xpd) queryLocalInterface2;
                    } else {
                        xpdVar = new yed(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                hydVar.E = xpdVar;
                hydVar.D = (byte) 2;
                int i3 = uyd.a;
                zxe c = uyd.c(26, xze.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                ugc ugcVar = hydVar.h;
                ugcVar.getClass();
                try {
                    ugcVar.K(c, (f1f) ugcVar.b);
                    return;
                } catch (Throwable th) {
                    swd.i("BillingLogger", "Unable to log.", th);
                    return;
                }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = null;
                    return;
                }
                return;
            case 1:
                bfd bfdVar = (bfd) this.b;
                bfdVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                bfdVar.a().post(new afd(this, (byte) 0));
                return;
            default:
                swd.h("BillingClientTesting", "Billing Override Service disconnected.");
                hyd hydVar = (hyd) this.b;
                hydVar.E = null;
                hydVar.D = (byte) 0;
                return;
        }
    }

    public zha() {
        this.a = (byte) 0;
    }
}
