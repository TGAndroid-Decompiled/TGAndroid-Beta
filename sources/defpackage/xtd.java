package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class xtd extends BasePendingResult {
    public final Status o;

    public xtd(Status status) {
        super(null);
        this.o = status;
    }

    @Override
    public final vu9 d(Status status) {
        return this.o;
    }
}
