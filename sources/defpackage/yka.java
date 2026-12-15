package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class yka extends spb implements ew4 {
    public final byte a;
    public boolean b;
    public final ala c;

    public yka(ala alaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = alaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        ala alaVar = this.c;
        switch (b) {
            case 0:
                return new yka(alaVar, qz2Var, (byte) 0);
            default:
                return new yka(alaVar, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((yka) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
            default:
                return ((yka) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ala alaVar = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        q8f.b(obj);
                    } else {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    q8f.b(obj);
                    hq4 data = alaVar.b.getData();
                    final AtomicReference atomicReference = alaVar.c;
                    iq4 iq4Var = new iq4() {
                        @Override
                        public final Object c(Object obj2, qz2 qz2Var) {
                            atomicReference.set((nia) obj2);
                            return fjc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof iq4) && (obj2 instanceof xka)) {
                                return new ja(atomicReference).equals(new ja(atomicReference));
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
                    if (data.g(iq4Var, this) == m03Var) {
                        return m03Var;
                    }
                }
                return fjc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        q8f.b(obj);
                        return obj;
                    }
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q8f.b(obj);
                hq4 data2 = alaVar.b.getData();
                this.b = true;
                Object a = uxe.a(data2, this);
                if (a == m03Var) {
                    return m03Var;
                }
                return a;
        }
    }
}
