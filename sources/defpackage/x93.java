package defpackage;
public final class x93 extends dob implements mx4 {
    public final byte a = 1;
    public boolean b;
    public Object c;

    public x93(oa3 oa3Var, uy2 uy2Var) {
        super(3, uy2Var);
        this.c = oa3Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        switch (b) {
            case 0:
                fr4 fr4Var = (fr4) obj;
                Throwable th = (Throwable) obj2;
                return new x93((oa3) this.c, (uy2) obj3).invokeSuspend(j4fVar);
            default:
                ((Boolean) obj2).getClass();
                x93 x93Var = new x93(3, (uy2) obj3);
                x93Var.c = (eh4) obj;
                return x93Var.invokeSuspend(j4fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        qz2 qz2Var = qz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        gwh.b(obj);
                    } else {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    gwh.b(obj);
                    this.b = true;
                    if (((oa3) this.c).b(this) == qz2Var) {
                        return qz2Var;
                    }
                }
                return j4f.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        gwh.b(obj);
                        return obj;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gwh.b(obj);
                eh4 eh4Var = (eh4) this.c;
                this.b = true;
                eh4Var.getClass();
                Object a = eh4.a(eh4Var, this);
                if (a == qz2Var) {
                    return qz2Var;
                }
                return a;
        }
    }

    public x93(int i, uy2 uy2Var) {
        super(i, uy2Var);
    }
}
