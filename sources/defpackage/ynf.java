package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ynf implements cr9 {
    public final byte a = 0;
    public final yqf b;
    public final String c;
    public final fr9 d;

    public ynf(yqf yqfVar, fr9 fr9Var, String str) {
        this.b = yqfVar;
        this.d = fr9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        fr9 fr9Var = this.d;
        String str = this.c;
        yqf yqfVar = this.b;
        eth ethVar = (eth) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (yqfVar.G != 1) {
                    z = true;
                }
                g4h.j("Not active connection", z);
                if (fr9Var != null) {
                    zif zifVar = (zif) ethVar.k();
                    Parcel R = zifVar.R();
                    R.writeString(str);
                    zifVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (yqfVar.G != 1) {
                    z = true;
                }
                g4h.j("Not active connection", z);
                zif zifVar2 = (zif) ethVar.k();
                Parcel R2 = zifVar2.R();
                R2.writeString(str);
                zifVar2.W(R2, 12);
                if (fr9Var != null) {
                    zif zifVar3 = (zif) ethVar.k();
                    Parcel R3 = zifVar3.R();
                    R3.writeString(str);
                    zifVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public ynf(yqf yqfVar, String str, fr9 fr9Var) {
        this.b = yqfVar;
        this.c = str;
        this.d = fr9Var;
    }
}
