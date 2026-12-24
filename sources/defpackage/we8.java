package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
public abstract class we8 {
    public static final e36 a = new e36("UNDEFINED", (byte) 2);
    public static final e36 b = new e36("REUSABLE_CLAIMED", (byte) 2);

    public static yzc a(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
            if (bundle2 != null) {
                bundle2.setClassLoader(we8.class.getClassLoader());
                Parcelable parcelable = bundle2.getParcelable("a");
                if (parcelable instanceof ParcelImpl) {
                    return ((ParcelImpl) parcelable).a;
                }
                throw new IllegalArgumentException("Invalid parcel");
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static final void b(x13 x13Var, Object obj) {
        Object ru2Var;
        euc eucVar;
        if (x13Var instanceof uv3) {
            uv3 uv3Var = (uv3) x13Var;
            n23 n23Var = uv3Var.d;
            y13 y13Var = uv3Var.e;
            Throwable a2 = uv9.a(obj);
            if (a2 == null) {
                ru2Var = obj;
            } else {
                ru2Var = new ru2(a2, false);
            }
            if (n23Var.e(y13Var.getContext())) {
                uv3Var.f = ru2Var;
                uv3Var.c = 1;
                n23Var.d(y13Var.getContext(), uv3Var);
                return;
            }
            bc4 a3 = vbc.a();
            if (a3.c >= 4294967296L) {
                uv3Var.f = ru2Var;
                uv3Var.c = 1;
                lu luVar = a3.e;
                if (luVar == null) {
                    luVar = new lu();
                    a3.e = luVar;
                }
                luVar.addLast(uv3Var);
                return;
            }
            a3.j(true);
            try {
                h86 h86Var = (h86) y13Var.getContext().get(nu7.b);
                if (h86Var != null && !h86Var.isActive()) {
                    uv3Var.resumeWith(jmf.a(h86Var.getCancellationException()));
                } else {
                    Object obj2 = uv3Var.h;
                    k23 context = y13Var.getContext();
                    Object c = g6e.c(context, obj2);
                    if (c != g6e.a) {
                        eucVar = z2f.c(y13Var, context, c);
                    } else {
                        eucVar = null;
                    }
                    y13Var.resumeWith(obj);
                    if (eucVar == null || eucVar.S()) {
                        g6e.a(context, c);
                    }
                }
                do {
                } while (a3.m());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        x13Var.resumeWith(obj);
    }
}
