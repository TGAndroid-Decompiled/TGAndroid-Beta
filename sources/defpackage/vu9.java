package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class vu9 implements Runnable {
    public final byte a = 1;
    public final yu9 b;
    public final TL_stars.TL_starGiftUnique c;
    public final kyc[] d;

    public vu9(yu9 yu9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, kyc[] kycVarArr) {
        this.b = yu9Var;
        this.c = tL_starGiftUnique;
        this.d = kycVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kyc[] kycVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        yu9 yu9Var = this.b;
        switch (b) {
            case 0:
                gr1 gr1Var = yu9Var.d2;
                if (gr1Var != null) {
                    kycVarArr[0] = (kyc) gr1Var.a(tL_starGiftUnique);
                }
                yu9Var.dismiss();
                return;
            default:
                yu9Var.S1.d.s(tL_starGiftUnique);
                kyc kycVar = kycVarArr[0];
                if (kycVar != null) {
                    kycVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public vu9(yu9 yu9Var, kyc[] kycVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = yu9Var;
        this.d = kycVarArr;
        this.c = tL_starGiftUnique;
    }
}
