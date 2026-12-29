package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class xe1 implements jp {
    public final CastDevice a;
    public final oni b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public xe1(d57 d57Var) {
        this.a = (CastDevice) d57Var.b;
        this.b = (oni) d57Var.c;
        this.c = (Bundle) d57Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
