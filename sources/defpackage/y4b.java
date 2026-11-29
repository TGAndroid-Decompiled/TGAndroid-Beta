package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class y4b extends BasePendingResult {
    public final byte o;

    public y4b(x9d x9dVar, byte b) {
        super(x9dVar);
        this.o = b;
    }

    @Override
    public final ch9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new xkd(status, (byte) 0);
        }
    }
}
