package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class yce extends xrd {
    public final byte b;
    public final TaskCompletionSource c;

    public yce(TaskCompletionSource taskCompletionSource, byte b) {
        super("com.google.android.gms.location.internal.ILocationStatusCallback", (byte) 8);
        this.b = b;
        switch (b) {
            case 1:
                this.c = taskCompletionSource;
                super("com.google.android.gms.location.internal.ISettingsCallbacks", (byte) 8);
                return;
            default:
                this.c = taskCompletionSource;
                return;
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                i9e.b(parcel);
                nof.a((Status) i9e.a(parcel, Status.CREATOR), (Location) i9e.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                zq6 zq6Var = (zq6) i9e.a(parcel, zq6.CREATOR);
                i9e.b(parcel);
                Status status = zq6Var.a;
                ?? obj = new Object();
                obj.a = zq6Var;
                nof.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
