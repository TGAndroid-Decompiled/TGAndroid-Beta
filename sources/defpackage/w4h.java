package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class w4h extends AsyncTask {
    public static final zl6 c = new zl6("FetchBitmapTask", null);
    public final snh a;
    public final vn2 b;

    public w4h(Context context, int i, int i2, vn2 vn2Var) {
        snh snhVar;
        this.b = vn2Var;
        Context applicationContext = context.getApplicationContext();
        xbg xbgVar = new xbg(this);
        zl6 zl6Var = wcg.a;
        try {
            rdg b = wcg.b(applicationContext.getApplicationContext());
            u08 u08Var = new u08(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                snhVar = b.d0(u08Var, new u08(this), xbgVar, i, i2);
            } else {
                snhVar = b.c0(new u08(this), xbgVar, i, i2);
            }
        } catch (RemoteException | so7 e) {
            wcg.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", rdg.class.getSimpleName());
            snhVar = null;
        }
        this.a = snhVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        snh snhVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (snhVar = this.a) != null) {
            try {
                zbh zbhVar = (zbh) snhVar;
                Parcel R = zbhVar.R();
                jmg.c(R, uri);
                Parcel T = zbhVar.T(R, 1);
                Bitmap bitmap = (Bitmap) jmg.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", snh.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        vn2 vn2Var = this.b;
        if (vn2Var != null) {
            dbg dbgVar = (dbg) vn2Var.f;
            if (dbgVar != null) {
                dbgVar.a(bitmap);
            }
            vn2Var.e = null;
        }
    }
}
