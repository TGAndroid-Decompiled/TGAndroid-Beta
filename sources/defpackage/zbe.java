package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class zbe extends hh0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public zbe(gdd gddVar, byte[] bArr, String str) {
        super(cy9.a, gddVar);
        this.r = bArr;
        this.s = str;
        this.t = new nkf(this);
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
                return new vde(status, -1);
            default:
                return new rif(status, null);
        }
    }

    @Override
    public final void n(n35 n35Var) {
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
                uae uaeVar = (uae) ((rve) n35Var).k();
                ?? hgdVar = new hgd();
                hgdVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(uaeVar.c);
                int i = lsd.a;
                obtain.writeStrongBinder(hgdVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    uaeVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                yhd yhdVar = (yhd) n35Var;
                nkf nkfVar = (nkf) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = yhdVar.F;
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
                pne pneVar = (pne) yhdVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = jsd.a;
                if (nkfVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(nkfVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    pneVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public zbe(gdd gddVar, String str, String str2, byte[] bArr) {
        super(e3d.a, gddVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
