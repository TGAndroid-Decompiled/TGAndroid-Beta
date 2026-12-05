package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;
public final class wyd implements s9, hg9, hle, whd {
    public Object a;

    public wyd(Object obj) {
        this.a = obj;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        int size = arrayDeque.size();
        long c = c();
        throw new IOException("data item not completed, stackSize: " + size + " scope: " + c);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        qze qzeVar = new qze((TaskCompletionSource) obj2, (byte) 0);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = xtd.a;
        obtain.writeStrongBinder(qzeVar);
        obtain.writeInt(1);
        ((n74) this.a).writeToParcel(obtain, 0);
        ((nbe) ((wcf) obj).k()).a(obtain, 2);
    }

    public final void b(long j) {
        long c = c();
        if (c != j) {
            if (c != -1) {
                if (c == -2) {
                    c = -2;
                } else {
                    return;
                }
            }
            StringBuilder o = xq8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(c);
            throw new IOException(o.toString());
        }
    }

    public final long c() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void d(int i, Object obj, ptf ptfVar) {
        drf drfVar = (drf) this.a;
        drfVar.i(i, 3);
        ptfVar.g((fqf) obj, drfVar.a);
        drfVar.i(i, 4);
    }

    public final void e(int i, Object obj, xne xneVar) {
        a9e a9eVar = (a9e) this.a;
        a9eVar.m(i, 3);
        xneVar.f((q4e) obj, a9eVar.a);
        a9eVar.m(i, 4);
    }

    public final void f(int i, Object obj, ptf ptfVar) {
        fqf fqfVar = (fqf) obj;
        drf drfVar = (drf) this.a;
        drfVar.j((i << 3) | 2);
        drfVar.j(fqfVar.a(ptfVar));
        ptfVar.g(fqfVar, drfVar.a);
    }

    @Override
    public final void g(Bitmap bitmap) {
        ((gtf) this.a).e(3, bitmap);
    }

    public final void h(int i, Object obj, xne xneVar) {
        q4e q4eVar = (q4e) obj;
        a9e a9eVar = (a9e) this.a;
        a9eVar.o((i << 3) | 2);
        a9eVar.o(q4eVar.b(xneVar));
        xneVar.f(q4eVar, a9eVar.a);
    }

    @Override
    public final void k(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.a;
        r9 r9Var = (r9) obj;
        Intent intent = r9Var.b;
        int i = wtd.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.O;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = r9Var.a;
        if (i2 != -1 || i != 0) {
            wtd.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final rne zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            hle hleVar = ((hle[]) this.a)[i];
            if (hleVar.zzc(cls)) {
                return hleVar.zzb(cls);
            }
        }
        ucc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((hle[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
