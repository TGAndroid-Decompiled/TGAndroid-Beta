package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;
public final class y5g implements ef8 {
    public final BasePendingResult a;
    public final cj9 b;

    public y5g(cj9 cj9Var, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(cj9Var);
        this.b = cj9Var;
    }

    @Override
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
