package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
public abstract class zzf {
    public static final ql6 a = new ql6("MediaSessionUtils", null);

    public static ArrayList a(hce hceVar) {
        try {
            Parcel T = hceVar.T(hceVar.R(), 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(jw7.CREATOR);
            T.recycle();
            return createTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", hce.class.getSimpleName()};
            ql6 ql6Var = a;
            Log.e(ql6Var.a, ql6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(hce hceVar) {
        try {
            Parcel T = hceVar.T(hceVar.R(), 4);
            int[] createIntArray = T.createIntArray();
            T.recycle();
            return createIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", hce.class.getSimpleName()};
            ql6 ql6Var = a;
            Log.e(ql6Var.a, ql6Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
