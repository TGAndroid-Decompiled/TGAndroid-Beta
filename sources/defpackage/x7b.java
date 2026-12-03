package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class x7b extends BasePendingResult {
    public final byte o;

    public x7b(fdd fddVar, byte b) {
        super(fddVar);
        this.o = b;
    }

    @Override
    public final tj9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new hod(status, (byte) 0);
        }
    }
}
