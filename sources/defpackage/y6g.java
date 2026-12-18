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
public final class y6g extends oa5 {
    public static final jq6 X = new jq6("CastClientImpl", null);
    public static final Object Y = new Object();
    public static final Object Z = new Object();
    public ws F;
    public final CastDevice G;
    public final u7g H;
    public final HashMap I;
    public final Bundle J;
    public h6g K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public double P;
    public h0e Q;
    public int R;
    public int S;
    public String T;
    public String U;
    public Bundle V;
    public final HashMap W;

    public y6g(Context context, Looper looper, wk4 wk4Var, CastDevice castDevice, u7g u7gVar, Bundle bundle, wa5 wa5Var, xa5 xa5Var) {
        super(10, wk4Var, wa5Var, xa5Var, context, looper);
        this.G = castDevice;
        this.H = u7gVar;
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
        gi0 gi0Var;
        synchronized (this.W) {
            gi0Var = (gi0) this.W.remove(Long.valueOf(j));
        }
        if (gi0Var != null) {
            gi0Var.a(new Status(i, null, null, null));
        }
    }

    public final void D(int i) {
        synchronized (Z) {
        }
    }

    public final void E() {
        CastDevice castDevice = this.G;
        mif.i(castDevice, "device should not be null");
        if (!castDevice.c(2048) && castDevice.c(4) && !castDevice.c(1)) {
            "Chromecast Audio".equals(castDevice.e);
        }
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastDeviceController");
        if (queryLocalInterface instanceof exd) {
            return (exd) queryLocalInterface;
        }
        return new exd(iBinder);
    }

    @Override
    public final void c() {
        Object[] objArr = {this.K, Boolean.valueOf(q())};
        jq6 jq6Var = X;
        jq6Var.b("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        h6g h6gVar = this.K;
        y6g y6gVar = null;
        this.K = null;
        if (h6gVar != null) {
            y6g y6gVar2 = (y6g) h6gVar.c.getAndSet(null);
            if (y6gVar2 != null) {
                y6gVar2.R = -1;
                y6gVar2.S = -1;
                y6gVar2.F = null;
                y6gVar2.L = null;
                y6gVar2.P = 0.0d;
                y6gVar2.E();
                y6gVar2.M = false;
                y6gVar2.Q = null;
                y6gVar = y6gVar2;
            }
            if (y6gVar != null) {
                B();
                try {
                    try {
                        ((exd) k()).Z();
                    } finally {
                        super.c();
                    }
                } catch (RemoteException | IllegalStateException e) {
                    jq6Var.a(e, "Error while disconnecting the controller interface", new Object[0]);
                }
                return;
            }
        }
        jq6Var.b("already disposed, so short-circuiting", new Object[0]);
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
        h6g h6gVar = new h6g(this);
        this.K = h6gVar;
        bundle.putParcelable("listener", new BinderWrapper(h6gVar));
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
    public final void s(sw2 sw2Var) {
        super.s(sw2Var);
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
