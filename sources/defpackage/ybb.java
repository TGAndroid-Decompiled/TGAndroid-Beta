package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
public final class ybb extends BasePendingResult {
    public final byte o;

    public ybb(b8g b8gVar, byte b) {
        super(b8gVar);
        this.o = b;
    }

    @Override
    public final do9 d(Status status) {
        switch (this.o) {
            case 0:
                return status;
            default:
                return new vig(status, (byte) 0);
        }
    }
}
