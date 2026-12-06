package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import j$.util.Objects;
public final class z37 implements k17 {
    public final po5 a;
    public final int b;

    public z37(po5 po5Var, int i) {
        this.a = po5Var;
        this.b = i;
    }

    @Override
    public final void a(int i, mga mgaVar) {
        Bundle bundle = Bundle.EMPTY;
        Bundle a = mgaVar.a();
        oo5 oo5Var = (oo5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            hxe.a(obtain, a);
            hxe.a(obtain, bundle);
            oo5Var.a.transact(3005, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void b(int i) {
        oo5 oo5Var = (oo5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            oo5Var.a.transact(3011, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void c(int i, int i2, int i3) {
        oo5 oo5Var = (oo5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            obtain.writeInt(i2);
            obtain.writeInt(i3);
            oo5Var.a.transact(3018, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void d(int i, g76 g76Var) {
        Bundle bundle = new Bundle();
        bundle.putInt(g76.d, g76Var.a);
        bundle.putLong(g76.e, g76Var.b);
        bundle.putBundle(g76.g, g76Var.c.a());
        bundle.putInt(g76.f, 4);
        oo5 oo5Var = (oo5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            hxe.a(obtain, bundle);
            oo5Var.a.transact(3003, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void e() {
        h7f.a(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == z37.class) {
            return Objects.equals(this.a.asBinder(), ((z37) obj).a.asBinder());
        }
        return false;
    }

    @Override
    public final void f(int i, tm8 tm8Var) {
        Bundle b = tm8Var.b();
        oo5 oo5Var = (oo5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            hxe.a(obtain, b);
            oo5Var.a.transact(3009, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void g(int i, lha lhaVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(lha.e, lhaVar.a);
        bundle.putBundle(lha.f, lhaVar.b);
        bundle.putLong(lha.g, lhaVar.c);
        yga ygaVar = lhaVar.d;
        if (ygaVar != null) {
            bundle.putBundle(lha.h, ygaVar.a());
        }
        oo5 oo5Var = (oo5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            hxe.a(obtain, bundle);
            oo5Var.a.transact(3002, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    @Override
    public final void h(int i, en8 en8Var, tm8 tm8Var, boolean z, boolean z2) {
        boolean z3;
        ?? r3;
        Parcel obtain;
        boolean z4 = false;
        int i2 = this.b;
        if (i2 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        u4f.p(z3);
        if (!z && tm8Var.a(17)) {
            r3 = 0;
        } else {
            r3 = 1;
        }
        if (z2 || !tm8Var.a(30)) {
            z4 = true;
        }
        po5 po5Var = this.a;
        if (i2 >= 2) {
            Bundle f = en8Var.e(tm8Var, z, z2).f(i2);
            Bundle bundle = new Bundle();
            bundle.putBoolean(dn8.a, r3);
            bundle.putBoolean(dn8.b, z4);
            oo5 oo5Var = (oo5) po5Var;
            obtain = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(i);
                hxe.a(obtain, f);
                hxe.a(obtain, bundle);
                oo5Var.a.transact(3013, obtain, null, 1);
                return;
            } finally {
            }
        }
        Bundle f2 = en8Var.e(tm8Var, z, true).f(i2);
        oo5 oo5Var2 = (oo5) po5Var;
        obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            hxe.a(obtain, f2);
            obtain.writeInt(r3);
            oo5Var2.a.transact(3007, obtain, null, 1);
        } finally {
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a.asBinder());
    }

    @Override
    public final void i(int i, iha ihaVar, boolean z, boolean z2, int i2) {
        Bundle b = ihaVar.a(z, z2).b(i2);
        oo5 oo5Var = (oo5) this.a;
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
            obtain.writeInt(i);
            hxe.a(obtain, b);
            oo5Var.a.transact(3008, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
