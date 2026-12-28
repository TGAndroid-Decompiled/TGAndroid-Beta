package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class w4g extends BasePendingResult {
    public final Status o;

    public w4g(Status status) {
        super(null);
        this.o = status;
    }

    @Override
    public final km9 d(Status status) {
        return this.o;
    }
}
