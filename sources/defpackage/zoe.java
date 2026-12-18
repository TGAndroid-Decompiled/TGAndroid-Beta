package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class zoe extends AsyncTask {
    public static final jq6 c = new jq6("FetchBitmapTask", null);
    public final y7f a;
    public final pp2 b;

    public zoe(Context context, int i, int i2, pp2 pp2Var) {
        y7f y7fVar;
        this.b = pp2Var;
        Context applicationContext = context.getApplicationContext();
        bwd bwdVar = new bwd(this);
        jq6 jq6Var = axd.a;
        try {
            vxd b = axd.b(applicationContext.getApplicationContext());
            l58 l58Var = new l58(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                y7fVar = b.d0(l58Var, new l58(this), bwdVar, i, i2);
            } else {
                y7fVar = b.c0(new l58(this), bwdVar, i, i2);
            }
        } catch (RemoteException | it7 e) {
            axd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", vxd.class.getSimpleName());
            y7fVar = null;
        }
        this.a = y7fVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        y7f y7fVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (y7fVar = this.a) != null) {
            try {
                dwe dweVar = (dwe) y7fVar;
                Parcel R = dweVar.R();
                l6e.c(R, uri);
                Parcel T = dweVar.T(R, 1);
                Bitmap bitmap = (Bitmap) l6e.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", y7f.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        pp2 pp2Var = this.b;
        if (pp2Var != null) {
            ivd ivdVar = (ivd) pp2Var.f;
            if (ivdVar != null) {
                ivdVar.h(bitmap);
            }
            pp2Var.e = null;
        }
    }
}
