package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class ycd extends d7d implements IInterface {
    public ycd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(ele eleVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                l2e l2eVar = (l2e) bpd.a(parcel, l2e.CREATOR);
                throw yqb.m(parcel);
            case 3:
                wie wieVar = (wie) bpd.a(parcel, wie.CREATOR);
                throw yqb.m(parcel);
            case 4:
                o3e o3eVar = (o3e) bpd.a(parcel, o3e.CREATOR);
                throw yqb.m(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) bpd.a(parcel, DataHolder.CREATOR);
                throw yqb.m(parcel);
            case 6:
                dyd dydVar = (dyd) bpd.a(parcel, dyd.CREATOR);
                throw yqb.m(parcel);
            case 7:
                bpd.b(parcel);
                T((ele) bpd.a(parcel, ele.CREATOR));
                break;
            case 8:
                h4e h4eVar = (h4e) bpd.a(parcel, h4e.CREATOR);
                throw yqb.m(parcel);
            case 9:
                q4e q4eVar = (q4e) bpd.a(parcel, q4e.CREATOR);
                throw yqb.m(parcel);
            case 10:
                f3e f3eVar = (f3e) bpd.a(parcel, f3e.CREATOR);
                throw yqb.m(parcel);
            case 11:
                Status status = (Status) bpd.a(parcel, Status.CREATOR);
                bpd.b(parcel);
                U();
                break;
            case 12:
                wle wleVar = (wle) bpd.a(parcel, wle.CREATOR);
                throw yqb.m(parcel);
            case 13:
                u2e u2eVar = (u2e) bpd.a(parcel, u2e.CREATOR);
                throw yqb.m(parcel);
            case 14:
                mhe mheVar = (mhe) bpd.a(parcel, mhe.CREATOR);
                throw yqb.m(parcel);
            case 15:
                cqd cqdVar = (cqd) bpd.a(parcel, cqd.CREATOR);
                throw yqb.m(parcel);
            case 16:
                cqd cqdVar2 = (cqd) bpd.a(parcel, cqd.CREATOR);
                throw yqb.m(parcel);
            case 17:
                lzd lzdVar = (lzd) bpd.a(parcel, lzd.CREATOR);
                throw yqb.m(parcel);
            case 18:
                wzd wzdVar = (wzd) bpd.a(parcel, wzd.CREATOR);
                throw yqb.m(parcel);
            case 19:
                snd sndVar = (snd) bpd.a(parcel, snd.CREATOR);
                throw yqb.m(parcel);
            case 20:
                cod codVar = (cod) bpd.a(parcel, cod.CREATOR);
                throw yqb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                zyd zydVar = (zyd) bpd.a(parcel, zyd.CREATOR);
                throw yqb.m(parcel);
            case 23:
                oyd oydVar = (oyd) bpd.a(parcel, oyd.CREATOR);
                throw yqb.m(parcel);
            case 26:
                t6e t6eVar = (t6e) bpd.a(parcel, t6e.CREATOR);
                throw yqb.m(parcel);
            case 27:
                uje ujeVar = (uje) bpd.a(parcel, uje.CREATOR);
                throw yqb.m(parcel);
            case 28:
                j0e j0eVar = (j0e) bpd.a(parcel, j0e.CREATOR);
                throw yqb.m(parcel);
            case 29:
                s1e s1eVar = (s1e) bpd.a(parcel, s1e.CREATOR);
                throw yqb.m(parcel);
            case 30:
                u0e u0eVar = (u0e) bpd.a(parcel, u0e.CREATOR);
                throw yqb.m(parcel);
            case 34:
                ske skeVar = (ske) bpd.a(parcel, ske.CREATOR);
                throw yqb.m(parcel);
            case 35:
                x3e x3eVar = (x3e) bpd.a(parcel, x3e.CREATOR);
                throw yqb.m(parcel);
            case 36:
                kie kieVar = (kie) bpd.a(parcel, kie.CREATOR);
                throw yqb.m(parcel);
            case 37:
                y1e y1eVar = (y1e) bpd.a(parcel, y1e.CREATOR);
                throw yqb.m(parcel);
            case 38:
                rqd rqdVar = (rqd) bpd.a(parcel, rqd.CREATOR);
                throw yqb.m(parcel);
            case 39:
                a5e a5eVar = (a5e) bpd.a(parcel, a5e.CREATOR);
                throw yqb.m(parcel);
            case 40:
                ghf ghfVar = (ghf) bpd.a(parcel, ghf.CREATOR);
                throw yqb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
