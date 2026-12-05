package defpackage;
public final class w93 extends hnb implements lv4 {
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
        vgc vgcVar = vgc.a;
        switch (b) {
            case 0:
                pp4 pp4Var = (pp4) obj;
                Throwable th = (Throwable) obj2;
                return new w93((na3) this.c, (wy2) obj3).invokeSuspend(vgcVar);
            default:
                ((Boolean) obj2).getClass();
                w93 w93Var = new w93(3, (wy2) obj3);
                w93Var.c = (of4) obj;
                return w93Var.invokeSuspend(vgcVar);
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
                        e6f.b(obj);
                    } else {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    e6f.b(obj);
                    this.b = true;
                    if (((na3) this.c).b(this) == sz2Var) {
                        return sz2Var;
                    }
                }
                return vgc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e6f.b(obj);
                        return obj;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e6f.b(obj);
                of4 of4Var = (of4) this.c;
                this.b = true;
                of4Var.getClass();
                Object a = of4.a(of4Var, this);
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
