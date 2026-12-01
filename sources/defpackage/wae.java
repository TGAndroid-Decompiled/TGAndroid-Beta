package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class wae extends ug0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public wae(dcd dcdVar, byte[] bArr, String str) {
        super(ix9.a, dcdVar);
        this.r = bArr;
        this.s = str;
        this.t = new jjf(this);
    }

    @Override
    public final void a(aj9 aj9Var) {
        switch (this.q) {
            case 0:
                a(aj9Var);
                return;
            default:
                a(aj9Var);
                return;
        }
    }

    @Override
    public final aj9 d(Status status) {
        switch (this.q) {
            case 0:
                return new sce(status, -1);
            default:
                return new nhf(status, null);
        }
    }

    @Override
    public final void n(s25 s25Var) {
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
                r9e r9eVar = (r9e) ((pue) s25Var).k();
                ?? efdVar = new efd();
                efdVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(r9eVar.c);
                int i = hrd.a;
                obtain.writeStrongBinder(efdVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    r9eVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                vgd vgdVar = (vgd) s25Var;
                jjf jjfVar = (jjf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = vgdVar.F;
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
                mme mmeVar = (mme) vgdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = frd.a;
                if (jjfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(jjfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    mmeVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public wae(dcd dcdVar, String str, String str2, byte[] bArr) {
        super(b2d.a, dcdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
