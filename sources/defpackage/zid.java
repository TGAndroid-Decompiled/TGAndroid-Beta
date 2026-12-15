package defpackage;

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
public final class zid implements ui9, shd, OnFailureListener, se6, u9, kja {
    public final byte a;
    public Object b;

    public zid(fze fzeVar) {
        this.a = (byte) 9;
        Charset charset = a4f.a;
        this.b = fzeVar;
        fzeVar.a = this;
    }

    @Override
    public final void C(dia diaVar, String str) {
        rxf rxfVar = new rxf(new mn8(7));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, rxfVar);
        gxf gxfVar = (gxf) mo2Var.e;
        n7f.h(gxfVar);
        gxfVar.a((af1) diaVar);
        gxf gxfVar2 = (gxf) mo2Var.e;
        n7f.h(gxfVar2);
        String str2 = gxfVar2.k;
        if (str2 == null) {
            gxfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            gxfVar2.b(4);
        }
    }

    @Override
    public final void D(dia diaVar, String str) {
        rxf rxfVar = new rxf(new mn8(4));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, rxfVar);
        gxf gxfVar = (gxf) mo2Var.e;
        n7f.h(gxfVar);
        gxfVar.a((af1) diaVar);
        gxf gxfVar2 = (gxf) mo2Var.e;
        n7f.h(gxfVar2);
        String str2 = gxfVar2.k;
        if (str2 == null) {
            gxfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            gxfVar2.b(4);
        }
    }

    @Override
    public final void a(mv2 mv2Var) {
        gjd gjdVar = (gjd) this.b;
        ReentrantLock reentrantLock = gjdVar.o;
        reentrantLock.lock();
        try {
            gjdVar.m = mv2Var;
            gjdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                sid sidVar = (sid) ((ihd) obj).k();
                Parcel c = sidVar.c();
                yhd.b(c, (hhd) this.b);
                try {
                    sidVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 2:
                qee qeeVar = new qee((TaskCompletionSource) obj2, (byte) 0);
                ksf ksfVar = (ksf) ((jnf) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(ksfVar.b);
                int i = iwd.a;
                obtain.writeStrongBinder(qeeVar);
                obtain.writeInt(1);
                ((d79) this.b).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    ksfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 7:
                ey5 ey5Var = new ey5((TaskCompletionSource) obj2, (byte) 0);
                ip ipVar = new ip(new ns2(-1, -1, 0, true), false);
                ipVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = lwd.a;
                obtain3.writeStrongBinder(ey5Var);
                lwd.b(obtain3, (t33) this.b);
                lwd.b(obtain3, ipVar);
                ((wp5) ((yp5) ((os5) obj).k())).a(obtain3, 6);
                return;
            default:
                w7f w7fVar = new w7f((TaskCompletionSource) obj2, (byte) 2);
                knd kndVar = (knd) ((ykf) obj).k();
                Parcel R = kndVar.R();
                ewd.d(R, w7fVar);
                R.writeStringArray((String[]) this.b);
                kndVar.W(R, 7);
                return;
        }
    }

    @Override
    public final void b(Object obj) {
        Location location;
        bq5 bq5Var = ((p65) obj).a;
        List list = ((LocationResult) this.b).a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        bq5Var.onLocationChanged(location);
    }

    @Override
    public final void c(int i) {
        gjd gjdVar = (gjd) this.b;
        ReentrantLock reentrantLock = gjdVar.o;
        reentrantLock.lock();
        try {
            if (gjdVar.n) {
                gjdVar.n = false;
                gjdVar.b.c(i);
                gjdVar.m = null;
                gjdVar.l = null;
            } else {
                gjdVar.n = true;
                gjdVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override
    public final void d(Bundle bundle) {
        gjd gjdVar = (gjd) this.b;
        ReentrantLock reentrantLock = gjdVar.o;
        reentrantLock.lock();
        try {
            gjdVar.m = mv2.f;
            gjdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Object e() {
        if (gud.b == null) {
            gud.b = new Exception();
        }
        synchronized (gud.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override
    public final void f(dia diaVar, int i) {
        boolean z;
        af1 af1Var = (af1) diaVar;
        mn8 mn8Var = new mn8(9);
        mn8Var.b = Integer.valueOf(i);
        mo2 mo2Var = (mo2) this.b;
        if (((mmd) mo2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        mn8Var.c = Boolean.valueOf(z);
        mo2.L(mo2Var, new rxf(mn8Var));
        mo2Var.N();
    }

    @Override
    public final void g(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = t9Var.a;
        if (intent == null) {
            extras = null;
        } else {
            extras = intent.getExtras();
        }
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            swd.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = swd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            swd.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            swd.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    public final void h(int i, Object obj, rcf rcfVar) {
        fze fzeVar = (fze) this.b;
        kte kteVar = (kte) obj;
        fzeVar.c(i, 2);
        int c = kteVar.c();
        if (c == -1) {
            c = rcfVar.zzb(kteVar);
            kteVar.b(c);
        }
        fzeVar.g(c);
        rcfVar.e(kteVar, fzeVar.a);
    }

    public final void i(int i, mye myeVar) {
        fze fzeVar = (fze) this.b;
        fzeVar.c(i, 2);
        fzeVar.g(myeVar.i());
        fzeVar.k(myeVar.b, myeVar.m(), myeVar.i());
    }

    @Override
    public final void j(dia diaVar) {
        boolean z;
        af1 af1Var = (af1) diaVar;
        mn8 mn8Var = new mn8(2);
        mo2 mo2Var = (mo2) this.b;
        if (((mmd) mo2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        mn8Var.c = Boolean.valueOf(z);
        mo2.L(mo2Var, new rxf(mn8Var));
        gxf gxfVar = (gxf) mo2Var.e;
        n7f.h(gxfVar);
        gxfVar.a(af1Var);
        af1Var.l = (ejd) mo2Var.f;
    }

    public final void k(int i, Object obj, rcf rcfVar) {
        fze fzeVar = (fze) this.b;
        fzeVar.c(i, 3);
        rcfVar.e((kte) obj, fzeVar.a);
        fzeVar.c(i, 4);
    }

    @Override
    public final void l(dia diaVar, int i) {
        mn8 mn8Var = new mn8(6);
        mn8Var.b = Integer.valueOf(i);
        rxf rxfVar = new rxf(mn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, rxfVar);
        gxf gxfVar = (gxf) mo2Var.e;
        n7f.h(gxfVar);
        gxfVar.a((af1) diaVar);
    }

    @Override
    public final void onFailure(Exception exc) {
        utd utdVar = (utd) this.b;
        utdVar.getClass();
        el6 el6Var = utd.i;
        Log.w(el6Var.a, el6Var.d("Fail to store SessionState", new Object[0]), exc);
        utdVar.b(100);
    }

    @Override
    public final void r(dia diaVar) {
        af1 af1Var = (af1) diaVar;
    }

    @Override
    public final void u(dia diaVar, boolean z) {
        rxf rxfVar = new rxf(new mn8(4));
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, rxfVar);
        gxf gxfVar = (gxf) mo2Var.e;
        n7f.h(gxfVar);
        gxfVar.a((af1) diaVar);
    }

    @Override
    public final void w(dia diaVar, int i) {
        af1 af1Var = (af1) diaVar;
        mn8 mn8Var = new mn8(8);
        mn8Var.b = Integer.valueOf(i);
        rxf rxfVar = new rxf(mn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, rxfVar);
        mo2Var.N();
    }

    @Override
    public final void y(dia diaVar, int i) {
        af1 af1Var = (af1) diaVar;
        mn8 mn8Var = new mn8(5);
        mn8Var.b = Integer.valueOf(i);
        rxf rxfVar = new rxf(mn8Var);
        mo2 mo2Var = (mo2) this.b;
        mo2.L(mo2Var, rxfVar);
        mo2Var.N();
    }

    public zid(f65 f65Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zid(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zid() {
        this.a = (byte) 10;
    }
}
