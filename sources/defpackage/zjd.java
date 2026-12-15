package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class zjd extends th0 {
    public final byte q;

    public zjd(phd phdVar, byte b) {
        super(y50.a, phdVar);
        this.q = b;
    }

    @Override
    public final void a(en9 en9Var) {
        a(en9Var);
    }

    @Override
    public final en9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(z55 z55Var) {
        switch (this.q) {
            case 0:
                tjd tjdVar = (tjd) z55Var;
                dkd dkdVar = (dkd) tjdVar.k();
                wjd wjdVar = new wjd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = tjdVar.F;
                Parcel e = dkdVar.e();
                int i = qjd.a;
                e.writeStrongBinder(wjdVar);
                qjd.c(e, googleSignInOptions);
                dkdVar.f(e, 102);
                return;
            default:
                tjd tjdVar2 = (tjd) z55Var;
                dkd dkdVar2 = (dkd) tjdVar2.k();
                wjd wjdVar2 = new wjd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = tjdVar2.F;
                Parcel e2 = dkdVar2.e();
                int i2 = qjd.a;
                e2.writeStrongBinder(wjdVar2);
                qjd.c(e2, googleSignInOptions2);
                dkdVar2.f(e2, 103);
                return;
        }
    }
}
