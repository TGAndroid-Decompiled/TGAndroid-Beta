package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
public final class yii extends p75 {
    public static final el6 X = new el6("CastClientImpl", null);
    public static final Object Y = new Object();
    public static final Object Z = new Object();
    public ht F;
    public final CastDevice G;
    public final uji H;
    public final HashMap I;
    public final Bundle J;
    public hii K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public double P;
    public kcg Q;
    public int R;
    public int S;
    public String T;
    public String U;
    public Bundle V;
    public final HashMap W;

    public yii(Context context, Looper looper, ai4 ai4Var, CastDevice castDevice, uji ujiVar, Bundle bundle, w75 w75Var, x75 x75Var) {
        super(10, ai4Var, w75Var, x75Var, context, looper);
        this.G = castDevice;
        this.H = ujiVar;
        this.J = bundle;
        this.I = new HashMap();
        new AtomicLong(0L);
        this.W = new HashMap();
        this.R = -1;
        this.S = -1;
        this.F = null;
        this.L = null;
        this.P = 0.0d;
        E();
        this.M = false;
        this.Q = null;
        E();
    }

    public final void B() {
        X.b("removing all MessageReceivedCallbacks", new Object[0]);
        synchronized (this.I) {
            this.I.clear();
        }
    }

    public final void C(int i, long j) {
        ki0 ki0Var;
        synchronized (this.W) {
            ki0Var = (ki0) this.W.remove(Long.valueOf(j));
        }
        if (ki0Var != null) {
            ki0Var.a(new Status(i, null, null, null));
        }
    }

    public final void D(int i) {
        synchronized (Z) {
        }
    }

    public final void E() {
        CastDevice castDevice = this.G;
        dvh.i(castDevice, "device should not be null");
        if (!castDevice.d(2048) && castDevice.d(4) && !castDevice.d(1)) {
            "Chromecast Audio".equals(castDevice.e);
        }
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastDeviceController");
        if (queryLocalInterface instanceof g9g) {
            return (g9g) queryLocalInterface;
        }
        return new g9g(iBinder);
    }

    @Override
    public final void c() {
        Object[] objArr = {this.K, Boolean.valueOf(q())};
        el6 el6Var = X;
        el6Var.b("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        hii hiiVar = this.K;
        yii yiiVar = null;
        this.K = null;
        if (hiiVar != null) {
            yii yiiVar2 = (yii) hiiVar.c.getAndSet(null);
            if (yiiVar2 != null) {
                yiiVar2.R = -1;
                yiiVar2.S = -1;
                yiiVar2.F = null;
                yiiVar2.L = null;
                yiiVar2.P = 0.0d;
                yiiVar2.E();
                yiiVar2.M = false;
                yiiVar2.Q = null;
                yiiVar = yiiVar2;
            }
            if (yiiVar != null) {
                B();
                try {
                    try {
                        ((g9g) k()).Z();
                    } finally {
                        super.c();
                    }
                } catch (RemoteException | IllegalStateException e) {
                    el6Var.a(e, "Error while disconnecting the controller interface", new Object[0]);
                }
                return;
            }
        }
        el6Var.b("already disposed, so short-circuiting", new Object[0]);
    }

    @Override
    public final Bundle g() {
        Bundle bundle = this.V;
        if (bundle == null) {
            return null;
        }
        this.V = null;
        return bundle;
    }

    @Override
    public final Bundle h() {
        Bundle bundle = new Bundle();
        X.b("getRemoteService(): mLastApplicationId=%s, mLastSessionId=%s", this.T, this.U);
        CastDevice castDevice = this.G;
        castDevice.getClass();
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", castDevice);
        bundle.putLong("com.google.android.gms.cast.EXTRA_CAST_FLAGS", 0L);
        Bundle bundle2 = this.J;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        hii hiiVar = new hii(this);
        this.K = hiiVar;
        bundle.putParcelable("listener", new BinderWrapper(hiiVar));
        String str = this.T;
        if (str != null) {
            bundle.putString("last_application_id", str);
            String str2 = this.U;
            if (str2 != null) {
                bundle.putString("last_session_id", str2);
            }
        }
        return bundle;
    }

    @Override
    public final int i() {
        return 12800000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastDeviceController";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override
    public final void s(vu2 vu2Var) {
        super.s(vu2Var);
        B();
    }

    @Override
    public final void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        X.b("in onPostInitHandler; statusCode=%d", Integer.valueOf(i));
        if (i == 0 || i == 2300) {
            this.N = true;
            this.O = true;
        }
        if (i == 2300) {
            Bundle bundle2 = new Bundle();
            this.V = bundle2;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_APP_NO_LONGER_RUNNING", true);
            i = 0;
        }
        super.u(i, iBinder, bundle, i2);
    }
}
