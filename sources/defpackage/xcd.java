package defpackage;

import android.text.TextUtils;
public final class xcd implements kyc {
    public final byte a;
    public final f81 b;
    public final i01 c;
    public final h8c d;

    public xcd(f81 f81Var, i01 i01Var, h8c h8cVar, byte b) {
        this.a = b;
        this.b = f81Var;
        this.c = i01Var;
        this.d = h8cVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        h8c h8cVar = this.d;
        i01 i01Var = this.c;
        f81 f81Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                f81Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new d61(i01Var.H, h8cVar).f0(str, false);
                    return;
                } else {
                    i01Var.dismiss();
                    return;
                }
            default:
                f81Var.setLoading(false);
                if (str != null) {
                    new d61(i01Var.H, h8cVar).f0(str, false);
                    return;
                } else {
                    i01Var.dismiss();
                    return;
                }
        }
    }
}
