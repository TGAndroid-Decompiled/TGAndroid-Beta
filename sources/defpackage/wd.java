package defpackage;

import j$.time.YearMonth;
public final class wd implements Runnable {
    public final lu7 a;
    public final int b;
    public final lu7 c;
    public final lu7 d;
    public final int e;
    public final int f;
    public final int h;

    public wd(lu7 lu7Var, int i, lu7 lu7Var2, lu7 lu7Var3, int i2, int i3, int i4) {
        this.a = lu7Var;
        this.b = i;
        this.c = lu7Var2;
        this.d = lu7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override
    public final void run() {
        lu7 lu7Var = this.a;
        int value = lu7Var.getValue();
        int i = this.b;
        lu7 lu7Var2 = this.c;
        lu7 lu7Var3 = this.d;
        if (value == i) {
            lu7Var2.setMinValue(1);
            try {
                lu7Var2.setMaxValue(YearMonth.of(2024, lu7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                zd4.g(e, true);
                lu7Var2.setMaxValue(31);
            }
            lu7Var3.setMinValue(0);
            lu7Var3.setMaxValue(11);
        } else if (lu7Var.getValue() == this.e) {
            lu7Var3.setMinValue(0);
            int i2 = this.f;
            lu7Var3.setMaxValue(i2);
            if (lu7Var3.getValue() == i2) {
                lu7Var2.setMinValue(1);
                lu7Var2.setMaxValue(this.h);
                return;
            }
            lu7Var2.setMinValue(1);
            try {
                lu7Var2.setMaxValue(YearMonth.of(lu7Var.getValue(), lu7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                zd4.g(e2, true);
                lu7Var2.setMaxValue(31);
            }
        } else {
            lu7Var2.setMinValue(1);
            try {
                lu7Var2.setMaxValue(YearMonth.of(lu7Var.getValue(), lu7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e3) {
                zd4.g(e3, true);
                lu7Var2.setMaxValue(31);
            }
            lu7Var3.setMinValue(0);
            lu7Var3.setMaxValue(11);
        }
    }
}
