package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;
public final class zud implements mm8 {
    public final BasePendingResult a;
    public final t7b b;

    public zud(t7b t7bVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(t7bVar);
        this.b = t7bVar;
    }

    @Override
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
