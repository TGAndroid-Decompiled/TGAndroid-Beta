package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class zae extends ug0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public zae(gcd gcdVar, byte[] bArr, String str) {
        super(lx9.a, gcdVar);
        this.r = bArr;
        this.s = str;
        this.t = new mjf(this);
    }

    @Override
    public final void a(dj9 dj9Var) {
        switch (this.q) {
            case 0:
                a(dj9Var);
                return;
            default:
                a(dj9Var);
                return;
        }
    }

    @Override
    public final dj9 d(Status status) {
        switch (this.q) {
            case 0:
                return new vce(status, -1);
            default:
                return new qhf(status, null);
        }
    }

    @Override
    public final void n(t25 t25Var) {
        Parcel obtain;
        Parcel obtain2;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        byte b = this.q;
        String str = this.s;
        byte[] bArr = this.r;
        Object obj = this.t;
        switch (b) {
            case 0:
                u9e u9eVar = (u9e) ((sue) t25Var).k();
                ?? hfdVar = new hfd();
                hfdVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(u9eVar.c);
                int i = krd.a;
                obtain.writeStrongBinder(hfdVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    u9eVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                ygd ygdVar = (ygd) t25Var;
                mjf mjfVar = (mjf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = ygdVar.F;
                    str = "";
                    try {
                        PackageManager packageManager = context.getPackageManager();
                        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null) {
                            String str2 = (String) bundle.get("com.google.android.safetynet.ATTEST_API_KEY");
                            if (str2 != null) {
                                str = str2;
                            }
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                pme pmeVar = (pme) ygdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = ird.a;
                if (mjfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(mjfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    pmeVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public zae(gcd gcdVar, String str, String str2, byte[] bArr) {
        super(e2d.a, gcdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
