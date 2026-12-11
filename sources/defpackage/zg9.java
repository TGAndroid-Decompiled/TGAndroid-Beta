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
public final class zg9 extends i17 implements ServiceConnection {
    public static final int H = 0;
    public tg9 E;
    public boolean F;
    public e68 G;
    public final ComponentName r;
    public final vg9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public zg9(Context context, ComponentName componentName) {
        super(context, new fj4(componentName, (byte) 19));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final g17 c(String str) {
        if (str != null) {
            nr4 nr4Var = (nr4) this.n;
            if (nr4Var != null) {
                List list = nr4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((l07) list.get(i)).d().equals(str)) {
                        xg9 xg9Var = new xg9(this, str);
                        this.w.add(xg9Var);
                        if (this.F) {
                            xg9Var.b(this.E);
                        }
                        r();
                        return xg9Var;
                    }
                }
            }
            return null;
        }
        ih6.i("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final h17 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        ih6.i("routeId cannot be null");
        return null;
    }

    @Override
    public final h17 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            ih6.i("routeGroupId cannot be null");
            return null;
        }
        ih6.i("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(n07 n07Var) {
        Bundle bundle;
        if (this.F) {
            tg9 tg9Var = this.E;
            int i = tg9Var.d;
            tg9Var.d = i + 1;
            if (n07Var != null) {
                bundle = n07Var.a;
            } else {
                bundle = null;
            }
            tg9Var.b(10, i, 0, bundle, null);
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

    public final yg9 o(String str, String str2) {
        nr4 nr4Var = (nr4) this.n;
        if (nr4Var != null) {
            List list = nr4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((l07) list.get(i)).d().equals(str)) {
                    yg9 yg9Var = new yg9(this, str, str2);
                    this.w.add(yg9Var);
                    if (this.F) {
                        yg9Var.b(this.E);
                    }
                    r();
                    return yg9Var;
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
                        tg9 tg9Var = new tg9(this, messenger);
                        int i = tg9Var.d;
                        tg9Var.d = i + 1;
                        tg9Var.h = i;
                        if (tg9Var.b(1, i, 4, null, null)) {
                            try {
                                tg9Var.a.getBinder().linkToDeath(tg9Var, 0);
                                this.E = tg9Var;
                                return;
                            } catch (RemoteException unused) {
                                tg9Var.binderDied();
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
                ((ug9) arrayList.get(i)).c();
            }
            tg9 tg9Var = this.E;
            tg9Var.b(2, 0, 0, null, null);
            tg9Var.b.b.clear();
            tg9Var.a.getBinder().unlinkToDeath(tg9Var, 0);
            tg9Var.r.s.post(new sg9(tg9Var, (byte) 0));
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
        if (this.x && (((n07) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
