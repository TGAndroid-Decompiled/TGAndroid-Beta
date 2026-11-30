package defpackage;
public final class x5f implements bz8 {
    public final byte a;
    public final w7c b;

    public x5f(w7c w7cVar, byte b) {
        this.a = b;
        this.b = w7cVar;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        w7c w7cVar = this.b;
        switch (b) {
            case 0:
                return w7cVar.a("FIREBASE_ML_SDK", new w34("json"), w6f.y);
            case 1:
                return w7cVar.a("FIREBASE_ML_SDK", new w34("proto"), zh7.x);
            case 2:
                return w7cVar.a("FIREBASE_ML_SDK", new w34("json"), rlf.y);
            case 3:
                return w7cVar.a("FIREBASE_ML_SDK", new w34("proto"), w9f.E);
            case 4:
                return w7cVar.a("FIREBASE_ML_SDK", new w34("json"), og5.E);
            case 5:
                return w7cVar.a("FIREBASE_ML_SDK", new w34("proto"), zj2.E);
            case 6:
                return w7cVar.a("FIREBASE_ML_SDK", new w34("json"), pde.y);
            default:
                return w7cVar.a("FIREBASE_ML_SDK", new w34("proto"), zh7.E);
        }
    }
}
