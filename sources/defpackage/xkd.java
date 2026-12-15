package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import org.telegram.messenger.WearAuthListenerService;
public final class xkd extends ted {
    public volatile int b;
    public final WearAuthListenerService c;

    public xkd(WearAuthListenerService wearAuthListenerService) {
        super("com.google.android.gms.wearable.internal.IWearableListener", (byte) 12);
        this.c = wearAuthListenerService;
        this.b = -1;
    }

    public final boolean T(Runnable runnable, String str, Object obj) {
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", String.format("%s: %s %s", str, this.c.a.toString(), obj));
        }
        int callingUid = Binder.getCallingUid();
        if (callingUid != this.b) {
            if (j1f.a(this.c).b() && kdf.b(callingUid, this.c, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else if (kdf.a(this.c, callingUid)) {
                this.b = callingUid;
            } else {
                Log.e("WearableLS", "Caller is not GooglePlayServices; caller UID: " + callingUid);
                return false;
            }
        }
        synchronized (this.c.f) {
            WearAuthListenerService wearAuthListenerService = this.c;
            if (wearAuthListenerService.h) {
                return false;
            }
            wearAuthListenerService.b.post(runnable);
            return true;
        }
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        ued uedVar;
        if (i != 13) {
            if (i != 14) {
                switch (i) {
                    case 1:
                        DataHolder dataHolder = (DataHolder) swd.a(parcel, DataHolder.CREATOR);
                        swd.b(parcel);
                        Runnable t3eVar = new t3e(this, dataHolder);
                        try {
                            String valueOf = String.valueOf(dataHolder);
                            int i2 = dataHolder.n;
                            StringBuilder sb = new StringBuilder();
                            sb.append(valueOf);
                            sb.append(", rows=");
                            sb.append(i2);
                            return !T(t3eVar, "onDataItemChanged", sb.toString()) ? true : true;
                        } finally {
                            dataHolder.close();
                        }
                    case 2:
                        Object obj = (yke) swd.a(parcel, yke.CREATOR);
                        swd.b(parcel);
                        T(new vw4(this, obj, false, (byte) 23), "onMessageReceived", obj);
                        return true;
                    case 3:
                        Object obj2 = (qoe) swd.a(parcel, qoe.CREATOR);
                        swd.b(parcel);
                        T(new pw(this, obj2, (byte) 17), "onPeerConnected", obj2);
                        return true;
                    case 4:
                        Object obj3 = (qoe) swd.a(parcel, qoe.CREATOR);
                        swd.b(parcel);
                        T(new pw(this, obj3, (byte) 18), "onPeerDisconnected", obj3);
                        return true;
                    case 5:
                        Object createTypedArrayList = parcel.createTypedArrayList(qoe.CREATOR);
                        swd.b(parcel);
                        T(new pw(this, createTypedArrayList, (byte) 19), "onConnectedNodes", createTypedArrayList);
                        return true;
                    case 6:
                        Object obj4 = (ccf) swd.a(parcel, ccf.CREATOR);
                        swd.b(parcel);
                        T(new pw(this, obj4, (byte) 21), "onNotificationReceived", obj4);
                        return true;
                    case 7:
                        Object obj5 = (nsd) swd.a(parcel, nsd.CREATOR);
                        swd.b(parcel);
                        T(new vw4(this, obj5, false, (byte) 25), "onChannelEvent", obj5);
                        return true;
                    case 8:
                        Object obj6 = (iod) swd.a(parcel, iod.CREATOR);
                        swd.b(parcel);
                        T(new pw(this, obj6, (byte) 20), "onConnectedCapabilityChanged", obj6);
                        return true;
                    case 9:
                        Object obj7 = (jxe) swd.a(parcel, jxe.CREATOR);
                        swd.b(parcel);
                        T(new pw(this, obj7, (byte) 22), "onEntityUpdate", obj7);
                        return true;
                    default:
                        return false;
                }
            }
            jyd jydVar = (jyd) swd.a(parcel, jyd.CREATOR);
            swd.b(parcel);
            return true;
        }
        yke ykeVar = (yke) swd.a(parcel, yke.CREATOR);
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            uedVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
            if (queryLocalInterface instanceof jde) {
                uedVar = (jde) queryLocalInterface;
            } else {
                uedVar = new ued(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
            }
        }
        swd.b(parcel);
        T(new l1e(this, ykeVar, uedVar, (byte) 20), "onRequestReceived", ykeVar);
        return true;
    }
}
