package defpackage;
public final class w93 extends tlb implements bv4 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public w93(na3 na3Var, wy2 wy2Var) {
        super(3, wy2Var);
        this.c = na3Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        switch (b) {
            case 0:
                fp4 fp4Var = (fp4) obj;
                Throwable th = (Throwable) obj2;
                return new w93((na3) this.c, (wy2) obj3).invokeSuspend(ffcVar);
            default:
                ((Boolean) obj2).getClass();
                w93 w93Var = new w93(3, (wy2) obj3);
                w93Var.c = (df4) obj;
                return w93Var.invokeSuspend(ffcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                    } else {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    j4f.b(obj);
                    this.b = true;
                    if (((na3) this.c).b(this) == sz2Var) {
                        return sz2Var;
                    }
                }
                return ffc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        j4f.b(obj);
                        return obj;
                    }
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                df4 df4Var = (df4) this.c;
                this.b = true;
                df4Var.getClass();
                Object a = df4.a(df4Var, this);
                if (a == sz2Var) {
                    return sz2Var;
                }
                return a;
        }
    }

    public w93(int i, wy2 wy2Var) {
        super(i, wy2Var);
    }
}
