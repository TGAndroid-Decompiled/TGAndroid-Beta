package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class vxg extends xcg {
    public final byte b;
    public final TaskCompletionSource c;

    public vxg(TaskCompletionSource taskCompletionSource, byte b) {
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
                gug.b(parcel);
                jci.a((Status) gug.a(parcel, Status.CREATOR), (Location) gug.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ph6 ph6Var = (ph6) gug.a(parcel, ph6.CREATOR);
                gug.b(parcel);
                Status status = ph6Var.a;
                ?? obj = new Object();
                obj.a = ph6Var;
                jci.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
