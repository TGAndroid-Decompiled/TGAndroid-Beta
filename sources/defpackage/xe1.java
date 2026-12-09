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
public final class xe1 extends vga {
    public static final ek6 m = new ek6("CastSession", null);
    public final Context c;
    public final HashSet d;
    public final dmd e;
    public final we1 f;
    public final nqd g;
    public final fuf h;
    public xsd i;
    public yh9 j;
    public CastDevice k;
    public awd l;

    public xe1(Context context, String str, String str2, we1 we1Var, nqd nqdVar, fuf fufVar) {
        super(context, str, str2);
        this.d = new HashSet();
        this.c = context.getApplicationContext();
        this.f = we1Var;
        this.g = nqdVar;
        this.h = fufVar;
        nq5 f = f();
        pjd pjdVar = new pjd(this);
        ek6 ek6Var = rkd.a;
        dmd dmdVar = null;
        if (f != null) {
            try {
                dmdVar = rkd.b(context).Z(we1Var, f, pjdVar);
            } catch (RemoteException | bn7 e) {
                rkd.a.a(e, "Unable to call %s on %s.", "newCastSessionImpl", mld.class.getSimpleName());
            }
        }
        this.e = dmdVar;
    }

    public static void g(xe1 xe1Var, int i) {
        fuf fufVar = xe1Var.h;
        if (fufVar.q) {
            fufVar.q = false;
            yh9 yh9Var = fufVar.n;
            if (yh9Var != null) {
                xof xofVar = fufVar.m;
                o5f.e("Must be called from the main thread.");
                if (xofVar != null) {
                    yh9Var.i.remove(xofVar);
                }
            }
            fufVar.c.T(null);
            ao2 ao2Var = fufVar.h;
            if (ao2Var != null) {
                ao2Var.K();
                ao2Var.f = null;
            }
            ao2 ao2Var2 = fufVar.i;
            if (ao2Var2 != null) {
                ao2Var2.K();
                ao2Var2.f = null;
            }
            j37 j37Var = fufVar.p;
            if (j37Var != null) {
                j37Var.q0(null, null);
                fufVar.p.s0(new MediaMetadataCompat(new Bundle()));
                fufVar.j(0, null);
            }
            j37 j37Var2 = fufVar.p;
            if (j37Var2 != null) {
                j37Var2.o0(false);
                w27 w27Var = (w27) fufVar.p.b;
                MediaSession mediaSession = w27Var.a;
                w27Var.e.kill();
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
                w27Var.b.a.set(null);
                mediaSession.release();
                fufVar.p = null;
            }
            fufVar.n = null;
            fufVar.o = null;
            fufVar.h();
            if (i == 0) {
                fufVar.i();
            }
        }
        xsd xsdVar = xe1Var.i;
        if (xsdVar != null) {
            isb b = jsb.b();
            b.a = dl5.e;
            b.d = (char) 8403;
            xsdVar.e(1, b.a());
            xsdVar.h();
            rd6 rd6Var = cv4.Z(xsdVar.g, xsdVar.l, "castDeviceControllerListenerKey").b;
            o5f.i(rd6Var, "Key must not be null");
            xsdVar.c(rd6Var, 8415);
            xe1Var.i = null;
        }
        xe1Var.k = null;
        yh9 yh9Var2 = xe1Var.j;
        if (yh9Var2 != null) {
            yh9Var2.v(null);
            xe1Var.j = null;
        }
    }

    public static void h(xe1 xe1Var, String str, Task task) {
        ek6 ek6Var = m;
        dmd dmdVar = xe1Var.e;
        if (dmdVar == null) {
            return;
        }
        try {
            if (task.isSuccessful()) {
                enf enfVar = (enf) task.getResult();
                Status status = enfVar.a;
                if (status.b()) {
                    ek6Var.b("%s() -> success result", str);
                    yh9 yh9Var = new yh9(new xmd());
                    xe1Var.j = yh9Var;
                    yh9Var.v(xe1Var.i);
                    xe1Var.j.p(new xof(xe1Var, (byte) 0));
                    xe1Var.j.u();
                    fuf fufVar = xe1Var.h;
                    yh9 yh9Var2 = xe1Var.j;
                    o5f.e("Must be called from the main thread.");
                    fufVar.a(yh9Var2, xe1Var.k);
                    us usVar = enfVar.b;
                    o5f.h(usVar);
                    String str2 = enfVar.c;
                    String str3 = enfVar.d;
                    o5f.h(str3);
                    boolean z = enfVar.e;
                    sld sldVar = (sld) dmdVar;
                    Parcel R = sldVar.R();
                    fud.c(R, usVar);
                    R.writeString(str2);
                    R.writeString(str3);
                    R.writeInt(z ? 1 : 0);
                    sldVar.V(R, 4);
                    return;
                }
                ek6Var.b("%s() -> failure result", str);
                int i = status.a;
                sld sldVar2 = (sld) dmdVar;
                Parcel R2 = sldVar2.R();
                R2.writeInt(i);
                sldVar2.V(R2, 5);
                return;
            }
            Exception exception = task.getException();
            if (exception instanceof ap) {
                int statusCode = ((ap) exception).getStatusCode();
                sld sldVar3 = (sld) dmdVar;
                Parcel R3 = sldVar3.R();
                R3.writeInt(statusCode);
                sldVar3.V(R3, 5);
                return;
            }
            sld sldVar4 = (sld) dmdVar;
            Parcel R4 = sldVar4.R();
            R4.writeInt(2476);
            sldVar4.V(R4, 5);
        } catch (RemoteException e) {
            ek6Var.a(e, "Unable to call %s on %s.", "methods", dmd.class.getSimpleName());
        }
    }

    public final void i(android.os.Bundle r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe1.i(android.os.Bundle):void");
    }
}
