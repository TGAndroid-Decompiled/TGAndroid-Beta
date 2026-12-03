package defpackage;
public final class x93 extends ulb implements dv4 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public x93(oa3 oa3Var, xy2 xy2Var) {
        super(3, xy2Var);
        this.c = oa3Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                hp4 hp4Var = (hp4) obj;
                Throwable th = (Throwable) obj2;
                return new x93((oa3) this.c, (xy2) obj3).invokeSuspend(gfcVar);
            default:
                ((Boolean) obj2).getClass();
                x93 x93Var = new x93(3, (xy2) obj3);
                x93Var.c = (ff4) obj;
                return x93Var.invokeSuspend(gfcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        tz2 tz2Var = tz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                    } else {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    j4f.b(obj);
                    this.b = true;
                    if (((oa3) this.c).b(this) == tz2Var) {
                        return tz2Var;
                    }
                }
                return gfc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        j4f.b(obj);
                        return obj;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                ff4 ff4Var = (ff4) this.c;
                this.b = true;
                ff4Var.getClass();
                Object a = ff4.a(ff4Var, this);
                if (a == tz2Var) {
                    return tz2Var;
                }
                return a;
        }
    }

    public x93(int i, xy2 xy2Var) {
        super(i, xy2Var);
    }
}
