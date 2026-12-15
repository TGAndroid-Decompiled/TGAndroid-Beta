package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class wha implements ServiceConnection {
    public final byte a;
    public Object b;

    public wha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        vj2 vj2Var;
        kp5 kp5Var = null;
        tpd tpdVar = null;
        switch (this.a) {
            case 0:
                int i = jp5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof kp5)) {
                        kp5Var = (kp5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        kp5Var = obj;
                    }
                }
                vj2 vj2Var2 = new vj2(kp5Var, componentName, (byte) 18);
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = vj2Var2;
                    if (lj7.s1(dlc.t0).U2() && (vj2Var = v11.b) != null) {
                        try {
                            ((ip5) ((kp5) vj2Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            bg4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                xed xedVar = (xed) this.b;
                xedVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                xedVar.a().post(new ved(this, iBinder));
                return;
            default:
                owd.g("BillingClientTesting", "Billing Override Service connected.");
                dyd dydVar = (dyd) this.b;
                int i2 = fpd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof tpd) {
                        tpdVar = (tpd) queryLocalInterface2;
                    } else {
                        tpdVar = new ued(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                dydVar.E = tpdVar;
                dydVar.D = (byte) 2;
                int i3 = qyd.a;
                vxe c = qyd.c(26, tze.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qgc qgcVar = dydVar.h;
                qgcVar.getClass();
                try {
                    qgcVar.K(c, (b1f) qgcVar.b);
                    return;
                } catch (Throwable th) {
                    owd.i("BillingLogger", "Unable to log.", th);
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
                xed xedVar = (xed) this.b;
                xedVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                xedVar.a().post(new wed(this, (byte) 0));
                return;
            default:
                owd.h("BillingClientTesting", "Billing Override Service disconnected.");
                dyd dydVar = (dyd) this.b;
                dydVar.E = null;
                dydVar.D = (byte) 0;
                return;
        }
    }

    public wha() {
        this.a = (byte) 0;
    }
}
