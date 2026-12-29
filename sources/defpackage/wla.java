package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class wla extends lqb implements lx4 {
    public final byte a;
    public boolean b;
    public final yla c;

    public wla(yla ylaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = ylaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        yla ylaVar = this.c;
        switch (b) {
            case 0:
                return new wla(ylaVar, wy2Var, (byte) 0);
            default:
                return new wla(ylaVar, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((wla) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
            default:
                return ((wla) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        yla ylaVar = this.c;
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
                    fr4 data = ylaVar.b.getData();
                    final AtomicReference atomicReference = ylaVar.c;
                    gr4 gr4Var = new gr4() {
                        @Override
                        public final Object c(Object obj2, wy2 wy2Var) {
                            atomicReference.set((lja) obj2);
                            return a8f.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof gr4) && (obj2 instanceof vla)) {
                                return new ha(atomicReference).equals(new ha(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            int i;
                            AtomicReference atomicReference2 = atomicReference;
                            if (atomicReference2 != null) {
                                i = atomicReference2.hashCode();
                            } else {
                                i = 0;
                            }
                            return ((((((((((AtomicReference.class.hashCode() + (i * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.f(gr4Var, this) == sz2Var) {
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
                fr4 data2 = ylaVar.b.getData();
                this.b = true;
                Object a = lph.a(data2, this);
                if (a == sz2Var) {
                    return sz2Var;
                }
                return a;
        }
    }
}
