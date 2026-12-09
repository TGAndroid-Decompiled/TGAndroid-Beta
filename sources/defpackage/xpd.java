package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class xpd implements vh9 {
    public final byte a = 1;
    public final xsd b;
    public final String c;
    public final yh9 d;

    public xpd(xsd xsdVar, yh9 yh9Var, String str) {
        this.b = xsdVar;
        this.d = yh9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        yh9 yh9Var = this.d;
        String str = this.c;
        xsd xsdVar = this.b;
        hvf hvfVar = (hvf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (xsdVar.G != 1) {
                    z = true;
                }
                o5f.j("Not active connection", z);
                if (yh9Var != null) {
                    vkd vkdVar = (vkd) hvfVar.k();
                    Parcel R = vkdVar.R();
                    R.writeString(str);
                    vkdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (xsdVar.G != 1) {
                    z = true;
                }
                o5f.j("Not active connection", z);
                vkd vkdVar2 = (vkd) hvfVar.k();
                Parcel R2 = vkdVar2.R();
                R2.writeString(str);
                vkdVar2.W(R2, 12);
                if (yh9Var != null) {
                    vkd vkdVar3 = (vkd) hvfVar.k();
                    Parcel R3 = vkdVar3.R();
                    R3.writeString(str);
                    vkdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public xpd(xsd xsdVar, String str, yh9 yh9Var) {
        this.b = xsdVar;
        this.c = str;
        this.d = yh9Var;
    }
}
