package defpackage;

import java.util.Arrays;
public final class wy5 extends ulb implements bv4 {
    public final byte a;
    public boolean b;
    public final yy5 c;
    public final fp8 d;
    public final Long e;

    public wy5(yy5 yy5Var, fp8 fp8Var, Long l, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.c = yy5Var;
        this.d = fp8Var;
        this.e = l;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        switch (this.a) {
            case 0:
                return new wy5(this.c, this.d, this.e, xy2Var, (byte) 0);
            default:
                return new wy5(this.c, this.d, this.e, xy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        sz2 sz2Var = (sz2) obj;
        xy2 xy2Var = (xy2) obj2;
        switch (b) {
            case 0:
                return ((wy5) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
            default:
                return ((wy5) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Long l = this.e;
        fp8 fp8Var = this.d;
        yy5 yy5Var = this.c;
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
                    gp4 data = yy5Var.c.a.getData();
                    this.b = true;
                    obj = qte.b(data, this);
                    if (obj == tz2Var) {
                        return tz2Var;
                    }
                }
                tn7 tn7Var = (tn7) obj;
                if (tn7Var != null) {
                    fp8Var.getClass();
                    Object obj2 = tn7Var.a.get(fp8Var);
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
                        j4f.b(obj);
                        return obj;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                dp8 dp8Var = yy5Var.c;
                xy5 xy5Var = new xy5(fp8Var, l, null);
                this.b = true;
                Object a = dp8Var.a(new cp8(xy5Var, null, (byte) 1), this);
                if (a == tz2Var) {
                    return tz2Var;
                }
                return a;
        }
    }
}
