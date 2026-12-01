package defpackage;

import j$.time.YearMonth;
public final class wd implements Runnable {
    public final ou7 a;
    public final int b;
    public final ou7 c;
    public final ou7 d;
    public final int e;
    public final int f;
    public final int h;

    public wd(ou7 ou7Var, int i, ou7 ou7Var2, ou7 ou7Var3, int i2, int i3, int i4) {
        this.a = ou7Var;
        this.b = i;
        this.c = ou7Var2;
        this.d = ou7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override
    public final void run() {
        ou7 ou7Var = this.a;
        int value = ou7Var.getValue();
        int i = this.b;
        ou7 ou7Var2 = this.c;
        ou7 ou7Var3 = this.d;
        if (value == i) {
            ou7Var2.setMinValue(1);
            try {
                ou7Var2.setMaxValue(YearMonth.of(2024, ou7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                ae4.g(e, true);
                ou7Var2.setMaxValue(31);
            }
            ou7Var3.setMinValue(0);
            ou7Var3.setMaxValue(11);
        } else if (ou7Var.getValue() == this.e) {
            ou7Var3.setMinValue(0);
            int i2 = this.f;
            ou7Var3.setMaxValue(i2);
            if (ou7Var3.getValue() == i2) {
                ou7Var2.setMinValue(1);
                ou7Var2.setMaxValue(this.h);
                return;
            }
            ou7Var2.setMinValue(1);
            try {
                ou7Var2.setMaxValue(YearMonth.of(ou7Var.getValue(), ou7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                ae4.g(e2, true);
                ou7Var2.setMaxValue(31);
            }
        } else {
            ou7Var2.setMinValue(1);
            try {
                ou7Var2.setMaxValue(YearMonth.of(ou7Var.getValue(), ou7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e3) {
                ae4.g(e3, true);
                ou7Var2.setMaxValue(31);
            }
            ou7Var3.setMinValue(0);
            ou7Var3.setMaxValue(11);
        }
    }
}
