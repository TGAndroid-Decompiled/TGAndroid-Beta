package defpackage;
public final class zdf implements a69 {
    public final byte a;
    public final mfc b;

    public zdf(mfc mfcVar, byte b) {
        this.a = b;
        this.b = mfcVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        mfc mfcVar = this.b;
        switch (b) {
            case 0:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("json"), yef.y);
            case 1:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("proto"), hn7.x);
            case 2:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("json"), utf.y);
            case 3:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("proto"), yhf.E);
            case 4:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("json"), zl5.E);
            case 5:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("proto"), bm2.E);
            case 6:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("json"), ule.y);
            default:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("proto"), hn7.E);
        }
    }
}
