package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class xbb extends BasePendingResult {
    public final byte o;

    public xbb(ehd ehdVar, byte b) {
        super(ehdVar);
        this.o = b;
    }

    @Override
    public final an9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new fsd(status, (byte) 0);
        }
    }
}
