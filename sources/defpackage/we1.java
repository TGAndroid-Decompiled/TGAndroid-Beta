package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class we1 implements jp {
    public final CastDevice a;
    public final uji b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public we1(w37 w37Var) {
        this.a = (CastDevice) w37Var.b;
        this.b = (uji) w37Var.c;
        this.c = (Bundle) w37Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
