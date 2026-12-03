package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class ybe extends ih0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public ybe(fdd fddVar, byte[] bArr, String str) {
        super(cy9.a, fddVar);
        this.r = bArr;
        this.s = str;
        this.t = new mkf(this);
    }

    @Override
    public final void a(tj9 tj9Var) {
        switch (this.q) {
            case 0:
                a(tj9Var);
                return;
            default:
                a(tj9Var);
                return;
        }
    }

    @Override
    public final tj9 d(Status status) {
        switch (this.q) {
            case 0:
                return new ude(status, -1);
            default:
                return new qif(status, null);
        }
    }

    @Override
    public final void n(o35 o35Var) {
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
                tae taeVar = (tae) ((qve) o35Var).k();
                ?? ggdVar = new ggd();
                ggdVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(taeVar.c);
                int i = ksd.a;
                obtain.writeStrongBinder(ggdVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    taeVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                xhd xhdVar = (xhd) o35Var;
                mkf mkfVar = (mkf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = xhdVar.F;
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
                one oneVar = (one) xhdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = isd.a;
                if (mkfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(mkfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    oneVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public ybe(fdd fddVar, String str, String str2, byte[] bArr) {
        super(e3d.a, fddVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
