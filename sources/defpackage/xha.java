package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class xha implements ServiceConnection {
    public final byte a;
    public Object b;

    public xha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        vj2 vj2Var;
        lp5 lp5Var = null;
        vpd vpdVar = null;
        switch (this.a) {
            case 0:
                int i = kp5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof lp5)) {
                        lp5Var = (lp5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        lp5Var = obj;
                    }
                }
                vj2 vj2Var2 = new vj2(lp5Var, componentName, (byte) 18);
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = vj2Var2;
                    if (mj7.s1(glc.t0).U2() && (vj2Var = v11.b) != null) {
                        try {
                            ((jp5) ((lp5) vj2Var.b)).b();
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
                zed zedVar = (zed) this.b;
                zedVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                zedVar.a().post(new xed(this, iBinder));
                return;
            default:
                qwd.g("BillingClientTesting", "Billing Override Service connected.");
                fyd fydVar = (fyd) this.b;
                int i2 = hpd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof vpd) {
                        vpdVar = (vpd) queryLocalInterface2;
                    } else {
                        vpdVar = new wed(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                fydVar.E = vpdVar;
                fydVar.D = (byte) 2;
                int i3 = syd.a;
                xxe c = syd.c(26, vze.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                sgc sgcVar = fydVar.h;
                sgcVar.getClass();
                try {
                    sgcVar.K(c, (d1f) sgcVar.b);
                    return;
                } catch (Throwable th) {
                    qwd.i("BillingLogger", "Unable to log.", th);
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
                zed zedVar = (zed) this.b;
                zedVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                zedVar.a().post(new yed(this, (byte) 0));
                return;
            default:
                qwd.h("BillingClientTesting", "Billing Override Service disconnected.");
                fyd fydVar = (fyd) this.b;
                fydVar.E = null;
                fydVar.D = (byte) 0;
                return;
        }
    }

    public xha() {
        this.a = (byte) 0;
    }
}
