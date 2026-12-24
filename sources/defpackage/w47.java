package defpackage;

import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.View;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;
public final class w47 implements Parcelable.Creator {
    public final byte a;

    public w47(byte b) {
        this.a = b;
    }

    @Override
    public final Object createFromParcel(Parcel parcel) {
        int i = 0;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        PendingIntent pendingIntent = null;
        String str = null;
        ArrayList arrayList = null;
        String str2 = null;
        ArrayList arrayList2 = null;
        String str3 = null;
        zr5 zr5Var = null;
        Bundle bundle = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                return new y47(parcel);
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new z47(token, null);
            case 3:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 4:
                ?? baseSavedState = new View.BaseSavedState(parcel);
                baseSavedState.a = parcel.readInt();
                return baseSavedState;
            case 5:
                return new ParcelImpl(parcel);
            case 6:
                ?? obj = new Object();
                obj.a = parcel.readInt();
                obj.c = parcel.readInt();
                obj.d = parcel.readInt();
                obj.e = parcel.readInt();
                obj.b = parcel.readInt();
                return obj;
            case 7:
                int z2 = tcf.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        tcf.y(parcel, readInt);
                    } else {
                        pendingIntent = (PendingIntent) tcf.g(parcel, readInt, PendingIntent.CREATOR);
                    }
                }
                tcf.m(parcel, z2);
                return new wg8(pendingIntent);
            case 8:
                int z3 = tcf.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        tcf.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) tcf.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                tcf.m(parcel, z3);
                return new xg8(pendingIntent2);
            case 9:
                return new fq8(parcel);
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new eq8(parcel);
            case 12:
                return new vd9(parcel.readInt(), parcel.readFloat());
            case 13:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 14:
                int z4 = tcf.z(parcel);
                while (parcel.dataPosition() < z4) {
                    tcf.y(parcel, parcel.readInt());
                }
                tcf.m(parcel, z4);
                return new Object();
            case 15:
                int z5 = tcf.z(parcel);
                while (parcel.dataPosition() < z5) {
                    tcf.y(parcel, parcel.readInt());
                }
                tcf.m(parcel, z5);
                return new Object();
            case 16:
                int z6 = tcf.z(parcel);
                while (parcel.dataPosition() < z6) {
                    tcf.y(parcel, parcel.readInt());
                }
                tcf.m(parcel, z6);
                return new Object();
            case 17:
                int z7 = tcf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        tcf.y(parcel, readInt3);
                    } else {
                        bundle = tcf.a(parcel, readInt3);
                    }
                }
                tcf.m(parcel, z7);
                return new tk9(bundle);
            case 18:
                ?? obj2 = new Object();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i5 = fp9.b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(zr5.h);
                    if (queryLocalInterface != null && (queryLocalInterface instanceof zr5)) {
                        zr5Var = (zr5) queryLocalInterface;
                    } else {
                        ?? obj3 = new Object();
                        obj3.a = readStrongBinder;
                        zr5Var = obj3;
                    }
                }
                obj2.a = zr5Var;
                return obj2;
            case 19:
                int z8 = tcf.z(parcel);
                while (parcel.dataPosition() < z8) {
                    tcf.y(parcel, parcel.readInt());
                }
                tcf.m(parcel, z8);
                return new Object();
            case 20:
                return new xob(parcel);
            case 21:
                int z9 = tcf.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        tcf.y(parcel, readInt4);
                    } else {
                        str3 = tcf.h(parcel, readInt4);
                    }
                }
                tcf.m(parcel, z9);
                return new bjd(str3);
            case 22:
                int z10 = tcf.z(parcel);
                String str4 = null;
                int i6 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt5 = parcel.readInt();
                    char c = (char) readInt5;
                    if (c != 1) {
                        if (c != 2) {
                            if (c != 3) {
                                tcf.y(parcel, readInt5);
                            } else {
                                i6 = tcf.u(parcel, readInt5);
                            }
                        } else {
                            str4 = tcf.h(parcel, readInt5);
                        }
                    } else {
                        i = tcf.u(parcel, readInt5);
                    }
                }
                tcf.m(parcel, z10);
                return new fjd(i, i6, str4);
            case 23:
                int z11 = tcf.z(parcel);
                String str5 = null;
                int i7 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 != 1) {
                        if (c2 != 2) {
                            if (c2 != 3) {
                                tcf.y(parcel, readInt6);
                            } else {
                                i7 = tcf.u(parcel, readInt6);
                            }
                        } else {
                            str5 = tcf.h(parcel, readInt6);
                        }
                    } else {
                        i4 = tcf.u(parcel, readInt6);
                    }
                }
                tcf.m(parcel, z11);
                return new lrc(i4, i7, str5);
            case 24:
                int z12 = tcf.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        tcf.y(parcel, readInt7);
                    } else {
                        arrayList2 = tcf.l(parcel, readInt7, fjd.CREATOR);
                    }
                }
                tcf.m(parcel, z12);
                return new jjd(arrayList2);
            case 25:
                int z13 = tcf.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        tcf.y(parcel, readInt8);
                    } else {
                        str2 = tcf.h(parcel, readInt8);
                    }
                }
                tcf.m(parcel, z13);
                return new njd(str2);
            case 26:
                int z14 = tcf.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        tcf.y(parcel, readInt9);
                    } else {
                        arrayList = tcf.e(parcel, readInt9);
                    }
                }
                tcf.m(parcel, z14);
                return new sjd(arrayList);
            case 27:
                int z15 = tcf.z(parcel);
                Bundle bundle2 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    char c3 = (char) readInt10;
                    if (c3 != 1) {
                        if (c3 != 2) {
                            if (c3 != 3) {
                                tcf.y(parcel, readInt10);
                            } else {
                                bundle2 = tcf.a(parcel, readInt10);
                            }
                        } else {
                            i8 = tcf.u(parcel, readInt10);
                        }
                    } else {
                        i3 = tcf.u(parcel, readInt10);
                    }
                }
                tcf.m(parcel, z15);
                return new k75(i3, i8, bundle2);
            case 28:
                int z16 = tcf.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 != 1) {
                        if (c4 != 2) {
                            tcf.y(parcel, readInt11);
                        } else {
                            str = tcf.h(parcel, readInt11);
                        }
                    } else {
                        i2 = tcf.u(parcel, readInt11);
                    }
                }
                tcf.m(parcel, z16);
                return new pl2(i2, str);
            default:
                int z17 = tcf.z(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < z17) {
                    int readInt12 = parcel.readInt();
                    char c5 = (char) readInt12;
                    if (c5 != 1) {
                        if (c5 != 2) {
                            tcf.y(parcel, readInt12);
                        } else {
                            i9 = tcf.u(parcel, readInt12);
                        }
                    } else {
                        z = tcf.n(parcel, readInt12);
                    }
                }
                tcf.m(parcel, z17);
                return new po7(i9, z);
        }
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new y47[i];
            case 1:
                return new MediaSessionCompat$QueueItem[i];
            case 2:
                return new z47[i];
            case 3:
                return new MediaSessionCompat$Token[i];
            case 4:
                return new rs7[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new ParcelableVolumeInfo[i];
            case 7:
                return new wg8[i];
            case 8:
                return new xg8[i];
            case 9:
                return new fq8[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new eq8[i];
            case 12:
                return new vd9[i];
            case 13:
                return new RatingCompat[i];
            case 14:
                return new sj9[i];
            case 15:
                return new tj9[i];
            case 16:
                return new ek9[i];
            case 17:
                return new tk9[i];
            case 18:
                return new gp9[i];
            case 19:
                return new iwa[i];
            case 20:
                return new xob[i];
            case 21:
                return new bjd[i];
            case 22:
                return new fjd[i];
            case 23:
                return new lrc[i];
            case 24:
                return new jjd[i];
            case 25:
                return new njd[i];
            case 26:
                return new sjd[i];
            case 27:
                return new k75[i];
            case 28:
                return new pl2[i];
            default:
                return new po7[i];
        }
    }
}
