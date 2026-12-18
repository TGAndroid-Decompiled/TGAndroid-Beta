package defpackage;

import android.util.SparseIntArray;
public final class x93 extends y93 {
    public final byte g;

    public x93() {
        this.g = (byte) 0;
        this.b.put(j6c.X5, -14537933);
        this.b.put(j6c.b5, -14537933);
        this.b.put(j6c.U6, -13616313);
        this.b.put(j6c.Y6, -14142917);
        this.b.put(j6c.Z6, -8090220);
        this.b.put(j6c.Li, -14142917);
        this.b.put(j6c.A8, -13616313);
        this.b.put(j6c.B8, -14733761);
        this.b.put(j6c.z8, -1);
        this.b.put(j6c.y8, -1);
        this.b.put(j6c.oj, -231982259);
        this.b.put(j6c.p6, -11683585);
        this.b.put(j6c.o6, -10637330);
        this.b.put(j6c.Q6, -12692893);
        this.b.put(j6c.c7, -15033089);
    }

    @Override
    public final void l() {
        byte b = this.g;
        SparseIntArray sparseIntArray = this.b;
        switch (b) {
            case 1:
                sparseIntArray.put(j6c.X6, 352321535);
                return;
            case 2:
                sparseIntArray.append(j6c.b5, -14671840);
                return;
            case 3:
                int i = j6c.U6;
                int i2 = j6c.b5;
                sparseIntArray.put(i, i(i2));
                sparseIntArray.put(j6c.X6, -15264235);
                sparseIntArray.put(j6c.Ie, j6c.p1(0.45f, -1));
                sparseIntArray.put(j6c.c5, 352321535);
                sparseIntArray.put(j6c.tf, i(i2));
                return;
            default:
                return;
        }
    }

    public x93(byte b) {
        this.g = b;
    }
}
