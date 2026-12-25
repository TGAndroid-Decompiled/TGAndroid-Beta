package defpackage;

import android.util.SparseIntArray;
public final class za3 extends ab3 {
    public final byte g;

    public za3() {
        this.g = (byte) 0;
        this.b.put(d7c.X5, -14537933);
        this.b.put(d7c.b5, -14537933);
        this.b.put(d7c.U6, -13616313);
        this.b.put(d7c.Y6, -14142917);
        this.b.put(d7c.Z6, -8090220);
        this.b.put(d7c.Li, -14142917);
        this.b.put(d7c.A8, -13616313);
        this.b.put(d7c.B8, -14733761);
        this.b.put(d7c.z8, -1);
        this.b.put(d7c.y8, -1);
        this.b.put(d7c.oj, -231982259);
        this.b.put(d7c.p6, -11683585);
        this.b.put(d7c.o6, -10637330);
        this.b.put(d7c.Q6, -12692893);
        this.b.put(d7c.c7, -15033089);
    }

    @Override
    public final void k() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(d7c.X6, 352321535);
                return;
            case 2:
                sparseIntArray.append(d7c.b5, -14671840);
                return;
            case 3:
                int i = d7c.U6;
                int i2 = d7c.b5;
                sparseIntArray.put(i, h(i2));
                sparseIntArray.put(d7c.X6, -15264235);
                sparseIntArray.put(d7c.Ie, d7c.q1(0.45f, -1));
                sparseIntArray.put(d7c.c5, 352321535);
                sparseIntArray.put(d7c.tf, h(i2));
                return;
            default:
                return;
        }
    }

    public za3(byte b) {
        this.g = b;
    }
}
