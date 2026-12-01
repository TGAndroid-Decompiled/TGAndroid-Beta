package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class yd9 extends fz6 implements ServiceConnection {
    public static final int H = 0;
    public sd9 E;
    public boolean F;
    public d38 G;
    public final ComponentName r;
    public final ud9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public yd9(Context context, ComponentName componentName) {
        super(context, new mi4(componentName, (byte) 17));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final dz6 c(String str) {
        if (str != null) {
            fq4 fq4Var = (fq4) this.n;
            if (fq4Var != null) {
                List list = fq4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((iy6) list.get(i)).d().equals(str)) {
                        wd9 wd9Var = new wd9(this, str);
                        this.w.add(wd9Var);
                        if (this.F) {
                            wd9Var.b(this.E);
                        }
                        r();
                        return wd9Var;
                    }
                }
            }
            return null;
        }
        ue6.j("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final ez6 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        ue6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final ez6 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            ue6.j("routeGroupId cannot be null");
            return null;
        }
        ue6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(ky6 ky6Var) {
        Bundle bundle;
        if (this.F) {
            sd9 sd9Var = this.E;
            int i = sd9Var.d;
            sd9Var.d = i + 1;
            if (ky6Var != null) {
                bundle = ky6Var.a;
            } else {
                bundle = null;
            }
            sd9Var.b(10, i, 0, bundle, null);
        }
        r();
    }

    public final void n() {
        int i;
        if (!this.y) {
            Intent intent = new Intent("android.media.MediaRouteProviderService");
            intent.setComponent(this.r);
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    i = 4097;
                } else {
                    i = 1;
                }
                this.y = this.a.bindService(intent, this, i);
            } catch (SecurityException unused) {
            }
        }
    }

    public final xd9 o(String str, String str2) {
        fq4 fq4Var = (fq4) this.n;
        if (fq4Var != null) {
            List list = fq4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((iy6) list.get(i)).d().equals(str)) {
                    xd9 xd9Var = new xd9(this, str, str2);
                    this.w.add(xd9Var);
                    if (this.F) {
                        xd9Var.b(this.E);
                    }
                    r();
                    return xd9Var;
                }
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Messenger messenger;
        if (this.y) {
            p();
            if (iBinder != null) {
                messenger = new Messenger(iBinder);
            } else {
                messenger = null;
            }
            if (messenger != null) {
                try {
                    if (messenger.getBinder() != null) {
                        sd9 sd9Var = new sd9(this, messenger);
                        int i = sd9Var.d;
                        sd9Var.d = i + 1;
                        sd9Var.h = i;
                        if (sd9Var.b(1, i, 4, null, null)) {
                            try {
                                sd9Var.a.getBinder().linkToDeath(sd9Var, 0);
                                this.E = sd9Var;
                                return;
                            } catch (RemoteException unused) {
                                sd9Var.binderDied();
                                return;
                            }
                        }
                        return;
                    }
                } catch (NullPointerException unused2) {
                }
            }
            Log.e("MediaRouteProviderProxy", this + ": Service returned invalid messenger binder");
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        p();
    }

    public final void p() {
        if (this.E != null) {
            g(null);
            this.F = false;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((td9) arrayList.get(i)).c();
            }
            sd9 sd9Var = this.E;
            sd9Var.b(2, 0, 0, null, null);
            sd9Var.b.b.clear();
            sd9Var.a.getBinder().unlinkToDeath(sd9Var, 0);
            sd9Var.r.s.post(new rd9(sd9Var, (byte) 0));
            this.E = null;
        }
    }

    public final void q() {
        if (this.y) {
            this.y = false;
            p();
            try {
                this.a.unbindService(this);
            } catch (IllegalArgumentException e) {
                Log.e("MediaRouteProviderProxy", this + ": unbindService failed", e);
            }
        }
    }

    public final void r() {
        if (this.x && (((ky6) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
