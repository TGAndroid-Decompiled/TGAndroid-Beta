package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class zod implements hg9 {
    public final byte a = 1;
    public final asd b;
    public final String c;
    public final kg9 d;

    public zod(asd asdVar, kg9 kg9Var, String str) {
        this.b = asdVar;
        this.d = kg9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        kg9 kg9Var = this.d;
        String str = this.c;
        asd asdVar = this.b;
        iuf iufVar = (iuf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (asdVar.G != 1) {
                    z = true;
                }
                n4f.j("Not active connection", z);
                if (kg9Var != null) {
                    wjd wjdVar = (wjd) iufVar.k();
                    Parcel R = wjdVar.R();
                    R.writeString(str);
                    wjdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (asdVar.G != 1) {
                    z = true;
                }
                n4f.j("Not active connection", z);
                wjd wjdVar2 = (wjd) iufVar.k();
                Parcel R2 = wjdVar2.R();
                R2.writeString(str);
                wjdVar2.W(R2, 12);
                if (kg9Var != null) {
                    wjd wjdVar3 = (wjd) iufVar.k();
                    Parcel R3 = wjdVar3.R();
                    R3.writeString(str);
                    wjdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public zod(asd asdVar, String str, kg9 kg9Var) {
        this.b = asdVar;
        this.c = str;
        this.d = kg9Var;
    }
}
