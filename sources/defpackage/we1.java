package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import java.lang.reflect.Field;
import java.util.HashSet;
public final class we1 extends nga {
    public static final dk6 m = new dk6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final wld e;
    public final ve1 f;
    public final gqd g;
    public final xtf h;
    public rsd i;
    public ph9 j;
    public CastDevice k;
    public ykd l;

    public we1(Context context, String str, String str2, ve1 ve1Var, gqd gqdVar, xtf xtfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = ve1Var;
        this.g = gqdVar;
        this.h = xtfVar;
        mq5 f = f();
        hjd hjdVar = new hjd(this);
        dk6 dk6Var = jkd.a;
        wld wldVar = null;
        if (f != null) {
            try {
                wldVar = jkd.b(context).Z(ve1Var, f, hjdVar);
            } catch (RemoteException | om7 e) {
                jkd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", fld.class.getSimpleName());
            }
        }
        this.e = wldVar;
    }

    public static void g(we1 we1Var, int i) {
        xtf xtfVar = we1Var.h;
        if (xtfVar.q) {
            xtfVar.q = false;
            ph9 ph9Var = xtfVar.n;
            if (ph9Var != null) {
                pof pofVar = xtfVar.m;
                f5f.e("Must be called from the main thread.");
                if (pofVar != null) {
                    ph9Var.i.remove(pofVar);
                }
            }
            xtfVar.c.T(null);
            ao2 ao2Var = xtfVar.h;
            if (ao2Var != null) {
                ao2Var.K();
                ao2Var.f = null;
            }
            ao2 ao2Var2 = xtfVar.i;
            if (ao2Var2 != null) {
                ao2Var2.K();
                ao2Var2.f = null;
            }
            x27 x27Var = xtfVar.p;
            if (x27Var != null) {
                x27Var.n0(null, null);
                xtfVar.p.q0(new MediaMetadataCompat(new Bundle()));
                xtfVar.j(0, null);
            }
            x27 x27Var2 = xtfVar.p;
            if (x27Var2 != null) {
                x27Var2.l0(false);
                k27 k27Var = (k27) xtfVar.p.b;
                MediaSession mediaSession = k27Var.a;
                k27Var.e.kill();
                if (Build.VERSION.SDK_INT == 27) {
                    try {
                        Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                        declaredField.setAccessible(true);
                        Handler handler = (Handler) declaredField.get(mediaSession);
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                    } catch (Exception e) {
                        Log.w("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
                    }
                }
                mediaSession.setCallback(null);
                k27Var.b.a.set(null);
                mediaSession.release();
                xtfVar.p = null;
            }
            xtfVar.n = null;
            xtfVar.o = null;
            xtfVar.h();
            if (i == 0) {
                xtfVar.i();
            }
        }
        rsd rsdVar = we1Var.i;
        if (rsdVar != null) {
            esb b = fsb.b();
            b.a = cl5.e;
            b.d = (char) 8403;
            rsdVar.e(1, b.a());
            rsdVar.h();
            qd6 qd6Var = av4.R(rsdVar.g, rsdVar.l, "castDeviceControllerListenerKey").b;
            f5f.i(qd6Var, "Key must not be null");
            rsdVar.c(qd6Var, 8415);
            we1Var.i = null;
        }
        we1Var.k = null;
        ph9 ph9Var2 = we1Var.j;
        if (ph9Var2 != null) {
            ph9Var2.v(null);
            we1Var.j = null;
        }
    }

    public static void h(we1 we1Var, String str, Task task) {
        dk6 dk6Var = m;
        wld wldVar = we1Var.e;
        if (wldVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                wmf wmfVar = (wmf) task.getResult();
                Status status = wmfVar.a;
                if (status.b()) {
                    dk6Var.b("%s() -> success result", str);
                    ph9 ph9Var = new ph9(new qmd());
                    we1Var.j = ph9Var;
                    ph9Var.v(we1Var.i);
                    we1Var.j.p(new pof(we1Var, (byte) 0));
                    we1Var.j.u();
                    xtf xtfVar = we1Var.h;
                    ph9 ph9Var2 = we1Var.j;
                    f5f.e("Must be called from the main thread.");
                    xtfVar.a(ph9Var2, we1Var.k);
                    us usVar = wmfVar.b;
                    f5f.h(usVar);
                    String str2 = wmfVar.c;
                    String str3 = wmfVar.d;
                    f5f.h(str3);
                    boolean z = wmfVar.e;
                    lld lldVar = (lld) wldVar;
                    Parcel R = lldVar.R();
                    ztd.c(R, usVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    lldVar.V(R, 4);
                    return;
                }
                dk6Var.b("%s() -> failure result", str);
                int i = status.a;
                lld lldVar2 = (lld) wldVar;
                Parcel R2 = lldVar2.R();
                R2.writeInt(i);
                lldVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof ap) {
                int statusCode = ((ap) exception).getStatusCode();
                lld lldVar3 = (lld) wldVar;
                Parcel R3 = lldVar3.R();
                R3.writeInt(statusCode);
                lldVar3.V(R3, 5);
                return;
            }
            lld lldVar4 = (lld) wldVar;
            Parcel R4 = lldVar4.R();
            R4.writeInt(2476);
            lldVar4.V(R4, 5);
        } catch (RemoteException e) {
            dk6Var.a(e, "Unable to call %s on %s.", "methods", wld.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we1.i(android.os.Bundle):void");
    }
}
