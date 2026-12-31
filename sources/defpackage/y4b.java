package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class y4b extends BasePendingResult {
    public final byte o;

    public y4b(rfg rfgVar, byte b) {
        super(rfgVar);
        this.o = b;
    }

    @Override
    public final qi9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new lqg(status, (byte) 0);
        }
    }
}
