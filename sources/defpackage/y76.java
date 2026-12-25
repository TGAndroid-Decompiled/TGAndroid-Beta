package defpackage;

import java.util.Arrays;
public final class y76 extends bzb implements o15 {
    public final byte a;
    public boolean b;
    public final a86 c;
    public final b09 d;
    public final Long e;

    public y76(a86 a86Var, b09 b09Var, Long l, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.c = a86Var;
        this.d = b09Var;
        this.e = l;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        switch (this.a) {
            case 0:
                return new y76(this.c, this.d, this.e, v13Var, (byte) 0);
            default:
                return new y76(this.c, this.d, this.e, v13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        q23 q23Var = (q23) obj;
        v13 v13Var = (v13) obj2;
        switch (b) {
            case 0:
                return ((y76) create(q23Var, v13Var)).invokeSuspend(etcVar);
            default:
                return ((y76) create(q23Var, v13Var)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        b09 b09Var = this.d;
        a86 a86Var = this.c;
        r23 r23Var = r23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        blf.b(obj);
                    } else {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    blf.b(obj);
                    gv4 data = a86Var.c.a.getData();
                    this.b = true;
                    obj = gaf.b(data, this);
                    if (obj == r23Var) {
                        return r23Var;
                    }
                }
                cx7 cx7Var = (cx7) obj;
                if (cx7Var != null) {
                    b09Var.getClass();
                    Object obj2 = cx7Var.a.get(b09Var);
                    if (obj2 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj2;
                        obj2 = Arrays.copyOf(bArr, bArr.length);
                    }
                    if (obj2 != null) {
                        return obj2;
                    }
                    return l;
                }
                return l;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        blf.b(obj);
                        return obj;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                blf.b(obj);
                zz8 zz8Var = a86Var.c;
                z76 z76Var = new z76(b09Var, l, null);
                this.b = true;
                Object a = zz8Var.a(new yz8(z76Var, null, (byte) 1), this);
                if (a == r23Var) {
                    return r23Var;
                }
                return a;
        }
    }
}
