package defpackage;
public final class z18 extends qb9 {
    @Override
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return y18.a().size();
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        o18 o18Var = (o18) rc9Var.a;
        y18 y18Var = (y18) y18.a().get(i);
        o18Var.getClass();
        o18Var.setTypeface(y18Var.b());
        String str = y18Var.c;
        if (str == null) {
            str = rf6.N0(y18Var.b);
        }
        o18Var.setText(str);
    }
}
