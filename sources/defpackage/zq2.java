package defpackage;

import java.util.concurrent.CancellationException;
public final class zq2 {
    public final Object a;
    public final fb1 b;
    public final ju4 c;
    public final Object d;
    public final Throwable e;

    public zq2(java.lang.Object r3, defpackage.fb1 r4, defpackage.ju4 r5, java.util.concurrent.CancellationException r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq2.<init>(java.lang.Object, fb1, ju4, java.util.concurrent.CancellationException, int):void");
    }

    public static zq2 a(zq2 zq2Var, fb1 fb1Var, CancellationException cancellationException, int i) {
        Object obj = zq2Var.a;
        if ((i & 2) != 0) {
            fb1Var = zq2Var.b;
        }
        fb1 fb1Var2 = fb1Var;
        ju4 ju4Var = zq2Var.c;
        Object obj2 = zq2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = zq2Var.e;
        }
        return new zq2(obj, fb1Var2, ju4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zq2)) {
            return false;
        }
        zq2 zq2Var = (zq2) obj;
        if (vu5.a(this.a, zq2Var.a) && vu5.a(this.b, zq2Var.b) && vu5.a(this.c, zq2Var.c) && vu5.a(this.d, zq2Var.d) && vu5.a(this.e, zq2Var.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i = 0;
        Object obj = this.a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i2 = hashCode * 31;
        fb1 fb1Var = this.b;
        if (fb1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = fb1Var.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        ju4 ju4Var = this.c;
        if (ju4Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = ju4Var.hashCode();
        }
        int i4 = (i3 + hashCode3) * 31;
        Object obj2 = this.d;
        if (obj2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = obj2.hashCode();
        }
        int i5 = (i4 + hashCode4) * 31;
        Throwable th = this.e;
        if (th != null) {
            i = th.hashCode();
        }
        return i5 + i;
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public zq2(Object obj, fb1 fb1Var, ju4 ju4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = fb1Var;
        this.c = ju4Var;
        this.d = obj2;
        this.e = th;
    }
}
