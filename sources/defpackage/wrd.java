package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class wrd implements ui9 {
    public final byte a = 1;
    public final wud b;
    public final String c;
    public final xi9 d;

    public wrd(wud wudVar, xi9 xi9Var, String str) {
        this.b = wudVar;
        this.d = xi9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        xi9 xi9Var = this.d;
        String str = this.c;
        wud wudVar = this.b;
        fxf fxfVar = (fxf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (wudVar.G != 1) {
                    z = true;
                }
                n7f.j("Not active connection", z);
                if (xi9Var != null) {
                    umd umdVar = (umd) fxfVar.k();
                    Parcel R = umdVar.R();
                    R.writeString(str);
                    umdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (wudVar.G != 1) {
                    z = true;
                }
                n7f.j("Not active connection", z);
                umd umdVar2 = (umd) fxfVar.k();
                Parcel R2 = umdVar2.R();
                R2.writeString(str);
                umdVar2.W(R2, 12);
                if (xi9Var != null) {
                    umd umdVar3 = (umd) fxfVar.k();
                    Parcel R3 = umdVar3.R();
                    R3.writeString(str);
                    umdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public wrd(wud wudVar, String str, xi9 xi9Var) {
        this.b = wudVar;
        this.c = str;
        this.d = xi9Var;
    }
}
