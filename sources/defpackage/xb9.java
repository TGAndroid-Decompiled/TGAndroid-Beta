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
public final class xb9 extends zx6 implements ServiceConnection {
    public static final int H = 0;
    public rb9 E;
    public boolean F;
    public y89 G;
    public final ComponentName r;
    public final tb9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public xb9(Context context, ComponentName componentName) {
        super(context, new tk3(componentName, (byte) 20));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final xx6 c(String str) {
        if (str != null) {
            ip4 ip4Var = (ip4) this.n;
            if (ip4Var != null) {
                List list = ip4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((cx6) list.get(i)).d().equals(str)) {
                        vb9 vb9Var = new vb9(this, str);
                        this.w.add(vb9Var);
                        if (this.F) {
                            vb9Var.b(this.E);
                        }
                        r();
                        return vb9Var;
                    }
                }
            }
            return null;
        }
        no5.i("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final yx6 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        no5.i("routeId cannot be null");
        return null;
    }

    @Override
    public final yx6 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            no5.i("routeGroupId cannot be null");
            return null;
        }
        no5.i("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(ex6 ex6Var) {
        Bundle bundle;
        if (this.F) {
            rb9 rb9Var = this.E;
            int i = rb9Var.d;
            rb9Var.d = i + 1;
            if (ex6Var != null) {
                bundle = ex6Var.a;
            } else {
                bundle = null;
            }
            rb9Var.b(10, i, 0, bundle, null);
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

    public final wb9 o(String str, String str2) {
        ip4 ip4Var = (ip4) this.n;
        if (ip4Var != null) {
            List list = ip4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((cx6) list.get(i)).d().equals(str)) {
                    wb9 wb9Var = new wb9(this, str, str2);
                    this.w.add(wb9Var);
                    if (this.F) {
                        wb9Var.b(this.E);
                    }
                    r();
                    return wb9Var;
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
                        rb9 rb9Var = new rb9(this, messenger);
                        int i = rb9Var.d;
                        rb9Var.d = i + 1;
                        rb9Var.h = i;
                        if (rb9Var.b(1, i, 4, null, null)) {
                            try {
                                rb9Var.a.getBinder().linkToDeath(rb9Var, 0);
                                this.E = rb9Var;
                                return;
                            } catch (RemoteException unused) {
                                rb9Var.binderDied();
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
                ((sb9) arrayList.get(i)).c();
            }
            rb9 rb9Var = this.E;
            rb9Var.b(2, 0, 0, null, null);
            rb9Var.b.b.clear();
            rb9Var.a.getBinder().unlinkToDeath(rb9Var, 0);
            rb9Var.r.s.post(new qb9(rb9Var, (byte) 0));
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
        if (this.x && (((ex6) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
