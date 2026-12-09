package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
public final class x27 extends Binder implements aq5 {
    public static final int b = 0;
    public final WeakReference a;

    public x27(y27 y27Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new WeakReference(y27Var);
    }

    public final void a(wp5 wp5Var) {
        y27 y27Var = (y27) this.a.get();
        if (y27Var != null && wp5Var != null) {
            y27Var.f.register(wp5Var, new j47("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            synchronized (y27Var.d) {
            }
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long j;
        Bundle bundle;
        wp5 wp5Var = null;
        r5 = null;
        Bundle bundle2 = null;
        tn8 tn8Var = null;
        wp5 wp5Var2 = null;
        if (i != 3) {
            if (i != 4) {
                if (i != 28) {
                    int i3 = -1;
                    if (i != 37) {
                        if (i != 45) {
                            if (i != 47) {
                                if (i != 50) {
                                    if (i != 1598968902) {
                                        return super.onTransact(i, parcel, parcel2, i2);
                                    }
                                    parcel2.getClass();
                                    parcel2.writeString("android.support.v4.media.session.IMediaSession");
                                    return true;
                                }
                                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                                y27 y27Var = (y27) this.a.get();
                                if (y27Var != null && (bundle = y27Var.e) != null) {
                                    bundle2 = new Bundle(bundle);
                                }
                                parcel2.getClass();
                                parcel2.writeNoException();
                                if (bundle2 != null) {
                                    parcel2.writeInt(1);
                                    bundle2.writeToParcel(parcel2, 1);
                                    return true;
                                }
                                parcel2.writeInt(0);
                                return true;
                            }
                            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                            y27 y27Var2 = (y27) this.a.get();
                            if (y27Var2 != null) {
                                i3 = y27Var2.k;
                            }
                            parcel2.getClass();
                            parcel2.writeNoException();
                            parcel2.writeInt(i3);
                            return true;
                        }
                        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                        y27 y27Var3 = (y27) this.a.get();
                        parcel2.getClass();
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    y27 y27Var4 = (y27) this.a.get();
                    if (y27Var4 != null) {
                        i3 = y27Var4.j;
                    }
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                }
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                y27 y27Var5 = (y27) this.a.get();
                if (y27Var5 != null) {
                    tn8Var = y27Var5.g;
                    iz6 iz6Var = y27Var5.i;
                    if (tn8Var != null) {
                        float f = tn8Var.d;
                        long j2 = tn8Var.n;
                        int i4 = tn8Var.a;
                        long j3 = tn8Var.b;
                        long j4 = -1;
                        if (j3 != -1 && ((i4 == 3 || i4 == 4 || i4 == 5) && j2 > 0)) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            long j5 = (f * ((float) (elapsedRealtime - j2))) + j3;
                            if (iz6Var != null) {
                                Bundle bundle3 = iz6Var.a;
                                if (bundle3.containsKey("android.media.metadata.DURATION")) {
                                    j4 = bundle3.getLong("android.media.metadata.DURATION", 0L);
                                }
                            }
                            if (j4 >= 0 && j5 > j4) {
                                j = j4;
                            } else if (j5 < 0) {
                                j = 0;
                            } else {
                                j = j5;
                            }
                            ArrayList arrayList = new ArrayList();
                            long j6 = tn8Var.c;
                            long j7 = tn8Var.e;
                            int i5 = tn8Var.f;
                            CharSequence charSequence = tn8Var.h;
                            List list = tn8Var.r;
                            if (list != null) {
                                arrayList.addAll(list);
                            }
                            tn8Var = new tn8(tn8Var.a, j, j6, tn8Var.d, j7, i5, charSequence, elapsedRealtime, arrayList, tn8Var.s, tn8Var.w);
                        }
                    }
                }
                parcel2.getClass();
                parcel2.writeNoException();
                if (tn8Var != null) {
                    parcel2.writeInt(1);
                    tn8Var.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof wp5)) {
                    wp5Var2 = (wp5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    wp5Var2 = obj;
                }
            }
            y27 y27Var6 = (y27) this.a.get();
            if (y27Var6 != null && wp5Var2 != null) {
                y27Var6.f.unregister(wp5Var2);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (y27Var6.d) {
                }
            }
            parcel2.getClass();
            parcel2.writeNoException();
            return true;
        }
        parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
        IBinder readStrongBinder2 = parcel.readStrongBinder();
        if (readStrongBinder2 != null) {
            IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
            if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof wp5)) {
                wp5Var = (wp5) queryLocalInterface2;
            } else {
                ?? obj2 = new Object();
                obj2.a = readStrongBinder2;
                wp5Var = obj2;
            }
        }
        a(wp5Var);
        parcel2.getClass();
        parcel2.writeNoException();
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
