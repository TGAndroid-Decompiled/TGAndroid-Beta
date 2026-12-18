package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class wjb extends BasePendingResult {
    public final byte o;

    public wjb(esd esdVar, byte b) {
        super(esdVar);
        this.o = b;
    }

    @Override
    public final eu9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new z2e(status, (byte) 0);
        }
    }
}
