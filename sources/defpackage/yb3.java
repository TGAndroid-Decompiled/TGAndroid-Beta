package defpackage;
public final class yb3 extends gyb implements n05 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public yb3(pc3 pc3Var, v03 v03Var) {
        super(3, v03Var);
        this.c = pc3Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        switch (b) {
            case 0:
                eu4 eu4Var = (eu4) obj;
                Throwable th = (Throwable) obj2;
                return new yb3((pc3) this.c, (v03) obj3).invokeSuspend(fscVar);
            default:
                ((Boolean) obj2).getClass();
                yb3 yb3Var = new yb3(3, (v03) obj3);
                yb3Var.c = (ak4) obj;
                return yb3Var.invokeSuspend(fscVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        r13 r13Var = r13.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        wjf.b(obj);
                    } else {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    wjf.b(obj);
                    this.b = true;
                    if (((pc3) this.c).b(this) == r13Var) {
                        return r13Var;
                    }
                }
                return fsc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        wjf.b(obj);
                        return obj;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
                ak4 ak4Var = (ak4) this.c;
                this.b = true;
                ak4Var.getClass();
                Object a = ak4.a(ak4Var, this);
                if (a == r13Var) {
                    return r13Var;
                }
                return a;
        }
    }

    public yb3(int i, v03 v03Var) {
        super(i, v03Var);
    }
}
