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
public final class we1 extends zja {
    public static final ql6 m = new ql6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final krd e;
    public final ve1 f;
    public final vvd g;
    public final mzf h;
    public fyd i;
    public sk9 j;
    public CastDevice k;
    public rdd l;

    public we1(Context context, String str, String str2, ve1 ve1Var, vvd vvdVar, mzf mzfVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = ve1Var;
        this.g = vvdVar;
        this.h = mzfVar;
        xr5 f = f();
        wod wodVar = new wod(this);
        ql6 ql6Var = ypd.a;
        krd krdVar = null;
        if (f != null) {
            try {
                krdVar = ypd.b(context).Z(ve1Var, f, wodVar);
            } catch (RemoteException | to7 e) {
                ypd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", tqd.class.getSimpleName());
            }
        }
        this.e = krdVar;
    }

    public static void g(we1 we1Var, int i) {
        mzf mzfVar = we1Var.h;
        if (mzfVar.q) {
            mzfVar.q = false;
            sk9 sk9Var = mzfVar.n;
            if (sk9Var != null) {
                euf eufVar = mzfVar.m;
                saf.e("Must be called from the main thread.");
                if (eufVar != null) {
                    sk9Var.i.remove(eufVar);
                }
            }
            mzfVar.c.T(null);
            ko2 ko2Var = mzfVar.h;
            if (ko2Var != null) {
                ko2Var.I();
                ko2Var.f = null;
            }
            ko2 ko2Var2 = mzfVar.i;
            if (ko2Var2 != null) {
                ko2Var2.I();
                ko2Var2.f = null;
            }
            b57 b57Var = mzfVar.p;
            if (b57Var != null) {
                b57Var.p0(null, null);
                mzfVar.p.r0(new MediaMetadataCompat(new Bundle()));
                mzfVar.j(0, null);
            }
            b57 b57Var2 = mzfVar.p;
            if (b57Var2 != null) {
                b57Var2.n0(false);
                o47 o47Var = (o47) mzfVar.p.b;
                MediaSession mediaSession = o47Var.a;
                o47Var.e.kill();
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
                o47Var.b.a.set(null);
                mediaSession.release();
                mzfVar.p = null;
            }
            mzfVar.n = null;
            mzfVar.o = null;
            mzfVar.h();
            if (i == 0) {
                mzfVar.i();
            }
        }
        fyd fydVar = we1Var.i;
        if (fydVar != null) {
            kwb b = lwb.b();
            b.a = nm5.e;
            b.d = (char) 8403;
            fydVar.e(1, b.a());
            fydVar.h();
            df6 df6Var = zd3.B0(fydVar.g, fydVar.l, "castDeviceControllerListenerKey").b;
            saf.i(df6Var, "Key must not be null");
            fydVar.c(df6Var, 8415);
            we1Var.i = null;
        }
        we1Var.k = null;
        sk9 sk9Var2 = we1Var.j;
        if (sk9Var2 != null) {
            sk9Var2.v(null);
            we1Var.j = null;
        }
    }

    public static void h(we1 we1Var, String str, Task task) {
        ql6 ql6Var = m;
        krd krdVar = we1Var.e;
        if (krdVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                lsf lsfVar = (lsf) task.getResult();
                Status status = lsfVar.a;
                if (status.b()) {
                    ql6Var.b("%s() -> success result", str);
                    sk9 sk9Var = new sk9(new esd());
                    we1Var.j = sk9Var;
                    sk9Var.v(we1Var.i);
                    we1Var.j.p(new euf(we1Var, (byte) 0));
                    we1Var.j.u();
                    mzf mzfVar = we1Var.h;
                    sk9 sk9Var2 = we1Var.j;
                    saf.e("Must be called from the main thread.");
                    mzfVar.a(sk9Var2, we1Var.k);
                    vs vsVar = lsfVar.b;
                    saf.h(vsVar);
                    String str2 = lsfVar.c;
                    String str3 = lsfVar.d;
                    saf.h(str3);
                    boolean z = lsfVar.e;
                    zqd zqdVar = (zqd) krdVar;
                    Parcel R = zqdVar.R();
                    ozd.c(R, vsVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    zqdVar.V(R, 4);
                    return;
                }
                ql6Var.b("%s() -> failure result", str);
                int i = status.a;
                zqd zqdVar2 = (zqd) krdVar;
                Parcel R2 = zqdVar2.R();
                R2.writeInt(i);
                zqdVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof bp) {
                int statusCode = ((bp) exception).getStatusCode();
                zqd zqdVar3 = (zqd) krdVar;
                Parcel R3 = zqdVar3.R();
                R3.writeInt(statusCode);
                zqdVar3.V(R3, 5);
                return;
            }
            zqd zqdVar4 = (zqd) krdVar;
            Parcel R4 = zqdVar4.R();
            R4.writeInt(2476);
            zqdVar4.V(R4, 5);
        } catch (RemoteException e) {
            ql6Var.a(e, "Unable to call %s on %s.", "methods", krd.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we1.i(android.os.Bundle):void");
    }
}
