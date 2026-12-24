package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class xdb extends BasePendingResult {
    public final byte o;

    public xdb(bld bldVar, byte b) {
        super(bldVar);
        this.o = b;
    }

    @Override
    public final cp9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new cwd(status, (byte) 0);
        }
    }
}
