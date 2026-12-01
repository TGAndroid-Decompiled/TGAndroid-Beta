package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class wcd extends BasePendingResult {
    public final Status o;

    public wcd(Status status) {
        super(null);
        this.o = status;
    }

    @Override
    public final dj9 d(Status status) {
        return this.o;
    }
}
