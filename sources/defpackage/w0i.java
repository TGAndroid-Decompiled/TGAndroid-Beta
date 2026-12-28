package defpackage;
public abstract class w0i {
    public static long a(z68 z68Var, int i, int i2) {
        z68Var.N(i);
        if (z68Var.a() >= 5) {
            int m = z68Var.m();
            if ((8388608 & m) == 0 && ((2096896 & m) >> 8) == i2 && (m & 32) != 0 && z68Var.A() >= 7 && z68Var.a() >= 7 && (z68Var.A() & 16) == 16) {
                byte[] bArr = new byte[6];
                z68Var.k(0, 6, bArr);
                return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((bArr[4] & 255) >> 7);
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }
}
