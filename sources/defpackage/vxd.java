package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
public abstract class vxd extends xrd implements IInterface {
    public vxd() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    public void T(s5f s5fVar) {
        throw new UnsupportedOperationException();
    }

    public void U() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                bne bneVar = (bne) s9e.a(parcel, bne.CREATOR);
                throw xyb.m(parcel);
            case 3:
                k3f k3fVar = (k3f) s9e.a(parcel, k3f.CREATOR);
                throw xyb.m(parcel);
            case 4:
                eoe eoeVar = (eoe) s9e.a(parcel, eoe.CREATOR);
                throw xyb.m(parcel);
            case 5:
                DataHolder dataHolder = (DataHolder) s9e.a(parcel, DataHolder.CREATOR);
                throw xyb.m(parcel);
            case 6:
                tie tieVar = (tie) s9e.a(parcel, tie.CREATOR);
                throw xyb.m(parcel);
            case 7:
                s9e.b(parcel);
                T((s5f) s9e.a(parcel, s5f.CREATOR));
                break;
            case 8:
                xoe xoeVar = (xoe) s9e.a(parcel, xoe.CREATOR);
                throw xyb.m(parcel);
            case 9:
                gpe gpeVar = (gpe) s9e.a(parcel, gpe.CREATOR);
                throw xyb.m(parcel);
            case 10:
                vne vneVar = (vne) s9e.a(parcel, vne.CREATOR);
                throw xyb.m(parcel);
            case 11:
                Status status = (Status) s9e.a(parcel, Status.CREATOR);
                s9e.b(parcel);
                U();
                break;
            case 12:
                k6f k6fVar = (k6f) s9e.a(parcel, k6f.CREATOR);
                throw xyb.m(parcel);
            case 13:
                kne kneVar = (kne) s9e.a(parcel, kne.CREATOR);
                throw xyb.m(parcel);
            case 14:
                a2f a2fVar = (a2f) s9e.a(parcel, a2f.CREATOR);
                throw xyb.m(parcel);
            case 15:
                tae taeVar = (tae) s9e.a(parcel, tae.CREATOR);
                throw xyb.m(parcel);
            case 16:
                tae taeVar2 = (tae) s9e.a(parcel, tae.CREATOR);
                throw xyb.m(parcel);
            case 17:
                bke bkeVar = (bke) s9e.a(parcel, bke.CREATOR);
                throw xyb.m(parcel);
            case 18:
                nke nkeVar = (nke) s9e.a(parcel, nke.CREATOR);
                throw xyb.m(parcel);
            case 19:
                j8e j8eVar = (j8e) s9e.a(parcel, j8e.CREATOR);
                throw xyb.m(parcel);
            case 20:
                t8e t8eVar = (t8e) s9e.a(parcel, t8e.CREATOR);
                throw xyb.m(parcel);
            case 21:
            case 24:
            case 25:
            case 31:
            case 32:
            case 33:
            default:
                return false;
            case 22:
                pje pjeVar = (pje) s9e.a(parcel, pje.CREATOR);
                throw xyb.m(parcel);
            case 23:
                eje ejeVar = (eje) s9e.a(parcel, eje.CREATOR);
                throw xyb.m(parcel);
            case 26:
                jre jreVar = (jre) s9e.a(parcel, jre.CREATOR);
                throw xyb.m(parcel);
            case 27:
                i4f i4fVar = (i4f) s9e.a(parcel, i4f.CREATOR);
                throw xyb.m(parcel);
            case 28:
                ale aleVar = (ale) s9e.a(parcel, ale.CREATOR);
                throw xyb.m(parcel);
            case 29:
                jme jmeVar = (jme) s9e.a(parcel, jme.CREATOR);
                throw xyb.m(parcel);
            case 30:
                lle lleVar = (lle) s9e.a(parcel, lle.CREATOR);
                throw xyb.m(parcel);
            case 34:
                g5f g5fVar = (g5f) s9e.a(parcel, g5f.CREATOR);
                throw xyb.m(parcel);
            case 35:
                noe noeVar = (noe) s9e.a(parcel, noe.CREATOR);
                throw xyb.m(parcel);
            case 36:
                y2f y2fVar = (y2f) s9e.a(parcel, y2f.CREATOR);
                throw xyb.m(parcel);
            case 37:
                pme pmeVar = (pme) s9e.a(parcel, pme.CREATOR);
                throw xyb.m(parcel);
            case 38:
                ibe ibeVar = (ibe) s9e.a(parcel, ibe.CREATOR);
                throw xyb.m(parcel);
            case 39:
                qpe qpeVar = (qpe) s9e.a(parcel, qpe.CREATOR);
                throw xyb.m(parcel);
            case 40:
                t1g t1gVar = (t1g) s9e.a(parcel, t1g.CREATOR);
                throw xyb.m(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
