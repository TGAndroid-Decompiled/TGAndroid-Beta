package defpackage;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class xxd extends scd {
    public final byte b;
    public final TaskCompletionSource c;

    public xxd(TaskCompletionSource taskCompletionSource, byte b) {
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
                hud.b(parcel);
                z8f.a((Status) hud.a(parcel, Status.CREATOR), (Location) hud.a(parcel, Location.CREATOR), taskCompletionSource);
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                kj6 kj6Var = (kj6) hud.a(parcel, kj6.CREATOR);
                hud.b(parcel);
                Status status = kj6Var.a;
                ?? obj = new Object();
                obj.a = kj6Var;
                z8f.a(status, obj, taskCompletionSource);
                return true;
        }
    }
}
