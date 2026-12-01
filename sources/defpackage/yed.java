package defpackage;

import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class yed implements le9, OnFailureListener, db6, r9, zea {
    public final byte a;
    public Object b;

    public yed(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                return;
            default:
                this.b = new HashMap();
                return;
        }
    }

    @Override
    public final void C(sda sdaVar) {
        ae1 ae1Var = (ae1) sdaVar;
    }

    @Override
    public final void E(sda sdaVar, boolean z) {
        esf esfVar = new esf(new dj8(4));
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, esfVar);
        trf trfVar = (trf) dn2Var.e;
        w1f.h(trfVar);
        trfVar.a((ae1) sdaVar);
    }

    @Override
    public final void F(sda sdaVar, int i) {
        ae1 ae1Var = (ae1) sdaVar;
        dj8 dj8Var = new dj8(8);
        dj8Var.b = Integer.valueOf(i);
        esf esfVar = new esf(dj8Var);
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, esfVar);
        dn2Var.N();
    }

    @Override
    public final void L(sda sdaVar, int i) {
        ae1 ae1Var = (ae1) sdaVar;
        dj8 dj8Var = new dj8(5);
        dj8Var.b = Integer.valueOf(i);
        esf esfVar = new esf(dj8Var);
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, esfVar);
        dn2Var.N();
    }

    @Override
    public final void Q(sda sdaVar, String str) {
        esf esfVar = new esf(new dj8(7));
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, esfVar);
        trf trfVar = (trf) dn2Var.e;
        w1f.h(trfVar);
        trfVar.a((ae1) sdaVar);
        trf trfVar2 = (trf) dn2Var.e;
        w1f.h(trfVar2);
        String str2 = trfVar2.k;
        if (str2 == null) {
            trfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            trfVar2.b(4);
        }
    }

    @Override
    public final void S(sda sdaVar, String str) {
        esf esfVar = new esf(new dj8(4));
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, esfVar);
        trf trfVar = (trf) dn2Var.e;
        w1f.h(trfVar);
        trfVar.a((ae1) sdaVar);
        trf trfVar2 = (trf) dn2Var.e;
        w1f.h(trfVar2);
        String str2 = trfVar2.k;
        if (str2 == null) {
            trfVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            trfVar2.b(4);
        }
    }

    @Override
    public final void a(Object obj) {
        Location location;
        qm5 qm5Var = ((h35) obj).a;
        List list = ((LocationResult) this.b).a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        qm5Var.onLocationChanged(location);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                e9e e9eVar = new e9e((TaskCompletionSource) obj2, (byte) 0);
                xmf xmfVar = (xmf) ((xhf) obj).k();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(xmfVar.b);
                int i = wqd.a;
                obtain.writeStrongBinder(e9eVar);
                obtain.writeInt(1);
                ((o29) this.b).writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    xmfVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            case 5:
                tu5 tu5Var = new tu5((TaskCompletionSource) obj2, (byte) 0);
                ho hoVar = new ho(new fr2(-1, -1, 0, true), false);
                hoVar.c = false;
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i2 = zqd.a;
                obtain3.writeStrongBinder(tu5Var);
                zqd.b(obtain3, (e23) this.b);
                zqd.b(obtain3, hoVar);
                ((lm5) ((nm5) ((cp5) obj).k())).a(obtain3, 6);
                return;
            default:
                l2f l2fVar = new l2f((TaskCompletionSource) obj2, (byte) 2);
                yhd yhdVar = (yhd) ((mff) obj).k();
                Parcel R = yhdVar.R();
                sqd.d(R, l2fVar);
                R.writeStringArray((String[]) this.b);
                yhdVar.W(R, 7);
                return;
        }
    }

    public final void b(int i, Object obj, f7f f7fVar) {
        ute uteVar = (ute) this.b;
        yne yneVar = (yne) obj;
        uteVar.c(i, 2);
        int c = yneVar.c();
        if (c == -1) {
            c = f7fVar.zzb(yneVar);
            yneVar.b(c);
        }
        uteVar.g(c);
        f7fVar.e(yneVar, uteVar.a);
    }

    public final void c(int i, ate ateVar) {
        ute uteVar = (ute) this.b;
        uteVar.c(i, 2);
        uteVar.g(ateVar.i());
        uteVar.k(ateVar.b, ateVar.m(), ateVar.i());
    }

    public final void d(int i, Object obj, f7f f7fVar) {
        ute uteVar = (ute) this.b;
        uteVar.c(i, 3);
        f7fVar.e((yne) obj, uteVar.a);
        uteVar.c(i, 4);
    }

    public final void e(IBinder iBinder) {
        synchronized (((HashMap) this.b)) {
            if (iBinder != null) {
                iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
            }
            new hfd();
            for (Map.Entry entry : ((HashMap) this.b).entrySet()) {
                if (entry.getValue() == null) {
                    try {
                        throw null;
                        break;
                    } catch (RemoteException unused) {
                        String valueOf = String.valueOf(entry.getKey());
                        Log.w("WearableClient", "onPostInitHandler: Didn't add: " + valueOf + "/null");
                    }
                } else {
                    throw new ClassCastException();
                }
            }
        }
    }

    @Override
    public final void k(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = q9Var.a;
        if (intent == null) {
            extras = null;
        } else {
            extras = intent.getExtras();
        }
        if (i != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            grd.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i);
        }
        int i2 = grd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.P;
        if (resultReceiver != null) {
            resultReceiver.send(i2, extras);
        } else {
            grd.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (i2 != 0) {
            grd.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i2);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final void o(sda sdaVar, int i) {
        boolean z;
        ae1 ae1Var = (ae1) sdaVar;
        dj8 dj8Var = new dj8(9);
        dj8Var.b = Integer.valueOf(i);
        dn2 dn2Var = (dn2) this.b;
        if (((ahd) dn2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        dj8Var.c = Boolean.valueOf(z);
        dn2.L(dn2Var, new esf(dj8Var));
        dn2Var.N();
    }

    @Override
    public final void onFailure(Exception exc) {
        iod iodVar = (iod) this.b;
        iodVar.getClass();
        ph6 ph6Var = iod.i;
        Log.w(ph6Var.a, ph6Var.d("Fail to store SessionState", new Object[0]), exc);
        iodVar.b(100);
    }

    @Override
    public final void q(sda sdaVar) {
        boolean z;
        ae1 ae1Var = (ae1) sdaVar;
        dj8 dj8Var = new dj8(2);
        dn2 dn2Var = (dn2) this.b;
        if (((ahd) dn2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        dj8Var.c = Boolean.valueOf(z);
        dn2.L(dn2Var, new esf(dj8Var));
        trf trfVar = (trf) dn2Var.e;
        w1f.h(trfVar);
        trfVar.a(ae1Var);
        ae1Var.l = (nsd) dn2Var.f;
    }

    @Override
    public final void r(sda sdaVar, int i) {
        dj8 dj8Var = new dj8(6);
        dj8Var.b = Integer.valueOf(i);
        esf esfVar = new esf(dj8Var);
        dn2 dn2Var = (dn2) this.b;
        dn2.L(dn2Var, esfVar);
        trf trfVar = (trf) dn2Var.e;
        w1f.h(trfVar);
        trfVar.a((ae1) sdaVar);
    }

    public yed(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yed(x25 x25Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yed(ute uteVar) {
        this.a = (byte) 7;
        Charset charset = pye.a;
        this.b = uteVar;
        uteVar.a = this;
    }
}
