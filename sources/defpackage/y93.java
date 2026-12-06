package defpackage;
public final class y93 extends pnb implements ov4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public y93(Object obj, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new y93((sa3) obj2, bz2Var, (byte) 0);
            default:
                return new y93((nz5) obj2, bz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        switch (b) {
            case 0:
                return ((y93) create((rp4) obj, (bz2) obj2)).invokeSuspend(chcVar);
            default:
                return ((y93) create((wz2) obj, (bz2) obj2)).invokeSuspend(chcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        xz2 xz2Var = xz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        i6f.b(obj);
                    } else {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    i6f.b(obj);
                    this.b = true;
                    if (((sa3) obj2).e(this) == xz2Var) {
                        return xz2Var;
                    }
                }
                return chc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        i6f.b(obj);
                    } else {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    i6f.b(obj);
                    qp4 data = ((nz5) obj2).c.a.getData();
                    this.b = true;
                    obj = lve.b(data, this);
                    if (obj == xz2Var) {
                        return xz2Var;
                    }
                }
                ko7 ko7Var = (ko7) obj;
                if (ko7Var != null) {
                    return ko7Var.a();
                }
                return g54.a;
        }
    }
}
