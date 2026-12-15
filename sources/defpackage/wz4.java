package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
public final class wz4 extends c4 {
    public static final Parcelable.Creator<wz4> CREATOR = new sff((byte) 1);
    public static final Scope[] F = new Scope[0];
    public static final xb4[] G = new xb4[0];
    public final String E;
    public final int a;
    public final int b;
    public final int c;
    public String d;
    public IBinder e;
    public Scope[] f;
    public Bundle h;
    public Account n;
    public xb4[] r;
    public xb4[] s;
    public final boolean w;
    public final int x;
    public boolean y;

    public wz4(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, xb4[] xb4VarArr, xb4[] xb4VarArr2, boolean z, int i4, boolean z2, String str2) {
        Scope[] scopeArr2;
        Bundle bundle2;
        xb4[] xb4VarArr3;
        Account account2;
        IInterface uedVar;
        if (scopeArr == null) {
            scopeArr2 = F;
        } else {
            scopeArr2 = scopeArr;
        }
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        xb4[] xb4VarArr4 = G;
        if (xb4VarArr == null) {
            xb4VarArr3 = xb4VarArr4;
        } else {
            xb4VarArr3 = xb4VarArr;
        }
        xb4VarArr4 = xb4VarArr2 != null ? xb4VarArr2 : xb4VarArr4;
        this.a = i;
        this.b = i2;
        this.c = i3;
        if ("com.google.android.gms".equals(str)) {
            this.d = "com.google.android.gms";
        } else {
            this.d = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = f5.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof fp5) {
                    uedVar = (fp5) queryLocalInterface;
                } else {
                    uedVar = new ued(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                }
                long clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        auf aufVar = (auf) uedVar;
                        Parcel P = aufVar.P(aufVar.R(), 2);
                        Account account3 = (Account) dwd.a(P, Account.CREATOR);
                        P.recycle();
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                    throw th;
                }
            }
        } else {
            this.e = iBinder;
            account2 = account;
        }
        this.n = account2;
        this.f = scopeArr2;
        this.h = bundle2;
        this.r = xb4VarArr3;
        this.s = xb4VarArr4;
        this.w = z;
        this.x = i4;
        this.y = z2;
        this.E = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        sff.a(this, parcel, i);
    }
}
