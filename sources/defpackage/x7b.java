package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class x7b extends BasePendingResult {
    public final byte o;

    public x7b(gdd gddVar, byte b) {
        super(gddVar);
        this.o = b;
    }

    @Override
    public final tj9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new iod(status, (byte) 0);
        }
    }
}
