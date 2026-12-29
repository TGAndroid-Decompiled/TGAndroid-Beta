package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;
public final class wia implements ServiceConnection {
    public final byte a;
    public Object b;

    public wia(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c57 c57Var;
        qp5 qp5Var = null;
        cgg cggVar = null;
        switch (this.a) {
            case 0:
                int i = pp5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof qp5)) {
                        qp5Var = (qp5) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.a = iBinder;
                        qp5Var = obj;
                    }
                }
                c57 c57Var2 = new c57(qp5Var, componentName, (byte) 20);
                if (((d21) ((WeakReference) this.b).get()) != null) {
                    f21.b = c57Var2;
                    if (mk7.w1(t9f.w0).W2() && (c57Var = f21.b) != null) {
                        try {
                            ((op5) ((qp5) c57Var.b)).b();
                            return;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            ug4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                l5g l5gVar = (l5g) this.b;
                l5gVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                l5gVar.a().post(new j5g(this, iBinder));
                return;
            default:
                xmg.g("BillingClientTesting", "Billing Override Service connected.");
                log logVar = (log) this.b;
                int i2 = ofg.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    if (queryLocalInterface2 instanceof cgg) {
                        cggVar = (cgg) queryLocalInterface2;
                    } else {
                        cggVar = new i5g(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                    }
                }
                logVar.E = cggVar;
                logVar.D = (byte) 2;
                int i3 = yog.a;
                aoh c = yog.c(26, yph.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                uk9 uk9Var = logVar.h;
                uk9Var.getClass();
                try {
                    uk9Var.w1(c, (grh) uk9Var.b);
                    return;
                } catch (Throwable th) {
                    xmg.i("BillingLogger", "Unable to log.", th);
                    return;
                }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                if (((d21) ((WeakReference) this.b).get()) != null) {
                    f21.b = null;
                    return;
                }
                return;
            case 1:
                l5g l5gVar = (l5g) this.b;
                l5gVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                l5gVar.a().post(new k5g(this, (byte) 0));
                return;
            default:
                xmg.h("BillingClientTesting", "Billing Override Service disconnected.");
                log logVar = (log) this.b;
                logVar.E = null;
                logVar.D = (byte) 0;
                return;
        }
    }

    public wia() {
        this.a = (byte) 0;
    }
}
