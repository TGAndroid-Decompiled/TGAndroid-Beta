package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
public final class x2e extends c4 {
    public static final Parcelable.Creator<x2e> CREATOR = new pzd((byte) 24);
    public final q4e a;
    public final int b;
    public final int c;
    public final int d;

    public x2e(q4e q4eVar, int i, int i2, int i3) {
        this.a = q4eVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(ui1 ui1Var) {
        q4e q4eVar = this.a;
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Log.w("ChannelEventParcelable", "Unknown type: " + i);
                        return;
                    }
                    ui1Var.d(q4eVar);
                    return;
                }
                ui1Var.c(q4eVar);
                return;
            }
            ui1Var.b(q4eVar);
            return;
        }
        ui1Var.a(q4eVar);
    }

    public final String toString() {
        String str;
        String str2;
        String valueOf = String.valueOf(this.a);
        int i = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = Integer.toString(i);
                    } else {
                        str = "OUTPUT_CLOSED";
                    }
                } else {
                    str = "INPUT_CLOSED";
                }
            } else {
                str = "CHANNEL_CLOSED";
            }
        } else {
            str = "CHANNEL_OPENED";
        }
        int i2 = this.c;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        str2 = Integer.toString(i2);
                    } else {
                        str2 = "CLOSE_REASON_LOCAL_CLOSE";
                    }
                } else {
                    str2 = "CLOSE_REASON_REMOTE_CLOSE";
                }
            } else {
                str2 = "CLOSE_REASON_DISCONNECTED";
            }
        } else {
            str2 = "CLOSE_REASON_NORMAL";
        }
        StringBuilder j = cyb.j("ChannelEventParcelable[, channel=", valueOf, ", type=", str, ", closeReason=");
        j.append(str2);
        j.append(", appErrorCode=");
        j.append(this.d);
        j.append("]");
        return j.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 2, this.a, i);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        hkf.s(parcel, r);
    }
}
