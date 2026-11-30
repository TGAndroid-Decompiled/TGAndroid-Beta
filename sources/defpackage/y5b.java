package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class y5b extends BasePendingResult {
    public final byte o;

    public y5b(dbd dbdVar, byte b) {
        super(dbdVar);
        this.o = b;
    }

    @Override
    public final zh9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new dmd(status, (byte) 0);
        }
    }
}
