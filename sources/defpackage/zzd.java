package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class zzd extends ted {
    public final byte b;
    public final TaskCompletionSource c;

    public zzd(TaskCompletionSource taskCompletionSource, byte b) {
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
                iwd.b(parcel);
                dbf.a((Status) iwd.a(parcel, Status.CREATOR), (Location) iwd.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ik6 ik6Var = (ik6) iwd.a(parcel, ik6.CREATOR);
                iwd.b(parcel);
                Status status = ik6Var.a;
                ?? obj = new Object();
                obj.a = ik6Var;
                dbf.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
