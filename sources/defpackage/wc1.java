package defpackage;
public final class wc1 implements yjf {
    public final byte a;
    public final eeb b;

    public wc1(eeb eebVar, byte b) {
        this.a = b;
        this.b = eebVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        eeb eebVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                eebVar.setPeriod(num.intValue());
                yjf yjfVar = eebVar.E1;
                if (yjfVar != null) {
                    yjfVar.a(num);
                    return;
                }
                return;
            default:
                yjf yjfVar2 = eebVar.F1;
                if (yjfVar2 != null) {
                    yjfVar2.a(num);
                    return;
                }
                return;
        }
    }
}
