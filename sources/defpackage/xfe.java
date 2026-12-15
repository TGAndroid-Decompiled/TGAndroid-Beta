package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
public final class xfe extends th0 {
    public final byte q = 0;
    public final byte[] r;
    public final String s;
    public final Object t;

    public xfe(ehd ehdVar, byte[] bArr, String str) {
        super(m1a.a, ehdVar);
        this.r = bArr;
        this.s = str;
        this.t = new kof(this);
    }

    @Override
    public final void a(an9 an9Var) {
        switch (this.q) {
            case 0:
                a(an9Var);
                return;
            default:
                a(an9Var);
                return;
        }
    }

    @Override
    public final an9 d(Status status) {
        switch (this.q) {
            case 0:
                return new the(status, -1);
            default:
                return new omf(status, null);
        }
    }

    @Override
    public final void n(w55 w55Var) {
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
                see seeVar = (see) ((pze) w55Var).k();
                ?? gkdVar = new gkd();
                gkdVar.b = this;
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken(seeVar.c);
                int i = iwd.a;
                obtain.writeStrongBinder(gkdVar);
                obtain.writeString(str);
                obtain.writeString((String) obj);
                obtain.writeByteArray(bArr);
                obtain2 = Parcel.obtain();
                try {
                    seeVar.b.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
            default:
                xld xldVar = (xld) w55Var;
                kof kofVar = (kof) obj;
                if (TextUtils.isEmpty(str)) {
                    Context context = xldVar.F;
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
                nre nreVar = (nre) xldVar.k();
                obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
                int i2 = gwd.a;
                if (kofVar == null) {
                    obtain.writeStrongBinder(null);
                } else {
                    obtain.writeStrongBinder(kofVar);
                }
                obtain.writeByteArray(bArr);
                obtain.writeString(str);
                obtain2 = Parcel.obtain();
                try {
                    nreVar.a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                }
        }
    }

    public xfe(ehd ehdVar, String str, String str2, byte[] bArr) {
        super(f7d.a, ehdVar);
        this.s = str;
        this.t = str2;
        this.r = bArr;
    }
}
