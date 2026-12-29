package defpackage;
public final class y93 extends lqb implements nx4 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public y93(pa3 pa3Var, wy2 wy2Var) {
        super(3, wy2Var);
        this.c = pa3Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        switch (b) {
            case 0:
                gr4 gr4Var = (gr4) obj;
                Throwable th = (Throwable) obj2;
                return new y93((pa3) this.c, (wy2) obj3).invokeSuspend(a8fVar);
            default:
                ((Boolean) obj2).getClass();
                y93 y93Var = new y93(3, (wy2) obj3);
                y93Var.c = (fh4) obj;
                return y93Var.invokeSuspend(a8fVar);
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
                        wzh.b(obj);
                    } else {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    wzh.b(obj);
                    this.b = true;
                    if (((pa3) this.c).b(this) == sz2Var) {
                        return sz2Var;
                    }
                }
                return a8f.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        wzh.b(obj);
                        return obj;
                    }
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wzh.b(obj);
                fh4 fh4Var = (fh4) this.c;
                this.b = true;
                fh4Var.getClass();
                Object a = fh4.a(fh4Var, this);
                if (a == sz2Var) {
                    return sz2Var;
                }
                return a;
        }
    }

    public y93(int i, wy2 wy2Var) {
        super(i, wy2Var);
    }
}
