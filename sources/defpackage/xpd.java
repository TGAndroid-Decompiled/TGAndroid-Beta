package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
public final class xpd implements mh9 {
    public final byte a;
    public final rsd b;
    public final String c;
    public final String d;

    public xpd(rsd rsdVar, String str, String str2, byte b) {
        this.a = b;
        this.b = rsdVar;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                rsd rsdVar = this.b;
                String str = this.c;
                String str2 = this.d;
                zuf zufVar = (zuf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (rsdVar.G != 2) {
                    z2 = false;
                }
                f5f.j("Not connected to device", z2);
                nkd nkdVar = (nkd) zufVar.k();
                Parcel R = nkdVar.R();
                R.writeString(str);
                R.writeString(str2);
                int i = ztd.a;
                R.writeInt(0);
                nkdVar.W(R, 14);
                synchronized (rsdVar.s) {
                    if (rsdVar.p != null) {
                        rsdVar.i(2477);
                    }
                    rsdVar.p = taskCompletionSource;
                }
                return;
            default:
                rsd rsdVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                zuf zufVar2 = (zuf) obj;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj2;
                HashMap hashMap = rsdVar2.C;
                long incrementAndGet = rsdVar2.r.incrementAndGet();
                if (rsdVar2.G == 2) {
                    z = true;
                }
                f5f.j("Not connected to device", z);
                try {
                    hashMap.put(Long.valueOf(incrementAndGet), taskCompletionSource2);
                    nkd nkdVar2 = (nkd) zufVar2.k();
                    Parcel R2 = nkdVar2.R();
                    R2.writeString(str3);
                    R2.writeString(str4);
                    R2.writeLong(incrementAndGet);
                    nkdVar2.W(R2, 9);
                    return;
                } catch (RemoteException e) {
                    hashMap.remove(Long.valueOf(incrementAndGet));
                    taskCompletionSource2.setException(e);
                    return;
                }
        }
    }
}
