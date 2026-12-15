package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
public final class zu6 extends Binder implements rq5 {
    public final WeakReference a;

    public zu6(z07 z07Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(z07Var);
    }

    @Override
    public final void N(PlaybackStateCompat playbackStateCompat) {
        z07 z07Var = (z07) this.a.get();
        if (z07Var != null) {
            z07Var.e(2, playbackStateCompat, null);
        }
    }

    @Override
    public final void g(int i) {
        z07 z07Var = (z07) this.a.get();
        if (z07Var != null) {
            z07Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override
    public final void i(int i) {
        z07 z07Var = (z07) this.a.get();
        if (z07Var != null) {
            z07Var.e(12, Integer.valueOf(i), null);
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
        boolean z = false;
        switch (i) {
            case 1:
                String readString = parcel.readString();
                Bundle bundle = (Bundle) yze.a(parcel, Bundle.CREATOR);
                z07 z07Var = (z07) this.a.get();
                if (z07Var != null) {
                    z07Var.e(1, readString, bundle);
                    break;
                }
                break;
            case 2:
                e95.i();
                return false;
            case 3:
                N((PlaybackStateCompat) yze.a(parcel, PlaybackStateCompat.CREATOR));
                break;
            case 4:
                MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) yze.a(parcel, MediaMetadataCompat.CREATOR);
                e95.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                e95.i();
                return false;
            case 6:
                CharSequence charSequence = (CharSequence) yze.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR);
                e95.i();
                return false;
            case 7:
                Bundle bundle2 = (Bundle) yze.a(parcel, Bundle.CREATOR);
                e95.i();
                return false;
            case 8:
                ParcelableVolumeInfo parcelableVolumeInfo = (ParcelableVolumeInfo) yze.a(parcel, ParcelableVolumeInfo.CREATOR);
                e95.i();
                return false;
            case 9:
                g(parcel.readInt());
                break;
            case 10:
                parcel.readInt();
                break;
            case 11:
                if (parcel.readInt() != 0) {
                    z = true;
                }
                z07 z07Var2 = (z07) this.a.get();
                if (z07Var2 != null) {
                    z07Var2.e(11, Boolean.valueOf(z), null);
                    break;
                }
                break;
            case 12:
                i(parcel.readInt());
                break;
            case 13:
                z07 z07Var3 = (z07) this.a.get();
                if (z07Var3 != null) {
                    z07Var3.e(13, null, null);
                    break;
                }
                break;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
