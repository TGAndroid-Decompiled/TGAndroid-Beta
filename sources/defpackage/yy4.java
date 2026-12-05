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
public final class yy4 extends c4 {
    public static final Parcelable.Creator<yy4> CREATOR = new zcf((byte) 1);
    public static final Scope[] F = new Scope[0];
    public static final ab4[] G = new ab4[0];
    public final String E;
    public final int a;
    public final int b;
    public final int c;
    public String d;
    public IBinder e;
    public Scope[] f;
    public Bundle h;
    public Account n;
    public ab4[] r;
    public ab4[] s;
    public final boolean w;
    public final int x;
    public boolean y;

    public yy4(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, ab4[] ab4VarArr, ab4[] ab4VarArr2, boolean z, int i4, boolean z2, String str2) {
        Scope[] scopeArr2;
        Bundle bundle2;
        ab4[] ab4VarArr3;
        Account account2;
        IInterface bcdVar;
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
        ab4[] ab4VarArr4 = G;
        if (ab4VarArr == null) {
            ab4VarArr3 = ab4VarArr4;
        } else {
            ab4VarArr3 = ab4VarArr;
        }
        ab4VarArr4 = ab4VarArr2 != null ? ab4VarArr2 : ab4VarArr4;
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
                if (queryLocalInterface instanceof zm5) {
                    bcdVar = (zm5) queryLocalInterface;
                } else {
                    bcdVar = new bcd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                }
                long clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        grf grfVar = (grf) bcdVar;
                        Parcel P = grfVar.P(grfVar.R(), 2);
                        Account account3 = (Account) ltd.a(P, Account.CREATOR);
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
        this.r = ab4VarArr3;
        this.s = ab4VarArr4;
        this.w = z;
        this.x = i4;
        this.y = z2;
        this.E = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        zcf.a(this, parcel, i);
    }
}
